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
import me.classy.moderation.utils.ClipboardUtils;
import me.classy.moderation.utils.Notification;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class CopyCommand
extends CommandBase {
    public String getCommandName() {
        return "copy";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/copy <message>";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Usage: " + this.getCommandUsage(sender)));
            return;
        }
        String message = String.join((CharSequence)" ", args);
        ClipboardUtils.copy(message);
        Notification notification = new Notification("Fakepixel Moderation", "Copied the message successfully!", 200, 5000L, Notification.Position.BOTTOM_RIGHT);
        NotificationManager.addNotification(notification);
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















