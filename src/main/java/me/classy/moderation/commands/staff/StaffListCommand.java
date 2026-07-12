/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 */
package me.classy.moderation.commands.staff;

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public class StaffListCommand
extends CommandBase {
    public String getCommandName() {
        return "sl";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/sl";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        Minecraft.getMinecraft().thePlayer.sendChatMessage("/staff");
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















