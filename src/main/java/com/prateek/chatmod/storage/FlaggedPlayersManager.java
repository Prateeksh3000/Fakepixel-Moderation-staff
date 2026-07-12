package com.prateek.chatmod.storage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.minecraft.client.Minecraft;

import java.io.*;
import java.util.LinkedList;
import java.util.List;


public class FlaggedPlayersManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File FILE = new File(new File(Minecraft.getMinecraft().mcDataDir, "config"), "chatmod_violations.json");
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
            saveData();
        }
    }

    public static Violation[] getRecentViolations() {
        synchronized (flaggedViolations) {
            return flaggedViolations.toArray(new Violation[0]);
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

    public static void loadData() {
        if (!FILE.exists()) return;
        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE));
            java.lang.reflect.Type listType = new TypeToken<LinkedList<Violation>>(){}.getType();
            LinkedList<Violation> loaded = GSON.fromJson(reader, listType);
            if (loaded != null) {
                flaggedViolations = loaded;
            }
            reader.close();
        } catch (Exception e) {
            System.err.println("[ChatMod] Failed to load flagged players data. Resetting to empty.");
            e.printStackTrace();
            flaggedViolations = new LinkedList<Violation>();
        }
    }

    public static void saveData() {
        try {
            if (!FILE.getParentFile().exists()) FILE.getParentFile().mkdirs();
            Writer writer = new FileWriter(FILE);
            GSON.toJson(flaggedViolations, writer);
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
