package com.prateek.chatmod.util;

import com.prateek.chatmod.config.FakepixelConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class NotificationManager {
    private static final Queue<Notification> notifications = new LinkedList<Notification>();
    private static final Minecraft mc = Minecraft.getMinecraft();

    public static void addNotification(Notification notification) {
        notifications.add(notification);
    }

    public static void renderNotifications() {
        if (!FakepixelConfig.hoverEnabled && notifications.isEmpty()) {
            return;
        }
        ScaledResolution sr = new ScaledResolution(mc);
        int screenWidth = sr.getScaledWidth();
        int screenHeight = sr.getScaledHeight();
        boolean isChatOpen = mc.currentScreen instanceof GuiChat;
        int currentYOffset = isChatOpen ? 40 : 0;

        Iterator<Notification> iterator = notifications.iterator();
        while (iterator.hasNext()) {
            Notification notification = iterator.next();
            if (notification.isExpired()) {
                iterator.remove();
                continue;
            }
            currentYOffset += renderNotification(notification, screenWidth, screenHeight, currentYOffset) + 5;
        }
    }

    private static int renderNotification(Notification notification, int screenWidth, int screenHeight, int yOffset) {
        int y;
        int x;
        int maxWidth = notification.getMaxWidth();
        String wrappedMessage = ModUtils.wrapText(notification.getMessage(), maxWidth - 20);
        int titleHeight = mc.fontRendererObj.FONT_HEIGHT;
        int messageHeight = mc.fontRendererObj.listFormattedStringToWidth(wrappedMessage, maxWidth - 20).size() * mc.fontRendererObj.FONT_HEIGHT;
        int boxWidth = Math.max(maxWidth, mc.fontRendererObj.getStringWidth(notification.getTitle()) + 20);
        int boxHeight = 10 + titleHeight + 10 + messageHeight + 10;

        switch (notification.getPosition()) {
            case TOP_LEFT:
                x = 10;
                y = 10 + yOffset;
                break;
            case TOP_RIGHT:
                x = screenWidth - boxWidth - 10;
                y = 10 + yOffset;
                break;
            case BOTTOM_LEFT:
                x = 10;
                y = screenHeight - boxHeight - 10 - yOffset;
                break;
            case BOTTOM_RIGHT:
                x = screenWidth - boxWidth - 10;
                y = screenHeight - boxHeight - 10 - yOffset;
                break;
            default:
                return 0;
        }

        int defaultColor = -15395305;
        int statusColor = notification.getColor() != 0 ? notification.getColor() : -12303292;

        ModUtils.drawSmoothRoundedRect(x, y, x + boxWidth, y + boxHeight, 15.0, defaultColor);
        ModUtils.drawSmoothRoundedRect(x, y, x + 4, y + boxHeight, 15.0, statusColor);

        mc.fontRendererObj.drawStringWithShadow(notification.getTitle(), (float) (x + 12), (float) (y + 10), -3092271);
        mc.fontRendererObj.drawSplitString(wrappedMessage, x + 12, y + 10 + titleHeight + 10, maxWidth - 20, -6973802);

        return boxHeight;
    }
}
