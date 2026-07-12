package me.classy.moderation.utils;

import com.prateek.chatmod.config.FakepixelConfig;
import me.classy.moderation.NotificationManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.ChatComponentText;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotHelper {
    public static void takeScreenshot() {
        final Minecraft mc = Minecraft.getMinecraft();
        final boolean chatWasOpen = mc.currentScreen instanceof net.minecraft.client.gui.GuiChat;
        }
        
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(FakepixelConfig.screenshotDelay);
                } catch (InterruptedException ignored) {}

                mc.addScheduledTask(new Runnable() {
                    @Override
                    public void run() {
                        captureInternal(mc, chatWasOpen);
                    }
                });
            }
        }).start();
    }

    private static void captureInternal(Minecraft mc, boolean chatWasOpen) {
        try {
            Framebuffer framebuffer = mc.getFramebuffer();
            int width = framebuffer.framebufferWidth;
            int height = framebuffer.framebufferHeight;
            ByteBuffer buffer = BufferUtils.createByteBuffer(width * height * 4);
            GL11.glReadPixels(0, 0, width, height, 6408, 5121, buffer);
            BufferedImage image = new BufferedImage(width, height, 1);
            for (int x = 0; x < width; ++x) {
                for (int y = 0; y < height; ++y) {
                    int i = (x + width * y) * 4;
                    int r = buffer.get(i) & 0xFF;
                    int g = buffer.get(i + 1) & 0xFF;
                    int b = buffer.get(i + 2) & 0xFF;
                    int a = buffer.get(i + 3) & 0xFF;
                    int argb = a << 24 | r << 16 | g << 8 | b;
                    image.setRGB(x, height - (y + 1), argb);
                }
            }
            String timestamp = new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss").format(new Date());
            File screenshotsDir = new File(mc.mcDataDir, "mutes");
            if (!screenshotsDir.exists() && !screenshotsDir.mkdirs()) {
                mc.thePlayer.addChatMessage(new ChatComponentText("\u00a7cFailed to create mutes directory."));
                return;
            }
            File file = new File(screenshotsDir, "screenshot-" + timestamp + ".png");
            ImageIO.write(image, "PNG", file);

            if (FakepixelConfig.copyEnabled) {
                ClipboardUtils.copy(image);
                NotificationManager.addNotification(new Notification("\u00a7aScreenshot Saved", "\u00a7eSaved to mutes folder & copied to clipboard!", 200, 3000L, Notification.Position.BOTTOM_RIGHT));
            } else {
                NotificationManager.addNotification(new Notification("\u00a7aScreenshot Saved", "\u00a7eSaved to mutes folder!", 200, 3000L, Notification.Position.BOTTOM_RIGHT));
            }
        }
        catch (IOException e) {
            e.printStackTrace();
            mc.thePlayer.addChatMessage(new ChatComponentText("\u00a7cFailed to save screenshot."));
        }


}
