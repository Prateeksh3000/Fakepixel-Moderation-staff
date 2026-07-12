/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 */
package me.classy.moderation.commands.punishment;

import me.classy.moderation.storage.PunishmentsDataManager;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class ViewStatsCommand
extends CommandBase {
    public String getCommandName() {
        return "view";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/view stats";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0 || !args[0].equalsIgnoreCase("stats")) {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7eUsage: \u00a7b/view stats"));
            return;
        }
        if (sender instanceof EntityPlayer) {
            PunishmentsDataManager data = new PunishmentsDataManager();
            String message = "&e&m----------------------------------------------------\n&e&lYour Current Daily Punishments Stats:\n&bYour current daily mutes: &a" + data.getDailyMutes() + "\n&bYour current daily bans: &a" + data.getDailyBans() + "\n&bYour current daily total punishments: &a" + data.getDailyTotal() + "\n\n&e&lYour Current Weekly Punishments Stats:\n&bYour current weekly mutes: &a" + data.getWeeklyMutes() + "\n&bYour current weekly bans: &a" + data.getWeeklyBans() + "\n&bYour current weekly total punishments: &a" + data.getWeeklyTotal() + "\n&e&m----------------------------------------------------";
            sender.addChatMessage((IChatComponent)new ChatComponentText(message.replace("&", "\u00a7")));
        }
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















