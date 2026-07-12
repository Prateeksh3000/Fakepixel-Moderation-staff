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

public class BrbCommand
extends CommandBase {
    public String getCommandName() {
        return "brb";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/brb <your reason (it includes 'BRB - ' by default)>";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        String reason = args.length > 0 ? String.join((CharSequence)" ", args) : "Some personal work to do.";
        String playerName = Minecraft.getMinecraft().thePlayer.getName();
        String kickMessage = "/kick " + playerName + " BRB - " + reason;
        Minecraft.getMinecraft().thePlayer.sendChatMessage(kickMessage);
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















