package com.prateek.chatmod.command;

import com.prateek.chatmod.util.ScreenshotUtil;
import net.minecraft.client.Minecraft;

public class ModerationCommand {

    /**
     * Mutes a player via server command after taking an evidence screenshot.
     *
     * @param player           Raw player name from chat. Sanitized before use.
     * @param duration         Mute duration string, e.g. "1h", "30m".
     * @param reason           The reason used in the server command.
     * @param violationMessage The actual chat message that violated the rules.
     */
    public static void mutePlayer(String player, String duration, String reason, String violationMessage) {
        mutePlayer(player, duration, reason, violationMessage, null);
    }

    public static void mutePlayer(String player, String duration, String reason) {
        mutePlayer(player, duration, reason, null, null);
    }

    /**
     * Mutes a player via server command after taking an evidence screenshot (if not provided).
     *
     * @param player           Raw player name from chat. Sanitized before use.
     * @param duration         Mute duration string, e.g. "1h", "30m".
     * @param reason           The reason used in the server command.
     * @param violationMessage The actual chat message that violated the rules.
     * @param existingScreenshot Pre-captured screenshot file (optional).
     */
    public static void mutePlayer(String player, String duration, String reason, String violationMessage, java.io.File existingScreenshot) {

        // Sanitize: remove characters that could break the server command.
        String safePlayer = player.replaceAll("[^A-Za-z0-9_]", "");

        if (safePlayer.isEmpty())
            return;

        // Take screenshot first so the current chat is still visible as evidence (if not already captured)
        java.io.File screenshot = existingScreenshot;
        if (screenshot == null) {
            screenshot = ScreenshotUtil.takeScreenshot(safePlayer);
        }

        final String fullCommand = "/mute " + safePlayer + " " + duration + " " + reason;
        
        String tempViolation = violationMessage;
        if (tempViolation == null || tempViolation.isEmpty()) {
            tempViolation = com.prateek.chatmod.storage.ChatHistoryManager.getLastMessage(safePlayer);
        }
        final String finalViolationMessage = tempViolation;
        final java.io.File finalScreenshot = screenshot;
        final String finalSafePlayer = safePlayer;

        // Execute the command after a 1.5s delay to prevent the server's 
        // anti-cheat/anti-bot systems from dropping the packet due to instantaneous response.
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(1500);
                    Minecraft.getMinecraft().addScheduledTask(new Runnable() {
                        @Override
                        public void run() {
                            // Log and give feedback that the command is executing
                            me.classy.moderation.FMLogger.logInfo("[ChatMod] Executing delayed mute command: " + fullCommand);
                            if (Minecraft.getMinecraft().thePlayer != null) {
                                Minecraft.getMinecraft().thePlayer.addChatMessage(
                                        new net.minecraft.util.ChatComponentText("\u00a7a[ChatMod] \u00a7eSending: " + fullCommand)
                                );
                                // Send command to server
                                Minecraft.getMinecraft().thePlayer.sendChatMessage(fullCommand);
                            }

                            // Queue for Discord logging
                            com.prateek.chatmod.util.PendingPunishmentManager.addPending(
                                    finalSafePlayer, 
                                    fullCommand,
                                    finalScreenshot,
                                    finalViolationMessage
                            );
                        }
                    });
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public static void tempbanPlayer(String player, String duration, String reason) {
        tempbanPlayer(player, duration, reason, null, null);
    }

    public static void tempbanPlayer(String player, String duration, String reason, String violationMessage, java.io.File existingScreenshot) {

        // Sanitize: remove characters that could break the server command.
        String safePlayer = player.replaceAll("[^A-Za-z0-9_]", "");

        if (safePlayer.isEmpty())
            return;

        // Take screenshot first so the current chat is still visible as evidence (if not already captured)
        java.io.File screenshot = existingScreenshot;
        if (screenshot == null) {
            screenshot = ScreenshotUtil.takeScreenshot(safePlayer);
        }

        final String fullCommand = "/tempban " + safePlayer + " " + duration + " " + reason;
        
        String tempViolation = violationMessage;
        if (tempViolation == null || tempViolation.isEmpty()) {
            tempViolation = com.prateek.chatmod.storage.ChatHistoryManager.getLastMessage(safePlayer);
        }
        final String finalViolationMessage = tempViolation;
        final java.io.File finalScreenshot = screenshot;
        final String finalSafePlayer = safePlayer;

        // Execute the command after a 1.5s delay to prevent the server's 
        // anti-cheat/anti-bot systems from dropping the packet due to instantaneous response.
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(1500);
                    Minecraft.getMinecraft().addScheduledTask(new Runnable() {
                        @Override
                        public void run() {
                            // Log and give feedback that the command is executing
                            me.classy.moderation.FMLogger.logInfo("[ChatMod] Executing delayed ban command: " + fullCommand);
                            if (Minecraft.getMinecraft().thePlayer != null) {
                                Minecraft.getMinecraft().thePlayer.addChatMessage(
                                        new net.minecraft.util.ChatComponentText("\u00a7a[ChatMod] \u00a7eSending: " + fullCommand)
                                );
                                // Send command to server
                                Minecraft.getMinecraft().thePlayer.sendChatMessage(fullCommand);
                            }

                            // Queue for Discord logging
                            com.prateek.chatmod.util.PendingPunishmentManager.addPending(
                                    finalSafePlayer, 
                                    fullCommand,
                                    finalScreenshot,
                                    finalViolationMessage
                            );
                        }
                    });
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}