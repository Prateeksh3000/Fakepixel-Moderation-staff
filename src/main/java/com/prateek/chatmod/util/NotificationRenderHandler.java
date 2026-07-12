package com.prateek.chatmod.util;

import com.prateek.chatmod.config.FakepixelConfig;
import me.classy.moderation.storage.PunishmentsDataManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class NotificationRenderHandler {
    @SubscribeEvent
    public void onRenderGameOverlay(RenderGameOverlayEvent.Post event) {
        if (event.type == RenderGameOverlayEvent.ElementType.ALL) {
            NotificationManager.renderNotifications();

            int currentY = 5;
            currentY = drawStatsHUD(event.resolution, currentY);
            currentY = drawViolationHUD(event.resolution, currentY);
        }
    }

    private int drawStatsHUD(ScaledResolution res, int y) {
        if (!FakepixelConfig.showStatsHud) return y;

        Minecraft mc = Minecraft.getMinecraft();
        if (mc.currentScreen != null && !(mc.currentScreen instanceof net.minecraft.client.gui.GuiChat))
            return y;

        int x = res.getScaledWidth() - 110;

        int m = PunishmentsDataManager.getDailyMutes();
        int b = PunishmentsDataManager.getDailyBans();
        int mg = PunishmentsDataManager.getDailyMutesGoal();
        int bg = PunishmentsDataManager.getDailyBansGoal();

        String text = "\u00a7bM: \u00a7f" + m + (mg > 0 ? "\u00a77/" + mg : "") + " \u00a7c| B: \u00a7f" + b + (bg > 0 ? "\u00a77/" + bg : "");

        ModUtils.drawSmoothRoundedRect(x, y, x + 105, y + 16, 5.0, -15395305);
        ModUtils.drawSmoothRoundedRect(x, y, x + 3, y + 16, 5.0, 0xFF55FFFF);

        mc.fontRendererObj.drawStringWithShadow(text, x + 8, y + 4, -1);

        return y + 20;
    }

    private int drawViolationHUD(ScaledResolution res, int y) {
        if (!FakepixelConfig.showViolationHud) return y;

        Minecraft mc = Minecraft.getMinecraft();
        if (mc.currentScreen != null && !(mc.currentScreen instanceof net.minecraft.client.gui.GuiChat))
            return y;

        me.classy.moderation.storage.FlaggedPlayersManager.Violation[] violations =
            me.classy.moderation.storage.FlaggedPlayersManager.getRecentViolations();

        if (violations.length == 0) return y;

        int width = 105;
        int x = res.getScaledWidth() - width - 5;
        int rowHeight = 18;

        for (int i = violations.length - 1; i >= 0; i--) {
            me.classy.moderation.storage.FlaggedPlayersManager.Violation v = violations[i];

            int accentColor;
            String prefix;

            if ("Abuse".equals(v.reason)) {
                accentColor = 0xFFFF5555;
                prefix = "\u00a7c\u00a7lA";
            } else if ("Flood".equals(v.reason)) {
                accentColor = 0xFFFFFF55;
                prefix = "\u00a7e\u00a7lF";
            } else if ("Spam".equals(v.reason)) {
                accentColor = 0xFF55FFFF;
                prefix = "\u00a7b\u00a7lS";
            } else {
                accentColor = 0xFF55FFFF;
                prefix = "\u00a7b\u00a7l?";
            }

            ModUtils.drawSmoothRoundedRect(x, y, x + width, y + 16, 5.0, -15395305);
            ModUtils.drawSmoothRoundedRect(x, y, x + 3, y + 16, 5.0, accentColor);

            String text = prefix + " \u00a7f" + v.playerName;
            mc.fontRendererObj.drawStringWithShadow(text, x + 6, y + 4, -1);

            y += rowHeight;
        }
        return y;
    }
}
