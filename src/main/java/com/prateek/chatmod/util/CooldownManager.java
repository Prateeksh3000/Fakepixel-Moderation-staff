package com.prateek.chatmod.util;

import java.util.HashMap;
import java.util.Map;

/**
 * Manages per-player or per-command cooldowns to prevent spam clicking
 * chat buttons and subsequent command overload.
 */
public class CooldownManager {

    private static final Map<String, Long> cooldowns = new HashMap<String, Long>();

    /**
     * Checks if the given key (e.g. "mute:siamSam") is currently on cooldown.
     * If not, it applies the cooldown and returns false.
     * If it is, it returns true (meaning it should be blocked).
     * 
     * @param key The unique identifier for the action
     * @param cooldownMillis The total cooldown duration in milliseconds
     * @return true if the action is blocked by a cooldown, false otherwise.
     */
    public static boolean isOnCooldown(String key, long cooldownMillis) {
        long now = System.currentTimeMillis();
        Long lastTrigger = cooldowns.get(key);

        if (lastTrigger != null && (now - lastTrigger) < cooldownMillis) {
            return true;
        }

        cooldowns.put(key, now);
        return false;
    }
}
