package com.prateek.chatmod.util;

import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PendingPunishmentManager {

    public static class PendingPunishment {
        public final String violator;
        public final String command;
        public final File screenshot;
        public final String violationMessage;
        public final long timestamp;

        public PendingPunishment(String violator, String command, File screenshot, String violationMessage) {
            this.violator = violator;
            this.command = command;
            this.screenshot = screenshot;
            this.violationMessage = violationMessage;
            this.timestamp = System.currentTimeMillis();
        }
    }

    private static final Map<String, PendingPunishment> pending = new ConcurrentHashMap<>();
    private static final long TIMEOUT = 10000; // 10 seconds

    public static void addPending(String violator, String command, File screenshot, String violationMessage) {
        pending.put(violator.toLowerCase(), new PendingPunishment(violator, command, screenshot, violationMessage));
    }

    public static PendingPunishment getAndRemove(String violator) {
        PendingPunishment p = pending.remove(violator.toLowerCase());
        if (p != null && System.currentTimeMillis() - p.timestamp < TIMEOUT) {
            return p;
        }
        return null;
    }

    public static void cleanup() {
        long now = System.currentTimeMillis();
        pending.entrySet().removeIf(entry -> now - entry.getValue().timestamp > TIMEOUT);
    }
}
