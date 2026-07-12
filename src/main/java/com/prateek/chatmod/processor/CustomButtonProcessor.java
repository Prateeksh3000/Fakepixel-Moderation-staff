package com.prateek.chatmod.processor;

import com.prateek.chatmod.config.FakepixelConfig;
import com.prateek.chatmod.pipeline.ChatContext;
import com.prateek.chatmod.model.CustomButton;
import com.prateek.chatmod.model.CustomButtonManager;
import com.prateek.chatmod.security.StaffRankWhitelist;
import com.prateek.chatmod.util.ChatComponentAnalyzer;
import net.minecraft.event.ClickEvent;
import net.minecraft.util.*;

public class CustomButtonProcessor implements IChatProcessor {

    @Override
    public ChatContext process(ChatContext context) {
        decorate(context.getComponent());
        return context;
    }

    public static void decorate(IChatComponent component) {
        if (component == null || alreadyHasCopyButton(component)) {
            return;
        }

        String raw = component.getUnformattedText();
        String player = ChatComponentAnalyzer.findPlayer(component);
        boolean staffMessage = StaffRankWhitelist.isStaffRank(raw);
        boolean moderationAllowed = FakepixelConfig.buttonsEnabled && player != null && !staffMessage;
        boolean copyAllowed = FakepixelConfig.copyEnabled;

        boolean copyFromConfig = false;

        for (CustomButton btn : CustomButtonManager.getButtons()) {
            boolean needsPlayer = btn.commandTemplate.contains("{player}");
            boolean isCopy = btn.commandTemplate.contains("/chatmodcopy");

            if (isCopy) {
                if (!copyAllowed) {
                    continue;
                }
                copyFromConfig = true;
            } else {
                if (!FakepixelConfig.buttonsEnabled) {
                    continue;
                }
                if (needsPlayer && !moderationAllowed) {
                    continue;
                }
            }

            appendButton(component, btn, player, raw);
        }

        if (copyAllowed && !copyFromConfig) {
            appendDefaultCopyButton(component, raw);
        }
    }

    private static void appendDefaultCopyButton(IChatComponent component, String raw) {
        ChatComponentText copy = new ChatComponentText(" [Copy]");
        ChatStyle style = new ChatStyle();
        style.setColor(EnumChatFormatting.YELLOW);
        style.setChatHoverEvent(new net.minecraft.event.HoverEvent(
                net.minecraft.event.HoverEvent.Action.SHOW_TEXT,
                new ChatComponentText(com.prateek.chatmod.config.FakepixelConstants.COPY_HOVER_TEXT)
        ));
        String cleanTxt = ChatComponentAnalyzer.getCopyableText(raw);
        style.setChatClickEvent(new ClickEvent(
                ClickEvent.Action.RUN_COMMAND,
                "/chatmodcopy " + cleanTxt
        ));
        copy.setChatStyle(style);
        component.appendSibling(copy);
    }

    private static void appendButton(IChatComponent component, CustomButton btn, String player, String raw) {
        ChatComponentText button = new ChatComponentText(" [" + btn.label + "]");
        ChatStyle style = new ChatStyle();

        EnumChatFormatting color = com.prateek.chatmod.util.ModUtils.getColorByChar(btn.colorCode);
        style.setColor(color != null ? color : EnumChatFormatting.WHITE);

        String messageText = btn.commandTemplate.contains("/chatmodcopy")
                ? ChatComponentAnalyzer.getCopyableText(raw)
                : raw;
        String command = btn.commandTemplate
                .replace("{player}", player != null ? player : "")
                .replace("{message}", messageText);

        style.setChatClickEvent(new ClickEvent(
                btn.suggestCommand ? ClickEvent.Action.SUGGEST_COMMAND : ClickEvent.Action.RUN_COMMAND,
                command
        ));

        button.setChatStyle(style);
        component.appendSibling(button);
    }

    private static boolean alreadyHasCopyButton(IChatComponent component) {
        for (IChatComponent sibling : component.getSiblings()) {
            ClickEvent click = sibling.getChatStyle().getChatClickEvent();
            if (click != null && click.getAction() == ClickEvent.Action.RUN_COMMAND) {
                String value = click.getValue();
                if (value != null && value.startsWith("/chatmodcopy")) {
                    return true;
                }
            }
        }
        return false;
    }
}
