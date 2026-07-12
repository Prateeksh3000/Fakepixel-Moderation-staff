/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 */
package me.classy.moderation.commands.utility;

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public class SctCommand
extends CommandBase {
    public String getCommandName() {
        return "sct";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/sct";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        Minecraft.getMinecraft().thePlayer.sendChatMessage("/staffchattoggle");
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















