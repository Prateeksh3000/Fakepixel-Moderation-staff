package com.prateek.chatmod.command;

import me.classy.moderation.storage.PunishmentsDataManager;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

import java.util.List;

/**
 * /modgoal set  <daily|weekly|monthly> <mutes|bans> <count>  — set a period goal
 * /modgoal reset <daily|weekly|monthly> <mutes|bans>          — zero a period counter
 */
public class ChatModGoalCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "modgoal";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/modgoal <set|reset> <daily|weekly|monthly> <mutes|bans> [count]";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (sender == null) return;

        if (args.length < 3) {
            showUsage(sender);
            return;
        }

        String action = args[0].toLowerCase();
        String period = args[1].toLowerCase();
        String type   = args[2].toLowerCase();

        // Validate period and type
        if (!period.equals("daily") && !period.equals("weekly") && !period.equals("monthly")) {
            sender.addChatMessage(new ChatComponentText("§cUnknown period: " + period + ". Use daily, weekly, or monthly."));
            return;
        }
        if (!type.equals("mutes") && !type.equals("bans")) {
            sender.addChatMessage(new ChatComponentText("§cUnknown type: " + type + ". Use mutes or bans."));
            return;
        }

        if (action.equals("set")) {
            // Need a 4th arg: the count
            if (args.length < 4) {
                sender.addChatMessage(new ChatComponentText("§cUsage: /modgoal set <daily|weekly|monthly> <mutes|bans> <count>"));
                return;
            }
            int count;
            try {
                count = Integer.parseInt(args[3]);
                if (count < 0) throw new NumberFormatException("negative");
            } catch (NumberFormatException e) {
                sender.addChatMessage(new ChatComponentText("§cInvalid count: " + args[3] + ". Must be a non-negative number."));
                return;
            }
            setGoal(sender, period, type, count);

        } else if (action.equals("reset")) {
            resetCounter(sender, period, type);

        } else {
            showUsage(sender);
        }
    }

    // ─────────────────────────────────────────────────────────────────────────

    private void setGoal(ICommandSender sender, String period, String type, int count) {
        if (period.equals("daily")) {
            if (type.equals("mutes")) PunishmentsDataManager.setDailyMutesGoal(count);
            else                      PunishmentsDataManager.setDailyBansGoal(count);
        } else if (period.equals("weekly")) {
            if (type.equals("mutes")) PunishmentsDataManager.setWeeklyMutesGoal(count);
            else                      PunishmentsDataManager.setWeeklyBansGoal(count);
        } else { // monthly
            if (type.equals("mutes")) PunishmentsDataManager.setMonthlyMutesGoal(count);
            else                      PunishmentsDataManager.setMonthlyBansGoal(count);
        }
        String periodCap = capitalize(period);
        String typeCap   = capitalize(type);
        sender.addChatMessage(new ChatComponentText(
            "§a" + periodCap + " " + typeCap + " goal set to §b" + count + "§a."
        ));
    }

    private void resetCounter(ICommandSender sender, String period, String type) {
        if (period.equals("daily")) {
            if (type.equals("mutes")) PunishmentsDataManager.setDailyMutes(0);
            else                      PunishmentsDataManager.setDailyBans(0);
        } else if (period.equals("weekly")) {
            if (type.equals("mutes")) PunishmentsDataManager.setWeeklyMutes(0);
            else                      PunishmentsDataManager.setWeeklyBans(0);
        } else { // monthly
            if (type.equals("mutes")) PunishmentsDataManager.setMonthlyMutes(0);
            else                      PunishmentsDataManager.setMonthlyBans(0);
        }
        
        String periodCap = capitalize(period);
        String typeCap   = capitalize(type);
        sender.addChatMessage(new ChatComponentText(
            "§a" + periodCap + " " + typeCap + " counter has been reset to 0."
        ));
    }

    private void showUsage(ICommandSender sender) {
        sender.addChatMessage(new ChatComponentText("§b§lModGoal Commands:"));
        sender.addChatMessage(new ChatComponentText("§e/modgoal set §f<daily|weekly|monthly> <mutes|bans> <count>"));
        sender.addChatMessage(new ChatComponentText("§e/modgoal reset §f<daily|weekly|monthly> <mutes|bans>"));
    }

    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, net.minecraft.util.BlockPos pos) {
        if (args.length == 1) return getListOfStringsMatchingLastWord(args, "set", "reset");
        if (args.length == 2) return getListOfStringsMatchingLastWord(args, "daily", "weekly", "monthly");
        if (args.length == 3) return getListOfStringsMatchingLastWord(args, "mutes", "bans");
        // 4th arg is count — no completion
        return null;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}
