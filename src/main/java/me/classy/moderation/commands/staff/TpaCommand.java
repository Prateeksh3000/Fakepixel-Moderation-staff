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

public class TpaCommand
extends CommandBase {
    public String getCommandName() {
        return "t";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/t <player> [target]";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length < 1) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Usage: " + this.getCommandUsage(sender)));
            return;
        }
        String command = "/tpa " + String.join((CharSequence)" ", args);
        Minecraft.getMinecraft().thePlayer.sendChatMessage(command);
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















