package com.prateek.chatmod.security;

import com.prateek.chatmod.config.FakepixelConfig;

public class StaffRankWhitelist {

    /**
     * Returns true if the given raw chat message contains any staff rank tag.
     * Rank tags are loaded from {@link FakepixelConfig#staffRanksStr} so they can be
     * customised per-server without recompiling.
     */
    public static boolean isStaffRank(String message) {
        for (String rank : FakepixelConfig.getStaffRanks()) {
            if (message.contains(rank)) {
                return true;
            }
        }
        return false;
    }
}