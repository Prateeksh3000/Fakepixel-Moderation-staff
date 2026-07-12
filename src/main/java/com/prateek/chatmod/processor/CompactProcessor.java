package com.prateek.chatmod.processor;

import com.prateek.chatmod.config.FakepixelConfig;
import com.prateek.chatmod.pipeline.ChatContext;
import com.prateek.chatmod.storage.CompactStorage;
import com.prateek.chatmod.storage.CompactStorage.CompactData;
import com.prateek.chatmod.util.ChatComponentAnalyzer;
import com.prateek.chatmod.security.StaffRankWhitelist;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CompactProcessor implements IChatProcessor {

    private static int GLOBAL_LINE_ID = 0;
    private static final int CLEANUP_INTERVAL = 100;
    private int messageCount = 0;

    private static synchronized int nextId() {
        if (GLOBAL_LINE_ID >= Integer.MAX_VALUE) {
            GLOBAL_LINE_ID = 1;
        } else {
            GLOBAL_LINE_ID++;
        }
        return GLOBAL_LINE_ID;
    }

    @Override
    public ChatContext process(ChatContext context) {

        if (!FakepixelConfig.compactChat)
            return context;

        if (++messageCount >= CLEANUP_INTERVAL) {
            messageCount = 0;
            CompactStorage.cleanup();
        }

        IChatComponent component = context.getComponent();
        String raw = component.getUnformattedText();

        String cleanMessage = raw.replaceAll("^\\[\\d{1,2}:\\d{2}:\\d{2}\\s*(?:AM|PM)?\\]\\s*", "").trim().toLowerCase();
        String player = ChatComponentAnalyzer.findPlayer(component);

        long now = System.currentTimeMillis();
        CompactData data = CompactStorage.get(cleanMessage);
        GuiNewChat chatGui = Minecraft.getMinecraft().ingameGUI.getChatGUI();

        if (data == null || CompactStorage.expired(data.getLastTime())) {
            int id = nextId();
            CompactStorage.set(cleanMessage, new CompactData(cleanMessage, now, id));
            CustomButtonProcessor.decorate(component);
            chatGui.printChatMessageWithOptionalDeletion(component, id);
            context.setCancelled(true);
            return context;
        }

        data.setCount(data.getCount() + 1);
        data.setLastTime(now);

        if (player != null && data.getCount() == FakepixelConfig.spamDetectionThreshold && !StaffRankWhitelist.isStaffRank(raw)) {
            String command = "/mute " + player + " 1h Minor Chat Infraction";

            String alertTitle = FakepixelConfig.abuseAlertTitle.replace("&", "\u00a7");
            String alertMessage = FakepixelConfig.abuseAlertMessage.replace("&", "\u00a7")
                    .replace("%player%", player)
                    .replace("%command%", command);

            me.classy.moderation.storage.FlaggedPlayersManager.flagPlayer(player, "Spam");
            Minecraft.getMinecraft().thePlayer.playSound("note.pling", 3.0f, 3.0f);

            me.classy.moderation.NotificationManager.addNotification(new me.classy.moderation.utils.Notification(
                alertTitle, alertMessage, player, 200, 8000L, me.classy.moderation.utils.Notification.Position.BOTTOM_RIGHT));

            me.classy.moderation.FMLogger.logInfo("[CompactProcessor] Spam detected from player '%s'.", player);

            java.io.File screenshot = com.prateek.chatmod.util.ScreenshotUtil.takeScreenshot(player);
            com.prateek.chatmod.util.PendingPunishmentManager.addPending(player, command, screenshot, "Spam detected: " + raw);
        }

        IChatComponent newMsg = component.createCopy();
        newMsg.appendText(" ");

        String format = FakepixelConfig.compactCountFormat.replace("&", "\u00a7").replace("%count%", String.valueOf(data.getCount()));
        ChatComponentText counter = new ChatComponentText(format);

        if (FakepixelConfig.hoverEnabled) {
            String hover = FakepixelConfig.compactHoverText.replace("&", "\u00a7").replace("%count%", String.valueOf(data.getCount()));
            counter.getChatStyle().setChatHoverEvent(new net.minecraft.event.HoverEvent(
                    net.minecraft.event.HoverEvent.Action.SHOW_TEXT,
                    new ChatComponentText(hover)));
        }

        newMsg.appendSibling(counter);
        CustomButtonProcessor.decorate(newMsg);
        chatGui.deleteChatLine(data.getChatLineId());
        chatGui.printChatMessageWithOptionalDeletion(newMsg, data.getChatLineId());

        context.setCancelled(true);
        return context;
    }
}