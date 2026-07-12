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

public class MLCommand
extends CommandBase {
    public String getCommandName() {
        return "ml";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/ml";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        Minecraft.getMinecraft().thePlayer.sendChatMessage("/mutelist");
        Notification notification = new Notification("Fakepixel Moderation", "Showing Mute List for last 24 hours.", 200, 5000L, Notification.Position.BOTTOM_RIGHT);
        NotificationManager.addNotification(notification);
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















