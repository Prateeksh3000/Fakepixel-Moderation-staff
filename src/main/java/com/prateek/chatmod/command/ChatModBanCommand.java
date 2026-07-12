package com.prateek.chatmod.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

/**
 * /chatmodban <player> [duration] [reason...]
 */
public class ChatModBanCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "chatmodban";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/chatmodban <player> [duration] [reason...]";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {

        if (com.prateek.chatmod.util.CooldownManager.isOnCooldown("ban", 2500L)) {
            sender.addChatMessage(new ChatComponentText("§cPlease wait a moment before using this button again."));
            return;
        }

        if (args.length == 0) {
            sender.addChatMessage(new ChatComponentText(
                    "§cUsage: /chatmodban <player> [duration] [reason...]"
            ));
            return;
        }

        String player   = args[0];
        String duration = args.length >= 2 ? args[1] : "30d";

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
            reason = "Cheating";
        }

        ModerationCommand.tempbanPlayer(player, duration, reason);
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}
