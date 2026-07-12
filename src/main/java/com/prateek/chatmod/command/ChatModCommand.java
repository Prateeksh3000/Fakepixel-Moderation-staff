package com.prateek.chatmod.command;

import com.prateek.chatmod.config.FakepixelConfig;
import com.prateek.chatmod.util.ChatUtils;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

import java.util.ArrayList;
import java.util.List;

public class ChatModCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "chatmod";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return ChatUtils.translate("chatmod.command.usage");
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0) {
            sender.addChatMessage(new ChatComponentText(ChatUtils.translate("chatmod.command.header")));
            sender.addChatMessage(new ChatComponentText(ChatUtils.translate("chatmod.command.feature.usage")));
            sender.addChatMessage(new ChatComponentText(ChatUtils.translate("chatmod.command.feature.available")));
            return;
        }

        String feature = args[0].toLowerCase();

        if (feature.equals("timestamp") || feature.equals("t")) {
            FakepixelConfig.timestampEnabled = !FakepixelConfig.timestampEnabled;
            FakepixelConfig.saveConfig();
            String status = ChatUtils.translate(FakepixelConfig.timestampEnabled ? "chatmod.status.enabled" : "chatmod.status.disabled");
            sender.addChatMessage(new ChatComponentText(ChatUtils.translate("chatmod.command.timestamp.status", status)));
        } else if (feature.equals("compact") || feature.equals("c")) {
            FakepixelConfig.compactChat = !FakepixelConfig.compactChat;
            FakepixelConfig.saveConfig();
            String status = ChatUtils.translate(FakepixelConfig.compactChat ? "chatmod.status.enabled" : "chatmod.status.disabled");
            sender.addChatMessage(new ChatComponentText(ChatUtils.translate("chatmod.command.compact.status", status)));
        } else if (feature.equals("flood") || feature.equals("f")) {
            FakepixelConfig.floodDetectionEnabled = !FakepixelConfig.floodDetectionEnabled;
            FakepixelConfig.saveConfig();
            String status = ChatUtils.translate(FakepixelConfig.floodDetectionEnabled ? "chatmod.status.enabled" : "chatmod.status.disabled");
            sender.addChatMessage(new ChatComponentText(ChatUtils.translate("chatmod.command.flood.status", status)));
        } else {
            sender.addChatMessage(new ChatComponentText(ChatUtils.translate("chatmod.command.feature.unknown", feature)));
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, net.minecraft.util.BlockPos pos) {
        if (args.length == 1) {
            List<String> options = new ArrayList<String>();
            options.add("timestamp");
            options.add("compact");
            options.add("flood");
            return getListOfStringsMatchingLastWord(args, options);
        }
        return null;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}
