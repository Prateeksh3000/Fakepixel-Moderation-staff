package me.classy.moderation.commands.utility;

import com.prateek.chatmod.config.FakepixelConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class FMCommand extends CommandBase {
    public String getCommandName() {
        return "fm";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/fm [help|<configKey> <value>]";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            this.sendHelpMessage();
            return;
        }
        if (args.length < 2) {
            this.sendErrorMessage();
            return;
        }
        this.handleConfigChange(args);
    }

    private void handleConfigChange(String[] args) {
        String key = args[0].toLowerCase();
        String value = args[1].toLowerCase();
        switch (key) {
            case "compactchat": {
                FakepixelConfig.compactChat = this.parseBoolean1(value);
                this.sendConfigMessage("Compact Chat", FakepixelConfig.compactChat);
                break;
            }
            case "spamdetection": {
                FakepixelConfig.spamDetection = this.parseBoolean1(value);
                this.sendConfigMessage("Spam Detection", FakepixelConfig.spamDetection);
                break;
            }
            case "spamdetectionthreshold": {
                FakepixelConfig.spamDetectionThreshold = this.parseInt1(value, 1, 10);
                this.sendConfigMessage("Spam Detection Threshold", FakepixelConfig.spamDetectionThreshold);
                break;
            }
            case "notification": {
                FakepixelConfig.notification = this.parseBoolean1(value);
                this.sendConfigMessage("Notifications", FakepixelConfig.notification);
                break;
            }
            case "punishmentshud": {
                FakepixelConfig.punishmentsHUD = this.parseBoolean1(value);
                this.sendConfigMessage("Punishments HUD", FakepixelConfig.punishmentsHUD);
                break;
            }
            case "flaggedlisthud": {
                FakepixelConfig.flaggedListHUD = this.parseBoolean1(value);
                this.sendConfigMessage("Flagged List HUD", FakepixelConfig.flaggedListHUD);
                break;
            }
            case "playerinfohud": {
                FakepixelConfig.playerInfoHUD = this.parseBoolean1(value);
                this.sendConfigMessage("Player Info HUD", FakepixelConfig.playerInfoHUD);
                break;
            }
            case "chatfloodingdetection": {
                FakepixelConfig.floodDetectionEnabled = this.parseBoolean1(value);
                this.sendConfigMessage("Chat Flooding Detection", FakepixelConfig.floodDetectionEnabled);
                break;
            }
            case "chatfloodingdetectionthreshold": {
                FakepixelConfig.chatfloodingDetectionThreshold = this.parseInt1(value, 5, 50);
                this.sendConfigMessage("Chat Flooding Detection Threshold", FakepixelConfig.chatfloodingDetectionThreshold);
                break;
            }
            case "slurdetection": {
                FakepixelConfig.slurDetection = this.parseBoolean1(value);
                this.sendConfigMessage("Slur Detection", FakepixelConfig.slurDetection);
                break;
            }
            case "copybutton": {
                FakepixelConfig.copyEnabled = this.parseBoolean1(value);
                this.sendConfigMessage("Copy Button", FakepixelConfig.copyEnabled);
                break;
            }
            default: {
                this.sendErrorMessage();
                return;
            }
        }
        FakepixelConfig.saveConfig();
    }

    private boolean parseBoolean1(String value) {
        return Boolean.parseBoolean(value.toLowerCase());
    }

    private int parseInt1(String value, int min, int max) {
        try {
            int parsed = Integer.parseInt(value);
            return Math.max(min, Math.min(parsed, max));
        }
        catch (NumberFormatException e) {
            return min;
        }
    }

    private void sendConfigMessage(String key, Object value) {
        Minecraft.getMinecraft().thePlayer.addChatMessage(new ChatComponentText("\u00a7a" + key + " set to \u00a7b" + value + "\u00a7e."));
    }

    private void sendHelpMessage() {
        String message = "\u00a7e\u00a7m----------------------------------------------------\n\u00a7b\u00a7lFakepixel Moderation Config\n\u00a7dModify your configuration settings easily.\n\n\u00a7aUsage:\n\u00a7e/fm compactchat <true|false> \u00a78- \u00a77Toggle compact chat.\n\u00a7e/fm spamdetection <true|false> \u00a78- \u00a77Enable spam detection.\n\u00a7e/fm spamdetectionthreshold <1-10> \u00a78- \u00a77Set spam detection threshold.\n\u00a7e/fm notification <true|false> \u00a78- \u00a77Toggle notifications.\n\u00a7e/fm punishmentshud <true|false> \u00a78- \u00a77Toggle Punishments HUD.\n\u00a7e/fm flaggedlisthud <true|false> \u00a78- \u00a77Toggle Flagged List HUD.\n\u00a7e/fm playerinfohud <true|false> \u00a78- \u00a77Toggle Player Info HUD.\n\u00a7e/fm chatfloodingdetection <true|false> \u00a78- \u00a77Enable chat flooding detection.\n\u00a7e/fm chatfloodingdetectionthreshold <5-50> \u00a78- \u00a77Set flooding threshold.\n\u00a7e/fm slurdetection <true|false> \u00a78- \u00a77Enable slur detection.\n\u00a7e/fm copybutton <true|false> \u00a78- \u00a77Enable or disable the copy button.\n\u00a7e\u00a7m----------------------------------------------------";
        Minecraft.getMinecraft().thePlayer.addChatMessage(new ChatComponentText(message));
    }

    private void sendErrorMessage() {
        Minecraft.getMinecraft().thePlayer.addChatMessage(new ChatComponentText("\u00a7cInvalid command! Use \u00a7e/fm help \u00a7cfor available options."));
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}
