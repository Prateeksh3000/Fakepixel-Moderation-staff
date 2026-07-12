package com.prateek.chatmod.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public class ChatModButtonCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "modbuttons";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/modbuttons";
    }

    @Override
    public void processCommand(net.minecraft.command.ICommandSender sender, String[] args) {
        sender.addChatMessage(new net.minecraft.util.ChatComponentText("\u00a7bOpening Button Manager..."));
        
        // Open GUI on the next tick
        com.prateek.chatmod.util.GuiOpener.open(new com.prateek.chatmod.gui.ChatModButtonGui(null));
    }

    @Override
    public int getRequiredPermissionLevel() {
        // Client-side command permission level must be 0
        return 0;
    }
}
