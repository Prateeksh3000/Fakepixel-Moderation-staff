package com.prateek.chatmod.util;

import com.prateek.chatmod.config.FakepixelConfig;
import me.classy.moderation.utils.ClipboardUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static File takeScreenshot(String subjectPlayer) {
        final Minecraft mc = Minecraft.getMinecraft();
        
        String timestamp = new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss").format(new Date());
        File screenshotsDir = new File(mc.mcDataDir, "mutes");
        if (!screenshotsDir.exists() && !screenshotsDir.mkdirs()) {
            System.err.println("Failed to create screenshots directory.");
            return null;
        }

        String prefix = (subjectPlayer != null) ? subjectPlayer + "-" : "screenshot-";
        final File file = new File(screenshotsDir, prefix + timestamp + ".png");

        final boolean wasChatOpen = mc.currentScreen instanceof net.minecraft.client.gui.GuiChat;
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
                        captureInternal(mc, file, wasChatOpen);
                    }
                });
            }
        }).start();

        return file;
    }

    private static void captureInternal(Minecraft mc, File file, boolean wasChatOpen) {
        try {
            Framebuffer framebuffer = mc.getFramebuffer();
            int width = framebuffer.framebufferWidth;
            int height = framebuffer.framebufferHeight;
            ByteBuffer buffer = BufferUtils.createByteBuffer(width * height * 4);

            GL11.glReadPixels(0, 0, width, height, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buffer);
            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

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

            ImageIO.write(image, "PNG", file);

            if (FakepixelConfig.copyEnabled) {
                ClipboardUtils.copy(image);
            }

            System.out.println("Screenshot saved: " + file.getAbsolutePath());

        } catch (IOException e) {
            System.err.println("Error taking screenshot: " + e.getMessage());
        }

    }
    public static File findFile(File expectedFile) {
        if (expectedFile == null) return null;
        if (expectedFile.exists() && expectedFile.length() > 0) return expectedFile;

        File screenshotsDir = expectedFile.getParentFile();
        if (screenshotsDir == null) return null;
        
        File[] subDirs = screenshotsDir.listFiles(new java.io.FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return pathname.isDirectory();
            }
        });
        if (subDirs != null) {
            for (File sub : subDirs) {
                File found = new File(sub, expectedFile.getName());
                if (found.exists() && found.length() > 0) return found;
            }
        }
        return null;
    }
}
