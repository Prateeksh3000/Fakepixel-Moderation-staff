package com.prateek.chatmod.storage;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.prateek.chatmod.util.ModUtils;
import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class PunishmentsDataManager {
    private static final File DATA_FOLDER = new File(Minecraft.getMinecraft().mcDataDir, "chatmod");
    private static final File DATA_FILE = new File(DATA_FOLDER, "punishments.json");
    
    private static int dailyMutes = 0;
    private static int dailyMutesGoal = 0;
    private static int dailyBans = 0;
    private static int dailyBansGoal = 0;
    private static int weeklyMutes = 0;
    private static int weeklyMutesGoal = 0;
    private static int weeklyBans = 0;
    private static int weeklyBansGoal = 0;
    private static int monthlyMutes = 0;
    private static int monthlyMutesGoal = 0;
    private static int monthlyBans = 0;
    private static int monthlyBansGoal = 0;
    private static int lifetimeMutes = 0;
    private static int lifetimeBans = 0;

    public static void loadData() {
        try {
            if (!DATA_FILE.exists()) {
                saveData();
                return;
            }
            FileReader reader = new FileReader(DATA_FILE);
            try {
                JsonParser parser = new JsonParser();
                JsonObject data = parser.parse(reader).getAsJsonObject();
                if (data.has("dailyMutes")) dailyMutes = data.get("dailyMutes").getAsInt();
                if (data.has("dailyMutesGoal")) dailyMutesGoal = data.get("dailyMutesGoal").getAsInt();
                if (data.has("dailyBans")) dailyBans = data.get("dailyBans").getAsInt();
                if (data.has("dailyBansGoal")) dailyBansGoal = data.get("dailyBansGoal").getAsInt();
                if (data.has("weeklyMutes")) weeklyMutes = data.get("weeklyMutes").getAsInt();
                if (data.has("weeklyMutesGoal")) weeklyMutesGoal = data.get("weeklyMutesGoal").getAsInt();
                if (data.has("weeklyBans")) weeklyBans = data.get("weeklyBans").getAsInt();
                if (data.has("weeklyBansGoal")) weeklyBansGoal = data.get("weeklyBansGoal").getAsInt();
                if (data.has("monthlyMutes")) monthlyMutes = data.get("monthlyMutes").getAsInt();
                if (data.has("monthlyMutesGoal")) monthlyMutesGoal = data.get("monthlyMutesGoal").getAsInt();
                if (data.has("monthlyBans")) monthlyBans = data.get("monthlyBans").getAsInt();
                if (data.has("monthlyBansGoal")) monthlyBansGoal = data.get("monthlyBansGoal").getAsInt();
                if (data.has("lifetimeMutes")) lifetimeMutes = data.get("lifetimeMutes").getAsInt();
                if (data.has("lifetimeBans")) lifetimeBans = data.get("lifetimeBans").getAsInt();
            } finally {
                reader.close();
            }
        } catch (Exception e) {
            System.err.println("[ChatMod] Failed to load punishments data. Resetting counters.");
            e.printStackTrace();
            resetCounters();
            saveData();
        }
    }

    private static void resetCounters() {
        dailyMutes = 0;
        dailyMutesGoal = 0;
        dailyBans = 0;
        dailyBansGoal = 0;
        weeklyMutes = 0;
        weeklyMutesGoal = 0;
        weeklyBans = 0;
        weeklyBansGoal = 0;
        monthlyMutes = 0;
        monthlyMutesGoal = 0;
        monthlyBans = 0;
        monthlyBansGoal = 0;
        lifetimeMutes = 0;
        lifetimeBans = 0;
    }

    public static void saveData() {
        try {
            if (!DATA_FOLDER.exists()) {
                DATA_FOLDER.mkdirs();
            }
            JsonObject data = new JsonObject();
            data.addProperty("dailyMutes", dailyMutes);
            data.addProperty("dailyMutesGoal", dailyMutesGoal);
            data.addProperty("dailyBans", dailyBans);
            data.addProperty("dailyBansGoal", dailyBansGoal);
            data.addProperty("weeklyMutes", weeklyMutes);
            data.addProperty("weeklyMutesGoal", weeklyMutesGoal);
            data.addProperty("weeklyBans", weeklyBans);
            data.addProperty("weeklyBansGoal", weeklyBansGoal);
            data.addProperty("monthlyMutes", monthlyMutes);
            data.addProperty("monthlyMutesGoal", monthlyMutesGoal);
            data.addProperty("monthlyBans", monthlyBans);
            data.addProperty("monthlyBansGoal", monthlyBansGoal);
            data.addProperty("lifetimeMutes", lifetimeMutes);
            data.addProperty("lifetimeBans", lifetimeBans);
            
            FileWriter writer = new FileWriter(DATA_FILE);
            try {
                writer.write(data.toString());
            } finally {
                writer.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ── Daily getters/setters ──────────────────────────────────────────────────
    public static int getDailyMutes()      { return dailyMutes; }
    public static int getDailyMutesGoal()  { return dailyMutesGoal; }
    public static int getDailyBans()       { return dailyBans; }
    public static int getDailyBansGoal()   { return dailyBansGoal; }

    public static void setDailyMutesGoal(int amount)   { dailyMutesGoal   = amount; saveData(); }
    public static void setDailyBansGoal(int amount)    { dailyBansGoal    = amount; saveData(); }

    // ── Weekly getters/setters ─────────────────────────────────────────────────
    public static int getWeeklyMutes()     { return weeklyMutes; }
    public static int getWeeklyMutesGoal() { return weeklyMutesGoal; }
    public static int getWeeklyBans()      { return weeklyBans; }
    public static int getWeeklyBansGoal()  { return weeklyBansGoal; }

    public static void setWeeklyMutesGoal(int amount)  { weeklyMutesGoal  = amount; saveData(); }
    public static void setWeeklyBansGoal(int amount)   { weeklyBansGoal   = amount; saveData(); }

    // ── Monthly getters/setters ────────────────────────────────────────────────
    public static int getMonthlyMutes()     { return monthlyMutes; }
    public static int getMonthlyMutesGoal() { return monthlyMutesGoal; }
    public static int getMonthlyBans()      { return monthlyBans; }
    public static int getMonthlyBansGoal()  { return monthlyBansGoal; }

    public static void setMonthlyMutesGoal(int amount) { monthlyMutesGoal = amount; saveData(); }
    public static void setMonthlyBansGoal(int amount)  { monthlyBansGoal  = amount; saveData(); }

    // ── Lifetime getters ───────────────────────────────────────────────────────
    public static int getLifetimeMutes() { return lifetimeMutes; }
    public static int getLifetimeBans()  { return lifetimeBans; }

    // ── Increment (updates all three periods simultaneously) ───────────────────
    public static void incrementDailyMutes() {
        dailyMutes++;
        weeklyMutes++;
        monthlyMutes++;
        lifetimeMutes++;
        isGoalReached("daily",   "mutes");
        isGoalReached("weekly",  "mutes");
        isGoalReached("monthly", "mutes");
        saveData();
    }

    public static void incrementDailyBans() {
        dailyBans++;
        weeklyBans++;
        monthlyBans++;
        lifetimeBans++;
        isGoalReached("daily",   "bans");
        isGoalReached("weekly",  "bans");
        isGoalReached("monthly", "bans");
        saveData();
    }

    // ── Decrement (daily only — weekly/monthly are unaffected) ────────────────
    public static void decrementDailyMutes() {
        if (dailyMutes > 0) {
            dailyMutes--;
            saveData();
        } else {
            ModUtils.sendMessageToPlayer("&cYour mutes count is 0. I cannot decrease it further.");
        }
    }

    public static void decrementDailyBans() {
        if (dailyBans > 0) {
            dailyBans--;
            saveData();
        } else {
            ModUtils.sendMessageToPlayer("&cYour bans count is 0. I cannot decrease it further.");
        }
    }

    // ── Reset methods ──────────────────────────────────────────────────────────
    /**
     * Resets the daily counter to zero.
     * Weekly and monthly keep their own running totals (they accumulate
     * independently alongside the daily counter and are NOT affected here).
     */
    public static void resetDailyMutes() {
        dailyMutes = 0;
        saveData();
        ModUtils.sendMessageToPlayer("&aDailyMutes counter reset to &b0&a. Weekly/Monthly totals preserved.");
    }

    public static void resetDailyBans() {
        dailyBans = 0;
        saveData();
        ModUtils.sendMessageToPlayer("&aDailyBans counter reset to &b0&a. Weekly/Monthly totals preserved.");
    }

    public static void resetWeeklyMutes() {
        weeklyMutes = 0;
        saveData();
        ModUtils.sendMessageToPlayer("&aWeeklyMutes counter reset to &b0&a.");
    }

    public static void resetWeeklyBans() {
        weeklyBans = 0;
        saveData();
        ModUtils.sendMessageToPlayer("&aWeeklyBans counter reset to &b0&a.");
    }

    public static void resetMonthlyMutes() {
        monthlyMutes = 0;
        saveData();
        ModUtils.sendMessageToPlayer("&aMonthlyMutes counter reset to &b0&a.");
    }

    public static void resetMonthlyBans() {
        monthlyBans = 0;
        saveData();
        ModUtils.sendMessageToPlayer("&aMonthlyBans counter reset to &b0&a.");
    }

    public static boolean isGoalReached(String period, String type) {
        period = period.toLowerCase();
        type = type.toLowerCase();
        switch (period) {
            case "daily": {
                if (type.equals("mutes") && dailyMutesGoal > 0 && dailyMutes == dailyMutesGoal) {
                    sendGoalMessage("daily", "mutes"); return true;
                }
                if (type.equals("bans")  && dailyBansGoal  > 0 && dailyBans  == dailyBansGoal)  {
                    sendGoalMessage("daily", "bans");  return true;
                }
                break;
            }
            case "weekly": {
                if (type.equals("mutes") && weeklyMutesGoal > 0 && weeklyMutes == weeklyMutesGoal) {
                    sendGoalMessage("weekly", "mutes"); return true;
                }
                if (type.equals("bans")  && weeklyBansGoal  > 0 && weeklyBans  == weeklyBansGoal)  {
                    sendGoalMessage("weekly", "bans");  return true;
                }
                break;
            }
            case "monthly": {
                if (type.equals("mutes") && monthlyMutesGoal > 0 && monthlyMutes == monthlyMutesGoal) {
                    sendGoalMessage("monthly", "mutes"); return true;
                }
                if (type.equals("bans")  && monthlyBansGoal  > 0 && monthlyBans  == monthlyBansGoal)  {
                    sendGoalMessage("monthly", "bans");  return true;
                }
                break;
            }
        }
        return false;
    }

    private static void sendGoalMessage(String period, String type) {
        String p = period.substring(0, 1).toUpperCase() + period.substring(1);
        String message = "&a\u00A7lCongratulations! &eYou have reached your &b" + p + " " + type + " &egoal!";
        ModUtils.sendMessageToPlayer(message);
    }
}

