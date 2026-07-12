package com.prateek.chatmod.command;

import com.prateek.chatmod.util.ChatComponentAnalyzer;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;

/**
 * /chatmodcopy <text...>
 *
 * Copies all provided arguments (joined with spaces) to the system clipboard.
 * Triggered automatically by the [Copy] button in chat.
 */
public class ChatModCopyCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "chatmodcopy";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/chatmodcopy <text...>";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {

        if (com.prateek.chatmod.util.CooldownManager.isOnCooldown("copy", 2500L)) {
            sender.addChatMessage(new ChatComponentText("§cPlease wait a moment before using this button again."));
            return;
        }

        if (args.length == 0) {
            sender.addChatMessage(new ChatComponentText("§cUsage: /chatmodcopy <text...>"));
            return;
        }

        // Re-join all args (the message may have been split on spaces)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.length; i++) {
            sb.append(args[i]);
            if (i < args.length - 1) sb.append(" ");
        }
        String text = ChatComponentAnalyzer.getCopyableText(sb.toString());

        try {
            StringSelection selection = new StringSelection(text);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, selection);
            // Silently copy to avoid creating a custom line in chat
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getRequiredPermissionLevel() {
        // Client-side only — permission level 0 is correct here since this is
        // a purely local action that writes to the player's own clipboard.
        return 0;
    }
}
