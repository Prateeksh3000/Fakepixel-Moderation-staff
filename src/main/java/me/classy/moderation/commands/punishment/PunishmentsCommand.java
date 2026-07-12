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

public class PunishmentsCommand
extends CommandBase {
    public String getCommandName() {
        return "myps";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/myps [daily [clear]|weekly [clear]|monthly [clear]|lifetime|add|set|remove] [daily|weekly|monthly|lifetime] [mutes|bans] [amount]";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0) {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid arguments! \u00a7eUsage: \u00a7b" + this.getCommandUsage(sender)));
            return;
        }
        switch (args[0].toLowerCase()) {
            case "daily": {
                this.handleDaily(sender, args);
                break;
            }
            case "weekly": {
                this.handleWeekly(sender, args);
                break;
            }
            case "monthly": {
                this.handleMonthly(sender, args);
                break;
            }
            case "lifetime": {
                this.handleLifetime(sender);
                break;
            }
            case "add": {
                this.handleAdd(sender, args);
                break;
            }
            case "set": {
                this.handleSet(sender, args);
                break;
            }
            case "remove": {
                this.handleRemove(sender, args);
                break;
            }
            default: {
                sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid arguments! \u00a7eUsage: \u00a7b" + this.getCommandUsage(sender)));
            }
        }
    }

    private void handleDaily(ICommandSender sender, String[] args) {
        if (args.length == 1) {
            this.displayCounts(sender, "Daily", PunishmentsDataManager.getDailyMutes(), PunishmentsDataManager.getDailyBans(), PunishmentsDataManager.getDailyTotal());
        } else if (args[1].equalsIgnoreCase("clear")) {
            PunishmentsDataManager.clearDailyCounts();
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7aDaily counts cleared and added to weekly & monthly!"));
        } else {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid arguments for daily! \u00a7eUsage: \u00a7b" + this.getCommandUsage(sender)));
        }
    }

    private void handleWeekly(ICommandSender sender, String[] args) {
        if (args.length == 1) {
            this.displayCounts(sender, "Weekly", PunishmentsDataManager.getWeeklyMutes(), PunishmentsDataManager.getWeeklyBans(), PunishmentsDataManager.getWeeklyTotal());
        } else if (args[1].equalsIgnoreCase("clear")) {
            PunishmentsDataManager.clearWeeklyCounts();
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7aWeekly counts cleared!"));
        } else {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid arguments for weekly! \u00a7eUsage: \u00a7b" + this.getCommandUsage(sender)));
        }
    }

    private void handleMonthly(ICommandSender sender, String[] args) {
        if (args.length == 1) {
            this.displayCounts(sender, "Monthly", PunishmentsDataManager.getMonthlyMutes(), PunishmentsDataManager.getMonthlyBans(), PunishmentsDataManager.getMonthlyTotal());
        } else if (args[1].equalsIgnoreCase("clear")) {
            PunishmentsDataManager.clearMonthlyCounts();
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7aMonthly counts cleared!"));
        } else {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid arguments for monthly! \u00a7eUsage: \u00a7b" + this.getCommandUsage(sender)));
        }
    }

    private void handleLifetime(ICommandSender sender) {
        this.displayCounts(sender, "Lifetime", PunishmentsDataManager.getLifetimeMutes(), PunishmentsDataManager.getLifetimeBans(), PunishmentsDataManager.getLifetimeTotal());
    }

    private void handleAdd(ICommandSender sender, String[] args) {
        if (args.length < 4) {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cUsage: /myps add [daily|weekly|monthly|lifetime] [mutes|bans] [amount]"));
            return;
        }
        try {
            int amount = Integer.parseInt(args[3]);
            switch (args[1].toLowerCase()) {
                case "daily": {
                    this.modifyCounts(sender, args[2], amount, "addDaily");
                    break;
                }
                case "weekly": {
                    this.modifyCounts(sender, args[2], amount, "addWeekly");
                    break;
                }
                case "monthly": {
                    this.modifyCounts(sender, args[2], amount, "addMonthly");
                    break;
                }
                case "lifetime": {
                    this.modifyCounts(sender, args[2], amount, "addLifetime");
                    break;
                }
                default: {
                    sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid category for add!"));
                    break;
                }
            }
        }
        catch (NumberFormatException e) {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cAmount must be a valid number!"));
        }
    }

    private void handleSet(ICommandSender sender, String[] args) {
        if (args.length < 4) {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cUsage: /myps set [daily|weekly|monthly|lifetime] [mutes|bans] [amount]"));
            return;
        }
        try {
            int amount = Integer.parseInt(args[3]);
            switch (args[1].toLowerCase()) {
                case "daily": {
                    this.modifyCounts(sender, args[2], amount, "setDaily");
                    break;
                }
                case "weekly": {
                    this.modifyCounts(sender, args[2], amount, "setWeekly");
                    break;
                }
                case "monthly": {
                    this.modifyCounts(sender, args[2], amount, "setMonthly");
                    break;
                }
                case "lifetime": {
                    this.modifyCounts(sender, args[2], amount, "setLifetime");
                    break;
                }
                default: {
                    sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid category for set!"));
                    break;
                }
            }
        }
        catch (NumberFormatException e) {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cAmount must be a valid number!"));
        }
    }

    private void handleRemove(ICommandSender sender, String[] args) {
        if (args.length < 4) {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cUsage: /myps remove [daily|weekly|monthly|lifetime] [mutes|bans] [amount]"));
            return;
        }
        try {
            int amount = Integer.parseInt(args[3]);
            switch (args[1].toLowerCase()) {
                case "daily": {
                    this.modifyCounts(sender, args[2], amount, "removeDaily");
                    break;
                }
                case "weekly": {
                    this.modifyCounts(sender, args[2], amount, "removeWeekly");
                    break;
                }
                case "monthly": {
                    this.modifyCounts(sender, args[2], amount, "removeMonthly");
                    break;
                }
                case "lifetime": {
                    this.modifyCounts(sender, args[2], amount, "removeLifetime");
                    break;
                }
                default: {
                    sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid category for remove!"));
                    break;
                }
            }
        }
        catch (NumberFormatException e) {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cAmount must be a valid number!"));
        }
    }

    private void displayCounts(ICommandSender sender, String type, int mutes, int bans, int total) {
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7d\u00a7m-------------------------------\u00a7r"));
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7e" + type + " Mutes: \u00a7b" + mutes));
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7e" + type + " Bans: \u00a7b" + bans));
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7e" + type + " Total: \u00a7b" + total));
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7d\u00a7m-------------------------------\u00a7r"));
    }

    private void modifyCounts(ICommandSender sender, String type, int amount, String methodPrefix) {
        try {
            switch (type.toLowerCase()) {
                case "mutes": {
                    PunishmentsDataManager.class.getMethod(methodPrefix + "Mutes", Integer.TYPE).invoke(null, amount);
                    sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7aSuccessfully updated mutes by \u00a7b" + amount + "\u00a7a!"));
                    break;
                }
                case "bans": {
                    PunishmentsDataManager.class.getMethod(methodPrefix + "Bans", Integer.TYPE).invoke(null, amount);
                    sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7aSuccessfully updated bans by \u00a7b" + amount + "\u00a7a!"));
                    break;
                }
                default: {
                    sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid type: must be 'mutes' or 'bans'!"));
                    break;
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cAn error occurred while processing your command."));
        }
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















