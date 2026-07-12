package com.prateek.chatmod.processor;

import com.prateek.chatmod.config.FakepixelConfig;
import com.prateek.chatmod.pipeline.ChatContext;
import com.prateek.chatmod.util.BadWordPunishment;
import com.prateek.chatmod.util.ChatComponentAnalyzer;
import net.minecraft.util.IChatComponent;

public class AbuseDetectionProcessor implements IChatProcessor {

    private final java.util.List<CompiledBadWord> compiledBadWords = new java.util.ArrayList<CompiledBadWord>();

    public AbuseDetectionProcessor() {
        reloadConfig();
        FakepixelConfig.registerListener(new Runnable() {
            @Override
            public void run() {
                reloadConfig();
            }
        });
    }

    private synchronized void reloadConfig() {
        compiledBadWords.clear();
        for (java.util.Map.Entry<String, String> entry : FakepixelConfig.badWords.entrySet()) {
            String badWord = entry.getKey().toLowerCase();
            String regex = "(?i)\\b" + java.util.regex.Pattern.quote(badWord) + "\\b";
            BadWordPunishment punishment = BadWordPunishment.parse(entry.getValue());
            compiledBadWords.add(new CompiledBadWord(
                java.util.regex.Pattern.compile(regex),
                entry.getKey(),
                punishment
            ));
        }
    }

    @Override
    public ChatContext process(ChatContext context) {
        IChatComponent component = context.getComponent();
        String raw = component.getUnformattedText();

        String player = ChatComponentAnalyzer.findPlayer(component);
        if (player == null || com.prateek.chatmod.security.StaffRankWhitelist.isStaffRank(raw)) {
            return context;
        }

        String detectedWord = null;
        BadWordPunishment punishment = null;

        synchronized (this) {
            for (CompiledBadWord cbw : compiledBadWords) {
                if (cbw.pattern.matcher(raw).find()) {
                    detectedWord = cbw.originalWord;
                    punishment = cbw.punishment;
                    break;
                }
            }
        }

        if (detectedWord != null && punishment != null) {
            String command = punishment.toMuteCommand(player);

            String title = FakepixelConfig.abuseAlertTitle.replace("&", "\u00a7");
            String message = FakepixelConfig.abuseAlertMessage.replace("&", "\u00a7")
                    .replace("%player%", player)
                    .replace("%command%", command);

            me.classy.moderation.storage.FlaggedPlayersManager.flagPlayer(player, "Abuse");

            net.minecraft.client.Minecraft.getMinecraft().thePlayer.playSound("note.pling", 3.0f, 3.0f);

            me.classy.moderation.NotificationManager.addNotification(new me.classy.moderation.utils.Notification(
                title, message, player, 200, 8000L, me.classy.moderation.utils.Notification.Position.BOTTOM_RIGHT));
            me.classy.moderation.FMLogger.logInfo(String.format("[AbuseProcessor] Detected bad word '%s' from player '%s'.", detectedWord, player));

            java.io.File screenshot = com.prateek.chatmod.util.ScreenshotUtil.takeScreenshot(player);
            com.prateek.chatmod.util.PendingPunishmentManager.addPending(player, command, screenshot, raw);
        }

        return context;
    }

    private static class CompiledBadWord {
        final java.util.regex.Pattern pattern;
        final String originalWord;
        final BadWordPunishment punishment;

        CompiledBadWord(java.util.regex.Pattern pattern, String originalWord, BadWordPunishment punishment) {
            this.pattern = pattern;
            this.originalWord = originalWord;
            this.punishment = punishment;
        }
    }
}
