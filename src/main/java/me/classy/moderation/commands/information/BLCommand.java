/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 */
package me.classy.moderation.commands.information;

import me.classy.moderation.NotificationManager;
import me.classy.moderation.utils.Notification;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public class BLCommand
extends CommandBase {
    public String getCommandName() {
        return "bl";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/bl";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        Minecraft.getMinecraft().thePlayer.sendChatMessage("/banlist");
        Notification notification = new Notification("Fakepixel Moderation", "Showing Ban List for last 24 hours.", 200, 5000L, Notification.Position.BOTTOM_RIGHT);
        NotificationManager.addNotification(notification);
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















