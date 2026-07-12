/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 */
package me.classy.moderation.commands.punishment;

import me.classy.moderation.storage.PunishmentsDataManager;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class DecrementCommand
extends CommandBase {
    public String getCommandName() {
        return "decps";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/decps <mutes|bans>";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0) {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7c\u00a7m-----------------------------------------------\u00a7r"));
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid arguments! \u00a7eUsage: \u00a7b/decps <mutes|bans>"));
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7c\u00a7m-----------------------------------------------\u00a7r"));
        } else if (args.length == 1 && args[0].equalsIgnoreCase("mutes")) {
            PunishmentsDataManager.decrementDailyMutes();
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7d\u00a7m-------------------------------\u00a7r"));
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7eNew Mutes Count: \u00a7b" + PunishmentsDataManager.getDailyMutes()));
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7d\u00a7m-------------------------------\u00a7r"));
        } else if (args.length == 1 && args[0].equalsIgnoreCase("bans")) {
            PunishmentsDataManager.decrementDailyBans();
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7d\u00a7m-------------------------------\u00a7r"));
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7eNew Bans Count: \u00a7b" + PunishmentsDataManager.getDailyBans()));
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7d\u00a7m-------------------------------\u00a7r"));
        } else {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7c\u00a7m-----------------------------------------------\u00a7r"));
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid arguments! \u00a7eUsage: \u00a7b/decps <mutes|bans>"));
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7c\u00a7m-----------------------------------------------\u00a7r"));
        }
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















