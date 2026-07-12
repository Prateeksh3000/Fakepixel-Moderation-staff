/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package me.classy.moderation.commands.utility;

import me.classy.moderation.NotificationManager;
import me.classy.moderation.utils.Notification;
import me.classy.moderation.utils.Utils;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class TestCommand
extends CommandBase {
    public String getCommandName() {
        return "test";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/test <notification|title|subtitle>";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Usage: " + this.getCommandUsage(sender)));
            return;
        }
        String action = args[0];
        switch (action.toLowerCase()) {
            case "notification": {
                Notification notification = new Notification("Test Notification", "This is a test Notification!", 150, 8000L, Notification.Position.BOTTOM_RIGHT);
                NotificationManager.addNotification(notification);
                break;
            }
            case "title": {
                Utils.sendMainTitle("\u00a7e\u00a7lTest Title", 20, 60, 30);
                break;
            }
            case "subtitle": {
                Utils.sendSubtitle("\u00a7e\u00a7lTest Subtitle", 20, 60, 30);
                break;
            }
            default: {
                sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Invalid action. Use: notification, title, or subtitle."));
            }
        }
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















