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
package me.classy.moderation.commands.information;

import me.classy.moderation.NotificationManager;
import me.classy.moderation.utils.Notification;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class MIICommand
extends CommandBase {
    public String getCommandName() {
        return "mii";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/mii <id>";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        try {
            if (args.length < 1) {
                sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Usage: " + this.getCommandUsage(sender)));
                return;
            }
            int ID = Integer.parseInt(args[0]);
            Minecraft.getMinecraft().thePlayer.sendChatMessage("/muteidinfo " + ID);
            Notification notification = new Notification("Fakepixel Moderation", "Showing Mute ID Info for: " + ID, 200, 5000L, Notification.Position.BOTTOM_RIGHT);
            NotificationManager.addNotification(notification);
        }
        catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















