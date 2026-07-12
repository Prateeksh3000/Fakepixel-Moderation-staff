package com.prateek.chatmod.whitelist;

import com.prateek.chatmod.security.StaffRankWhitelist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;

public class WhitelistManager {

    private static boolean enabled = false;

    public static void updateWhitelist() {

        EntityPlayerSP player = Minecraft.getMinecraft().thePlayer;

        if (player == null)
            return;

        String display = player.getDisplayNameString();

        enabled = StaffRankWhitelist.isStaffRank(display);
    }

    public static boolean isEnabled() {
        return enabled;
    }
}