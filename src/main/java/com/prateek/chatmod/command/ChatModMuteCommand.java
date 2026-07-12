package com.prateek.chatmod.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

/**
 * /chatmodmute <player> [duration] [reason...]
 *
 * Permission level 2 (operator) ensures only authorised staff can run this.
 */
public class ChatModMuteCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "chatmodmute";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/chatmodmute <player> [duration] [reason...]";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {

        if (com.prateek.chatmod.util.CooldownManager.isOnCooldown("mute", 2500L)) {
            sender.addChatMessage(new net.minecraft.util.ChatComponentText("§cPlease wait a moment before using this button again."));
            return;
        }

        if (args.length == 0) {
            sender.addChatMessage(new ChatComponentText(
                    "§cUsage: /chatmodmute <player> [duration] [reason...]"
            ));
            return;
        }

        String player   = args[0];
        String duration = args.length >= 2 ? args[1] : "1h";

        // Join any remaining args as the reason; default if omitted
        String reason;
        if (args.length >= 3) {
            StringBuilder sb = new StringBuilder();
            for (int i = 2; i < args.length; i++) {
                sb.append(args[i]);
                if (i < args.length - 1) sb.append(" ");
            }
            reason = sb.toString();
        } else {
            reason = "Minor Chat Infraction";
        }

        ModerationCommand.mutePlayer(player, duration, reason);
    }

    @Override
    public int getRequiredPermissionLevel() {
        // Client-side commands MUST return 0 because local permission level on remote servers is 0.
        // If the user isn't actual staff, the server will block their subsequent /mute command anyway!
        return 0;
    }
}