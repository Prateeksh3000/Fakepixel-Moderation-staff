package com.prateek.chatmod.processor;

import com.prateek.chatmod.config.FakepixelConfig;
import com.prateek.chatmod.pipeline.ChatContext;
import com.prateek.chatmod.security.StaffRankWhitelist;
import com.prateek.chatmod.util.ChatComponentAnalyzer;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

import java.util.HashMap;
import java.util.Map;

public class FloodProcessor implements IChatProcessor {

    private static final long ALERT_COOLDOWN_MS = 5000L;
    private static final int WORD_REPEAT_MIN_COUNT = 6;
    private final Map<String, Long> lastAlertTime = new HashMap<String, Long>();
    private static final int CLEANUP_INTERVAL = 100;
    private int messageCount = 0;

    @Override
    public ChatContext process(ChatContext context) {

        if (!FakepixelConfig.floodDetectionEnabled)
            return context;

        if (++messageCount >= CLEANUP_INTERVAL) {
            messageCount = 0;
            cleanup();
        }

        IChatComponent component = context.getComponent();
        String raw = component.getUnformattedText();

        if (StaffRankWhitelist.isStaffRank(raw))
            return context;

        String player = ChatComponentAnalyzer.findPlayer(component);
        if (player == null)
            return context;

        int delimiterIndex = raw.indexOf(":");
        if (delimiterIndex == -1) {
            delimiterIndex = raw.indexOf(">");
        }

        if (delimiterIndex == -1)
            return context;

        String message = raw.substring(delimiterIndex + 1).trim();

        if (isFlooding(message)) {
            sendAlert(player);

            if (FakepixelConfig.blockFloodMessages) {
                context.setCancelled(true);
            } else if (FakepixelConfig.sanitizeFloodMessages) {
                String formatted = component.getFormattedText();
                int threshold = Math.max(1, FakepixelConfig.floodThreshold);
                context.setComponent(new ChatComponentText(sanitizeText(formatted, threshold)));
            }
        }

        return context;
    }

    private String sanitizeText(String text, int threshold) {
        if (text == null || text.length() < threshold) return text;

        StringBuilder sb = new StringBuilder(text.length());
        int count = 0;
        char last = 0;
        boolean nextIsColor = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c == '\u00a7') {
                sb.append(c);
                nextIsColor = true;
                count = 0;
                continue;
            }

            if (nextIsColor) {
                sb.append(c);
                nextIsColor = false;
                continue;
            }

            if (c == last && c != ' ') {
                count++;
            } else {
                count = 1;
                last = c;
            }

            if (count < 4) {
                sb.append(c);
            } else if (count == 4) {
                sb.append("...");
            }
        }
        return sb.toString();
    }

    private boolean isFlooding(String message) {
        return hasCharacterRepetition(message) || hasWordRepetition(message);
    }

    private boolean hasCharacterRepetition(String message) {
        int maxSequence = 0;
        char lastChar = 0;
        int currentSequence = 0;

        for (char c : message.toCharArray()) {
            if (c == lastChar) {
                currentSequence++;
            } else {
                currentSequence = 1;
                lastChar = c;
            }
            if (currentSequence > maxSequence) {
                maxSequence = currentSequence;
            }
            if (maxSequence >= FakepixelConfig.chatfloodingDetectionThreshold) {
                return true;
            }
        }
        return false;
    }

    private boolean hasWordRepetition(String message) {
        String[] words = message.trim().split("\\s+");
        if (words.length < WORD_REPEAT_MIN_COUNT)
            return false;

        String first = words[0].toLowerCase();
        for (int i = 1; i < words.length; i++) {
            if (!words[i].equalsIgnoreCase(first)) {
                return false;
            }
        }
        return true;
    }

    private void sendAlert(String player) {
        long now = System.currentTimeMillis();
        Long last = lastAlertTime.get(player);

        if (last != null && (now - last) < ALERT_COOLDOWN_MS) {
            return;
        }

        lastAlertTime.put(player, now);

        String command = "/mute " + player + " 1h Minor Chat Infraction";

        String title = FakepixelConfig.floodAlertTitle.replace("&", "\u00a7");
        String message = FakepixelConfig.floodAlertMessage.replace("&", "\u00a7")
                .replace("%player%", player)
                .replace("%command%", command);

        me.classy.moderation.storage.FlaggedPlayersManager.flagPlayer(player, "Flood");
        Minecraft.getMinecraft().thePlayer.playSound("note.pling", 3.0f, 3.0f);

        me.classy.moderation.NotificationManager.addNotification(new me.classy.moderation.utils.Notification(
                title, message, player, 200, 8000L, me.classy.moderation.utils.Notification.Position.BOTTOM_RIGHT));

        me.classy.moderation.FMLogger.logInfo(String.format("[FloodProcessor] Flood detected from player '%s'.", player));

        java.io.File screenshot = com.prateek.chatmod.util.ScreenshotUtil.takeScreenshot(player);
        com.prateek.chatmod.util.PendingPunishmentManager.addPending(player, command, screenshot, "Flood detected");
    }

    private void cleanup() {
        long now = System.currentTimeMillis();
        java.util.Iterator<Map.Entry<String, Long>> it = lastAlertTime.entrySet().iterator();
        while (it.hasNext()) {
            if (now - it.next().getValue() > ALERT_COOLDOWN_MS) {
                it.remove();
            }
        }
    }
}