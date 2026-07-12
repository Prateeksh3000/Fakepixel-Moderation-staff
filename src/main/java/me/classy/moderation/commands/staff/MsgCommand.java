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

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class MsgCommand
extends CommandBase {
    public String getCommandName() {
        return "m";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/m <player> <message>";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Usage: " + this.getCommandUsage(sender)));
            return;
        }
        String playerName = args[0];
        String message = String.join((CharSequence)" ", args).substring(playerName.length() + 1);
        Minecraft.getMinecraft().thePlayer.sendChatMessage("/msg " + playerName + " " + message);
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















