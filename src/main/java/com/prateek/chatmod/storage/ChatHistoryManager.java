package com.prateek.chatmod.storage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ChatHistoryManager {
    
    // Stores the last unformatted chat message for each player
    private static final Map<String, String> lastMessages = new ConcurrentHashMap<String, String>();

    public static void record(String player, String message) {
        if (player != null && message != null) {
            lastMessages.put(player, message);
        }
    }

    public static String getLastMessage(String player) {
        return lastMessages.get(player);
    }
}
