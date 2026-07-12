package me.classy.moderation.hud;

import com.prateek.chatmod.config.FakepixelConfig;
import me.classy.moderation.storage.FlaggedPlayersManager;
import me.classy.moderation.storage.PunishmentsDataManager;
import me.classy.moderation.utils.color.ColorPalette;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HudRenderer {
    private static final Minecraft mc = Minecraft.getMinecraft();
    private static final PunishmentsDataManager pdm = new PunishmentsDataManager();
    private static final int padding = 5;

    @SubscribeEvent
    public void onRenderOverlay(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL) {
            return;
        }
        int hudX = 10;
        int hudY = 15;
        int punishmentsHUDWidth = 0;
        if (FakepixelConfig.punishmentsHUD) {
            punishmentsHUDWidth = this.renderHUD("PunishmentsHUD", this.getPunishmentLines(), hudX, hudY);
        }
        int flaggedHUDX = hudX + punishmentsHUDWidth + 15;
        int flaggedHUDWidth = 0;
        if (FakepixelConfig.flaggedListHUD) {
            flaggedHUDWidth = this.renderHUD("FlaggedPlayersHUD", this.getFlaggedPlayersLines(), flaggedHUDX, hudY);
        }
        EntityPlayer target = this.getTargetPlayer();
        if (FakepixelConfig.playerInfoHUD && target != null) {
            int playerInfoHUDX = flaggedHUDX + flaggedHUDWidth + 15;
            this.renderHUD("PlayerInfoHUD", this.getPlayerInfoLines(target), playerInfoHUDX, hudY);
        }

    }

    private int renderHUD(String hudName, String[] lines, int x, int y) {
        int maxWidth = this.getHUDWidth(lines);
        int yOffset = y;
        for (String line : lines) {
            HudRenderer.mc.fontRendererObj.drawStringWithShadow(line, x, yOffset,
                    ColorPalette.TERTIARY.getNormalColor());
            yOffset += HudRenderer.mc.fontRendererObj.FONT_HEIGHT + 5;
        }
        return maxWidth;
    }

    private int getHUDWidth(String[] lines) {
        int maxWidth = 0;
        for (String line : lines) {
            maxWidth = Math.max(maxWidth, HudRenderer.mc.fontRendererObj.getStringWidth(line));
        }
        return maxWidth;
    }

    private String[] getVersionLine() {
        return new String[] { "\u00a7b\u00a7lFakepixel Moderation", "\u00a7eVersion: \u00a7a7.1" };
    }

    private String[] getPunishmentLines() {
        String[] stringArray = new String[4];
        stringArray[0] = "\u00a7b\u00a7lPunishments Data";
        stringArray[1] = "\u00a7eMutes: \u00a7a" + pdm.getDailyMutes();
        stringArray[2] = "\u00a7eBans: \u00a7a" + pdm.getDailyBans();
        stringArray[3] = "\u00a7eTotal: \u00a7a" + pdm.getDailyTotal();
        return stringArray;
    }

    private String[] getFlaggedPlayersLines() {
        FlaggedPlayersManager.Violation[] violations = FlaggedPlayersManager.getRecentViolations();
        if (violations.length == 0) {
            return new String[] { "\u00a7cNo Flagged Players!" };
        }
        String[] result = new String[violations.length + 1];
        result[0] = "\u00a7b\u00a7lRecently Flagged Players";
        for (int i = 0; i < violations.length; ++i) {
            FlaggedPlayersManager.Violation v = violations[i];
            String reasonColor = v.reason.equals("Abuse") ? "\u00a7c" : (v.reason.equals("Flood") ? "\u00a7e" : "\u00a7b");
            result[i + 1] = "\u00a7c- \u00a7e" + v.playerName + " " + reasonColor + "[" + v.reason + "]";
        }
        return result;
    }

    private String[] getPlayerInfoLines(EntityPlayer target) {
        int ping = this.getPing(target);
        String pingColor = ping > 150 || ping == -1 ? "\u00a7c" : "\u00a7a";
        String pingText = ping == -1 ? "\u00a7cnull" : pingColor + ping + "ms";
        return new String[] { "\u00a7b\u00a7lPlayer Information",
                "\u00a7eIGN: " + (target.getDisplayName().getFormattedText() != null
                        ? target.getDisplayName().getFormattedText()
                        : "\u00a7cnull"),
                "\u00a7ePing: " + pingText, "\u00a7eStatus: " + this.getMovementStatus(target) };
    }

    private EntityPlayer getTargetPlayer() {
        return HudRenderer.mc.objectMouseOver != null
                && HudRenderer.mc.objectMouseOver.entityHit instanceof EntityPlayer
                        ? (EntityPlayer) HudRenderer.mc.objectMouseOver.entityHit
                        : null;
    }

    private int getPing(EntityPlayer player) {
        NetworkPlayerInfo info = mc.getNetHandler().getPlayerInfo(player.getUniqueID());
        return info != null ? info.getResponseTime() : -1;
    }

    private String getMovementStatus(EntityPlayer player) {
        if (player.isSneaking()) {
            return "\u00a7aSneaking";
        }
        if (player.capabilities.isCreativeMode) {
            return "\u00a7aFlying";
        }
        if (player.isSprinting()) {
            return "\u00a7aSprinting";
        }
        return "\u00a7aNormal";
    }
}
