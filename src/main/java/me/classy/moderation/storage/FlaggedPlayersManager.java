/*
 * Decompiled with CFR 0.152.
 */
package me.classy.moderation.storage;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.LinkedList;

public class FlaggedPlayersManager {
    private static final File DATA_FOLDER = new File("FakepixelModeration");
    private static final File DATA_FILE = new File(DATA_FOLDER, "flagged_players.json");
    private static LinkedList<Violation> flaggedViolations = new LinkedList<Violation>();

    public static void flagPlayer(String playerName, String reason) {
        synchronized (flaggedViolations) {
            // Remove existing violation for the same player to move them to most recent
            for (int i = 0; i < flaggedViolations.size(); i++) {
                if (flaggedViolations.get(i).playerName.equalsIgnoreCase(playerName)) {
                    flaggedViolations.remove(i);
                    break;
                }
            }

            if (flaggedViolations.size() >= 3) {
                flaggedViolations.poll();
            }
            flaggedViolations.add(new Violation(playerName, reason, System.currentTimeMillis()));
            FlaggedPlayersManager.saveData();
        }
    }

    public static void flagPlayer(String playerName) {
        FlaggedPlayersManager.flagPlayer(playerName, "Unknown");
    }

    public static Violation[] getRecentViolations() {
        synchronized (flaggedViolations) {
            return flaggedViolations.toArray(new Violation[0]);
        }
    }

    @Deprecated
    public static String[] getMostRecentFlaggedPlayers() {
        synchronized (flaggedViolations) {
            String[] names = new String[flaggedViolations.size()];
            for (int i = 0; i < flaggedViolations.size(); i++) {
                names[i] = flaggedViolations.get(i).playerName;
            }
            return names;
        }
    }

    public static void loadData() {
        try {
            if (!DATA_FILE.exists()) return;
            try (FileReader reader = new FileReader(DATA_FILE)) {
                JsonParser parser = new JsonParser();
                JsonElement element = parser.parse((Reader)reader);
                if (element.isJsonArray()) {
                    JsonArray array = element.getAsJsonArray();
                    synchronized (flaggedViolations) {
                        flaggedViolations.clear();
                        for (JsonElement e : array) {
                            if (!e.isJsonObject()) continue;
                            JsonObject obj = e.getAsJsonObject();
                            String name = obj.get("playerName").getAsString();
                            String reason = obj.get("reason").getAsString();
                            long time = obj.get("timestamp").getAsLong();
                            flaggedViolations.add(new Violation(name, reason, time));
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveData() {
        try {
            if (!DATA_FOLDER.exists()) DATA_FOLDER.mkdirs();
            JsonArray array = new JsonArray();
            synchronized (flaggedViolations) {
                for (Violation v : flaggedViolations) {
                    JsonObject obj = new JsonObject();
                    obj.addProperty("playerName", v.playerName);
                    obj.addProperty("reason", v.reason);
                    obj.addProperty("timestamp", v.timestamp);
                    array.add(obj);
                }
            }
            try (FileWriter writer = new FileWriter(DATA_FILE)) {
                writer.write(array.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static class Violation {
        public final String playerName;
        public final String reason;
        public final long timestamp;

        public Violation(String playerName, String reason, long timestamp) {
            this.playerName = playerName;
            this.reason = reason;
            this.timestamp = timestamp;
        }
    }
}















