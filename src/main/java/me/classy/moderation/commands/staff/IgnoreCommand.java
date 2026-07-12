/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package me.classy.moderation.commands.staff;

import me.classy.moderation.NotificationManager;
import me.classy.moderation.utils.Notification;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class IgnoreCommand
extends CommandBase {
    public String getCommandName() {
        return "ig";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/ig <player>";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length < 1) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Usage: " + this.getCommandUsage(sender)));
            return;
        }
        String playerName = args[0];
        Minecraft.getMinecraft().thePlayer.sendChatMessage("/ignore " + playerName);
        Notification notification = new Notification("Fakepixel Moderation", "Ignored: " + playerName, 200, 5000L, Notification.Position.BOTTOM_RIGHT);
        NotificationManager.addNotification(notification);
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















