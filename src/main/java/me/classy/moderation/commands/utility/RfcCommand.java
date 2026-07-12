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
package me.classy.moderation.commands.utility;

import java.util.HashSet;
import java.util.Set;
import me.classy.moderation.NotificationManager;
import me.classy.moderation.utils.Notification;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class RfcCommand
extends CommandBase {
    private final Set<String> playerMap = new HashSet<String>();

    public String getCommandName() {
        return "rfc";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/rfc <add/remove/list> <player1> <player2> ... | /rfc to execute";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0) {
            this.executeStoredRemovals();
            return;
        }
        if (args.length == 1 && !this.isCommandAction(args[0])) {
            this.executeRemoveFromCore(args[0], sender);
            return;
        }
        switch (args[0].toLowerCase()) {
            case "add": {
                this.addPlayers(args, sender);
                break;
            }
            case "remove": {
                this.removePlayers(args, sender);
                break;
            }
            case "list": {
                this.listPlayers(sender);
                break;
            }
            default: {
                sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Invalid action. Use 'add', 'remove', or 'list'."));
            }
        }
    }

    private boolean isCommandAction(String arg) {
        return arg.equalsIgnoreCase("add") || arg.equalsIgnoreCase("remove") || arg.equalsIgnoreCase("list");
    }

    private void executeRemoveFromCore(String player, ICommandSender sender) {
        Minecraft.getMinecraft().thePlayer.sendChatMessage("/removefromcore " + player);
        this.sendNotification("Fakepixel Moderation", "Executed /removefromcore for player: " + player, Notification.Position.BOTTOM_RIGHT);
    }

    private void executeStoredRemovals() {
        if (this.playerMap.isEmpty()) {
            this.sendNotification("Fakepixel Moderation", "Player list is empty.", Notification.Position.BOTTOM_RIGHT);
            return;
        }
        new Thread(new Runnable(){

            @Override
            public void run() {
                for (String player : RfcCommand.this.playerMap) {
                    Minecraft.getMinecraft().thePlayer.sendChatMessage("/removefromcore " + player);
                    try {
                        Thread.sleep(2000L);
                    }
                    catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                RfcCommand.this.sendNotification("Fakepixel Moderation", "Executed /removefromcore for all stored players.", Notification.Position.BOTTOM_RIGHT);
                RfcCommand.this.playerMap.clear();
            }
        }).start();
    }

    private void addPlayers(String[] args, ICommandSender sender) {
        if (args.length < 2) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Usage: " + this.getCommandUsage(sender)));
            return;
        }
        for (int i = 1; i < args.length; ++i) {
            this.playerMap.add(args[i]);
        }
        this.sendNotification("Fakepixel Moderation", "Added players to the list.", Notification.Position.BOTTOM_RIGHT);
    }

    private void removePlayers(String[] args, ICommandSender sender) {
        if (args.length < 2) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "Usage: " + this.getCommandUsage(sender)));
            return;
        }
        for (int i = 1; i < args.length; ++i) {
            this.playerMap.remove(args[i]);
        }
        this.sendNotification("Fakepixel Moderation", "Removed players from the list.", Notification.Position.BOTTOM_RIGHT);
    }

    private void listPlayers(ICommandSender sender) {
        if (this.playerMap.isEmpty()) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "The player list is empty."));
        } else {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.GREEN + "Stored Players: " + String.join((CharSequence)", ", this.playerMap)));
        }
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }

    private void sendNotification(String title, String message, Notification.Position position) {
        Notification notification = new Notification(title, message, 250, 3000L, position);
        NotificationManager.addNotification(notification);
    }
}















