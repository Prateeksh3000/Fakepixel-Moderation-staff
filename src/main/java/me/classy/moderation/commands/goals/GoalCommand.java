/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 */
package me.classy.moderation.commands.goals;

import me.classy.moderation.storage.PunishmentsDataManager;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class GoalCommand
extends CommandBase {
    public String getCommandName() {
        return "mygoal";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/mygoal [check|daily [clear]|weekly [clear]|monthly [clear]|add|set|remove] [daily|weekly|monthly] [mutes|bans] [amount]";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0) {
            this.sendInvalidUsage(sender);
            return;
        }
        switch (args[0].toLowerCase()) {
            case "check": {
                this.handleCheck(sender, args);
                break;
            }
            case "daily": 
            case "weekly": 
            case "monthly": {
                this.handlePeriodCommand(sender, args);
                break;
            }
            case "add": 
            case "set": 
            case "remove": {
                this.handleModification(sender, args);
                break;
            }
            default: {
                this.sendInvalidUsage(sender);
            }
        }
    }

    private void handleCheck(ICommandSender sender, String[] args) {
        if (args.length < 3) {
            this.sendInvalidUsage(sender);
            return;
        }
        boolean goalReached = PunishmentsDataManager.isGoalReached(args[1], args[2]);
        sender.addChatMessage((IChatComponent)new ChatComponentText(goalReached ? "\u00a7aGoal reached!" : "\u00a7cGoal not reached yet."));
    }

    private void handlePeriodCommand(ICommandSender sender, String[] args) {
        if (args.length == 1) {
            this.displayCounts(sender, args[0]);
        } else if (args[1].equalsIgnoreCase("clear")) {
            this.clearGoals(sender, args[0]);
        } else {
            this.sendInvalidUsage(sender);
        }
    }

    private void handleModification(ICommandSender sender, String[] args) {
        if (args.length < 4) {
            this.sendInvalidUsage(sender);
            return;
        }
        try {
            int amount = Integer.parseInt(args[3]);
            this.modifyGoals(sender, args[0], args[1], args[2], amount);
        }
        catch (NumberFormatException e) {
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cAmount must be a valid number!"));
        }
    }

    private void displayCounts(ICommandSender sender, String period) {
        int totalGoal;
        int bansGoal;
        int mutesGoal;
        switch (period.toLowerCase()) {
            case "daily": {
                mutesGoal = PunishmentsDataManager.getDailyMutesGoal();
                bansGoal = PunishmentsDataManager.getDailyBansGoal();
                totalGoal = PunishmentsDataManager.getDailyGoal();
                break;
            }
            case "weekly": {
                mutesGoal = PunishmentsDataManager.getWeeklyMutesGoal();
                bansGoal = PunishmentsDataManager.getWeeklyBansGoal();
                totalGoal = PunishmentsDataManager.getWeeklyGoal();
                break;
            }
            case "monthly": {
                mutesGoal = PunishmentsDataManager.getMonthlyMutesGoal();
                bansGoal = PunishmentsDataManager.getMonthlyBansGoal();
                totalGoal = PunishmentsDataManager.getMonthlyGoal();
                break;
            }
            default: {
                this.sendInvalidUsage(sender);
                return;
            }
        }
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7d\u00a7m-------------------------------\u00a7r"));
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7e" + this.capitalize(period) + " Mutes Goal: \u00a7b" + mutesGoal));
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7e" + this.capitalize(period) + " Bans Goal: \u00a7b" + bansGoal));
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7e" + this.capitalize(period) + " Total Goal: \u00a7b" + totalGoal));
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7d\u00a7m-------------------------------\u00a7r"));
    }

    private void clearGoals(ICommandSender sender, String period) {
        switch (period.toLowerCase()) {
            case "daily": {
                PunishmentsDataManager.clearDailyGoals();
                break;
            }
            case "weekly": {
                PunishmentsDataManager.clearWeeklyGoals();
                break;
            }
            case "monthly": {
                PunishmentsDataManager.clearMonthlyGoals();
                break;
            }
            default: {
                this.sendInvalidUsage(sender);
                return;
            }
        }
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7a" + this.capitalize(period) + " goals cleared!"));
    }

    private void modifyGoals(ICommandSender sender, String action, String period, String type, int amount) {
        String methodSuffix;
        String methodPrefix = action.toLowerCase();
        switch (type.toLowerCase()) {
            case "mutes": {
                methodSuffix = "MutesGoal";
                break;
            }
            case "bans": {
                methodSuffix = "BansGoal";
                break;
            }
            default: {
                sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid type: must be 'mutes' or 'bans'!"));
                return;
            }
        }
        try {
            String methodName = methodPrefix + this.capitalize(period) + methodSuffix;
            PunishmentsDataManager.class.getMethod(methodName, Integer.TYPE).invoke(null, amount);
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7aSuccessfully updated " + period + " " + type + " goal by \u00a7b" + amount + "\u00a7a!"));
        }
        catch (Exception e) {
            e.printStackTrace();
            sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cAn error occurred while processing your command."));
        }
    }

    private void sendInvalidUsage(ICommandSender sender) {
        sender.addChatMessage((IChatComponent)new ChatComponentText("\u00a7cInvalid arguments! \u00a7eUsage: \u00a7b" + this.getCommandUsage(sender)));
    }

    private String capitalize(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















