/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 */
package me.classy.moderation.storage;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import me.classy.moderation.utils.Utils;

public class PunishmentsDataManager {
    private static final File DATA_FOLDER = new File("FakepixelModeration");
    private static final File DATA_FILE = new File(DATA_FOLDER, "punishmentscount.json");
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
                PunishmentsDataManager.saveData();
                return;
            }
            try (FileReader reader = new FileReader(DATA_FILE);){
                JsonParser parser = new JsonParser();
                JsonObject data = parser.parse((Reader)reader).getAsJsonObject();
                dailyMutes = data.has("dailyMutes") ? data.get("dailyMutes").getAsInt() : 0;
                dailyMutesGoal = data.has("dailyMutesGoal") ? data.get("dailyMutesGoal").getAsInt() : 0;
                dailyBans = data.has("dailyBans") ? data.get("dailyBans").getAsInt() : 0;
                dailyBansGoal = data.has("dailyBansGoal") ? data.get("dailyBansGoal").getAsInt() : 0;
                weeklyMutes = data.has("weeklyMutes") ? data.get("weeklyMutes").getAsInt() : 0;
                weeklyMutesGoal = data.has("weeklyMutesGoal") ? data.get("weeklyMutesGoal").getAsInt() : 0;
                weeklyBans = data.has("weeklyBans") ? data.get("weeklyBans").getAsInt() : 0;
                weeklyBansGoal = data.has("weeklyBansGoal") ? data.get("weeklyBansGoal").getAsInt() : 0;
                monthlyMutes = data.has("monthlyMutes") ? data.get("monthlyMutes").getAsInt() : 0;
                monthlyMutesGoal = data.has("monthlyMutesGoal") ? data.get("monthlyMutesGoal").getAsInt() : 0;
                monthlyBans = data.has("monthlyBans") ? data.get("monthlyBans").getAsInt() : 0;
                monthlyBansGoal = data.has("monthlyBansGoal") ? data.get("monthlyBansGoal").getAsInt() : 0;
                lifetimeMutes = data.has("lifetimeMutes") ? data.get("lifetimeMutes").getAsInt() : 0;
                lifetimeBans = data.has("lifetimeBans") ? data.get("lifetimeBans").getAsInt() : 0;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveData() {
        try {
            if (!DATA_FOLDER.exists()) {
                DATA_FOLDER.mkdirs();
            }
            JsonObject data = new JsonObject();
            data.addProperty("dailyMutes", (Number)dailyMutes);
            data.addProperty("dailyMutesGoal", (Number)dailyMutesGoal);
            data.addProperty("dailyBans", (Number)dailyBans);
            data.addProperty("dailyBansGoal", (Number)dailyBansGoal);
            data.addProperty("weeklyMutes", (Number)weeklyMutes);
            data.addProperty("weeklyMutesGoal", (Number)weeklyMutesGoal);
            data.addProperty("weeklyBans", (Number)weeklyBans);
            data.addProperty("weeklyBansGoal", (Number)weeklyBansGoal);
            data.addProperty("monthlyMutes", (Number)monthlyMutes);
            data.addProperty("monthlyMutesGoal", (Number)monthlyMutesGoal);
            data.addProperty("monthlyBans", (Number)monthlyBans);
            data.addProperty("monthlyBansGoal", (Number)monthlyBansGoal);
            data.addProperty("lifetimeMutes", (Number)lifetimeMutes);
            data.addProperty("lifetimeBans", (Number)lifetimeBans);
            try (FileWriter writer = new FileWriter(DATA_FILE);){
                writer.write(data.toString());
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int getDailyMutes() {
        return dailyMutes;
    }

    public static int getDailyBans() {
        return dailyBans;
    }

    public static int getWeeklyMutes() {
        return weeklyMutes;
    }

    public static int getWeeklyBans() {
        return weeklyBans;
    }

    public static int getMonthlyMutes() {
        return monthlyMutes;
    }

    public static int getMonthlyBans() {
        return monthlyBans;
    }

    public static int getLifetimeMutes() {
        return lifetimeMutes;
    }

    public static int getLifetimeBans() {
        return lifetimeBans;
    }

    public static int getDailyMutesGoal() {
        return dailyMutesGoal;
    }

    public static int getDailyBansGoal() {
        return dailyBansGoal;
    }

    public static int getWeeklyMutesGoal() {
        return weeklyMutesGoal;
    }

    public static int getWeeklyBansGoal() {
        return weeklyBansGoal;
    }

    public static int getMonthlyMutesGoal() {
        return monthlyMutesGoal;
    }

    public static int getMonthlyBansGoal() {
        return monthlyBansGoal;
    }

    public static void incrementDailyMutes() {
        ++dailyMutes;
        PunishmentsDataManager.saveData();
    }

    public static void incrementDailyBans() {
        ++dailyBans;
        PunishmentsDataManager.saveData();
    }

    public static void decrementDailyMutes() {
        if (dailyMutes > 0) {
            --dailyMutes;
            PunishmentsDataManager.saveData();
        } else {
            Utils.sendMessageToPlayer("&cYour mutes count is 0. I cannot decrease it further.");
        }
    }

    public static void decrementDailyBans() {
        if (dailyBans > 0) {
            --dailyBans;
            PunishmentsDataManager.saveData();
        } else {
            Utils.sendMessageToPlayer("&cYour bans count is 0. I cannot decrease it further.");
        }
    }

    public static void addDailyMutes(int amount) {
        dailyMutes += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addDailyBans(int amount) {
        dailyBans += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addWeeklyMutes(int amount) {
        weeklyMutes += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addWeeklyBans(int amount) {
        weeklyBans += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addMonthlyMutes(int amount) {
        monthlyMutes += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addMonthlyBans(int amount) {
        monthlyBans += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addLifetimeMutes(int amount) {
        lifetimeMutes += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addLifetimeBans(int amount) {
        lifetimeBans += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addDailyMutesGoal(int amount) {
        dailyMutesGoal += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addDailyBansGoal(int amount) {
        dailyBansGoal += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addWeeklyMutesGoal(int amount) {
        weeklyMutesGoal += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addWeeklyBansGoal(int amount) {
        weeklyBansGoal += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addMonthlyMutesGoal(int amount) {
        monthlyMutesGoal += amount;
        PunishmentsDataManager.saveData();
    }

    public static void addMonthlyBansGoal(int amount) {
        monthlyBansGoal += amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeDailyMutes(int amount) {
        dailyMutes -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeDailyBans(int amount) {
        dailyBans -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeWeeklyMutes(int amount) {
        weeklyMutes -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeWeeklyBans(int amount) {
        weeklyBans -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeMonthlyMutes(int amount) {
        monthlyMutes -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeMonthlyBans(int amount) {
        monthlyBans -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeLifetimeMutes(int amount) {
        lifetimeMutes -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeLifetimeBans(int amount) {
        lifetimeBans -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeDailyMutesGoal(int amount) {
        dailyMutesGoal -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeDailyBansGoal(int amount) {
        dailyBansGoal -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeWeeklyMutesGoal(int amount) {
        weeklyMutesGoal -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeWeeklyBansGoal(int amount) {
        weeklyBansGoal -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeMonthlyMutesGoal(int amount) {
        monthlyMutesGoal -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void removeMonthlyBansGoal(int amount) {
        monthlyBansGoal -= amount;
        PunishmentsDataManager.saveData();
    }

    public static void setDailyMutes(int amount) {
        dailyMutes = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setDailyBans(int amount) {
        dailyBans = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setWeeklyMutes(int amount) {
        weeklyMutes = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setWeeklyBans(int amount) {
        weeklyBans = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setMonthlyMutes(int amount) {
        monthlyMutes = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setMonthlyBans(int amount) {
        monthlyBans = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setLifetimeMutes(int amount) {
        lifetimeMutes = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setLifetimeBans(int amount) {
        lifetimeBans = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setDailyMutesGoal(int amount) {
        dailyMutesGoal = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setDailyBansGoal(int amount) {
        dailyBansGoal = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setWeeklyMutesGoal(int amount) {
        weeklyMutesGoal = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setWeeklyBansGoal(int amount) {
        weeklyBansGoal = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setMonthlyMutesGoal(int amount) {
        monthlyMutesGoal = amount;
        PunishmentsDataManager.saveData();
    }

    public static void setMonthlyBansGoal(int amount) {
        monthlyBansGoal = amount;
        PunishmentsDataManager.saveData();
    }

    public static int getDailyTotal() {
        return dailyMutes + dailyBans;
    }

    public static int getWeeklyTotal() {
        return weeklyMutes + weeklyBans;
    }

    public static int getMonthlyTotal() {
        return monthlyMutes + monthlyBans;
    }

    public static int getLifetimeTotal() {
        return lifetimeMutes + lifetimeBans;
    }

    public static int getDailyGoal() {
        return dailyMutesGoal + dailyBansGoal;
    }

    public static int getWeeklyGoal() {
        return weeklyMutesGoal + weeklyBansGoal;
    }

    public static int getMonthlyGoal() {
        return monthlyMutesGoal + monthlyBansGoal;
    }

    public static void clearDailyCounts() {
        weeklyMutes += dailyMutes;
        weeklyBans += dailyBans;
        monthlyMutes += dailyMutes;
        monthlyBans += dailyBans;
        lifetimeMutes += dailyMutes;
        lifetimeBans += dailyBans;
        dailyMutes = 0;
        dailyBans = 0;
        PunishmentsDataManager.isGoalReached("weekly", "mutes");
        PunishmentsDataManager.isGoalReached("weekly", "bans");
        PunishmentsDataManager.isGoalReached("monthly", "mutes");
        PunishmentsDataManager.isGoalReached("monthly", "bans");
        PunishmentsDataManager.saveData();
    }

    public static void clearDailyGoals() {
        dailyMutesGoal = 0;
        dailyBansGoal = 0;
        PunishmentsDataManager.saveData();
    }

    public static void clearWeeklyCounts() {
        weeklyMutes = 0;
        weeklyBans = 0;
        PunishmentsDataManager.saveData();
    }

    public static void clearWeeklyGoals() {
        weeklyMutesGoal = 0;
        weeklyBansGoal = 0;
        PunishmentsDataManager.saveData();
    }

    public static void clearMonthlyCounts() {
        monthlyMutes = 0;
        monthlyBans = 0;
        PunishmentsDataManager.saveData();
    }

    public static void clearMonthlyGoals() {
        monthlyMutesGoal = 0;
        monthlyBansGoal = 0;
        PunishmentsDataManager.saveData();
    }

    public static boolean isGoalReached(String period, String type) {
        period = period.toLowerCase();
        type = type.toLowerCase();
        switch (period) {
            case "daily": {
                if (type.equals("mutes")) {
                    if (dailyMutes != dailyMutesGoal) break;
                    PunishmentsDataManager.sendGoalMessage("daily", "mutes");
                    return true;
                }
                if (type.equals("bans")) {
                    if (dailyBans != dailyBansGoal) break;
                    PunishmentsDataManager.sendGoalMessage("daily", "bans");
                    return true;
                }
                if (!type.equals("total") || dailyMutes + dailyBans != dailyMutesGoal + dailyBansGoal) break;
                PunishmentsDataManager.sendGoalMessage("daily", "total");
                return true;
            }
            case "weekly": {
                if (type.equals("mutes")) {
                    if (weeklyMutes != weeklyMutesGoal) break;
                    PunishmentsDataManager.sendGoalMessage("weekly", "mutes");
                    return true;
                }
                if (type.equals("bans")) {
                    if (weeklyBans != weeklyBansGoal) break;
                    PunishmentsDataManager.sendGoalMessage("weekly", "bans");
                    return true;
                }
                if (!type.equals("total") || weeklyMutes + weeklyBans != weeklyMutesGoal + weeklyBansGoal) break;
                PunishmentsDataManager.sendGoalMessage("weekly", "total");
                return true;
            }
            case "monthly": {
                if (type.equals("mutes")) {
                    if (monthlyMutes != monthlyMutesGoal) break;
                    PunishmentsDataManager.sendGoalMessage("monthly", "mutes");
                    return true;
                }
                if (type.equals("bans")) {
                    if (monthlyBans != monthlyBansGoal) break;
                    PunishmentsDataManager.sendGoalMessage("monthly", "bans");
                    return true;
                }
                if (!type.equals("total") || monthlyMutes + monthlyBans != monthlyMutesGoal + monthlyBansGoal) break;
                PunishmentsDataManager.sendGoalMessage("monthly", "total");
                return true;
            }
            default: {
                throw new IllegalArgumentException("Invalid period: " + period);
            }
        }
        return false;
    }

    private static void sendGoalMessage(String period, String type) {
        String periodFormatted = period.substring(0, 1).toUpperCase() + period.substring(1);
        String typeFormatted = type.equals("total") ? "overall" : type;
        String message = String.format("\u00a7aCongratulations! \u00a7eYou have reached your \u00a7b%s %s \u00a7egoal!", periodFormatted, typeFormatted);
        Utils.sendMessageToPlayer(message);
    }
}















