package com.prateek.chatmod.storage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CompactStorage {

    private static final long EXPIRY_MS = 30000L;

    private static final Map<String, CompactData> map = new HashMap<String, CompactData>();

    // ── Data class ────────────────────────────────────────────────────────────

    public static class CompactData {

        private String lastMessage;
        private int    count;
        private long   lastTime;
        private int    chatLineId;

        public CompactData(String msg, long time, int id) {
            this.lastMessage = msg;
            this.count       = 1;
            this.lastTime    = time;
            this.chatLineId  = id;
        }

        public String getLastMessage()  { return lastMessage; }
        public int    getCount()        { return count; }
        public long   getLastTime()     { return lastTime; }
        public int    getChatLineId()   { return chatLineId; }

        public void setLastMessage(String m) { this.lastMessage = m; }
        public void setCount(int c)          { this.count = c; }
        public void setLastTime(long t)      { this.lastTime = t; }
        public void setChatLineId(int id)    { this.chatLineId = id; }
    }

    // ── API ───────────────────────────────────────────────────────────────────

    public static CompactData get(String player) {
        return map.get(player);
    }

    public static void set(String player, CompactData data) {
        map.put(player, data);
    }

    public static boolean expired(long lastTime) {
        return System.currentTimeMillis() - lastTime > EXPIRY_MS;
    }

    /**
     * Removes all entries whose last-seen time has passed the expiry window.
     * Call this periodically to prevent unbounded memory growth.
     */
    public static void cleanup() {
        Iterator<Map.Entry<String, CompactData>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (expired(it.next().getValue().getLastTime())) {
                it.remove();
            }
        }
    }
}