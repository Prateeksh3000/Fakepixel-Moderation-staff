package com.prateek.chatmod.command;

import me.classy.moderation.storage.PunishmentsDataManager;
import com.prateek.chatmod.util.ModUtils;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

public class ChatModStatsCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "modstats";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/modstats";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        sender.addChatMessage(new ChatComponentText("§b§l=== Moderation Statistics ==="));

        // ── Daily ─────────────────────────────────────────────────────────────
        int dm  = PunishmentsDataManager.getDailyMutes();
        int db  = PunishmentsDataManager.getDailyBans();
        int dmg = PunishmentsDataManager.getDailyMutesGoal();
        int dbg = PunishmentsDataManager.getDailyBansGoal();

        sender.addChatMessage(new ChatComponentText("§e― Daily ―"));
        sender.addChatMessage(new ChatComponentText("§eMutes: §f" + dm + " / " + (dmg > 0 ? dmg : "∞")));
        sender.addChatMessage(new ChatComponentText("  " + ModUtils.getProgressBar(dm, dmg, 20, "█", "░", "§a", "§8")));
        sender.addChatMessage(new ChatComponentText("§eBans:  §f" + db + " / " + (dbg > 0 ? dbg : "∞")));
        sender.addChatMessage(new ChatComponentText("  " + ModUtils.getProgressBar(db, dbg, 20, "█", "░", "§c", "§8")));

        // ── Weekly ────────────────────────────────────────────────────────────
        int wm  = PunishmentsDataManager.getWeeklyMutes();
        int wb  = PunishmentsDataManager.getWeeklyBans();
        int wmg = PunishmentsDataManager.getWeeklyMutesGoal();
        int wbg = PunishmentsDataManager.getWeeklyBansGoal();

        sender.addChatMessage(new ChatComponentText("§6― Weekly ―"));
        sender.addChatMessage(new ChatComponentText("§6Mutes: §f" + wm + " / " + (wmg > 0 ? wmg : "∞")));
        sender.addChatMessage(new ChatComponentText("  " + ModUtils.getProgressBar(wm, wmg, 20, "█", "░", "§6", "§8")));
        sender.addChatMessage(new ChatComponentText("§6Bans:  §f" + wb + " / " + (wbg > 0 ? wbg : "∞")));
        sender.addChatMessage(new ChatComponentText("  " + ModUtils.getProgressBar(wb, wbg, 20, "█", "░", "§c", "§8")));

        // ── Monthly ───────────────────────────────────────────────────────────
        int mm  = PunishmentsDataManager.getMonthlyMutes();
        int mb  = PunishmentsDataManager.getMonthlyBans();
        int mmg = PunishmentsDataManager.getMonthlyMutesGoal();
        int mbg = PunishmentsDataManager.getMonthlyBansGoal();

        sender.addChatMessage(new ChatComponentText("§d― Monthly ―"));
        sender.addChatMessage(new ChatComponentText("§dMutes: §f" + mm + " / " + (mmg > 0 ? mmg : "∞")));
        sender.addChatMessage(new ChatComponentText("  " + ModUtils.getProgressBar(mm, mmg, 20, "█", "░", "§d", "§8")));
        sender.addChatMessage(new ChatComponentText("§dBans:  §f" + mb + " / " + (mbg > 0 ? mbg : "∞")));
        sender.addChatMessage(new ChatComponentText("  " + ModUtils.getProgressBar(mb, mbg, 20, "█", "░", "§c", "§8")));

        // ── Lifetime ──────────────────────────────────────────────────────────
        sender.addChatMessage(new ChatComponentText("§7― Lifetime ―"));
        sender.addChatMessage(new ChatComponentText("§7Mutes: §f" + PunishmentsDataManager.getLifetimeMutes()));
        sender.addChatMessage(new ChatComponentText("§7Bans:  §f" + PunishmentsDataManager.getLifetimeBans()));
        sender.addChatMessage(new ChatComponentText("§b§l============================"));
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}
