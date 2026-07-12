package com.prateek.chatmod.command;

import com.prateek.chatmod.storage.FlaggedPlayersManager;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

public class ChatModTestHudCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "chatmodtesthud";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/chatmodtesthud - Simulates a chat violation for HUD testing";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0; // Accessible to all (it's a client-side mod)
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) throws CommandException {
        String testPlayer = args.length > 0 ? args[0] : "TestPlayer";
        String reason = "Abuse";
        if (args.length > 1) {
            if (args[1].equalsIgnoreCase("flood")) reason = "Flood";
            else if (args[1].equalsIgnoreCase("spam")) reason = "Spam";
        }
        
        FlaggedPlayersManager.flagPlayer(testPlayer, reason);
        sender.addChatMessage(new ChatComponentText("\u00a7a[ChatMod] \u00a7eAdded test violation for \u00a7b" + testPlayer + " \u00a7e(" + reason + ")"));
    }
}
