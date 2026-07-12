/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiIngame
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.WorldRenderer
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.StringUtils
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.GL11
 */
package me.classy.moderation.utils;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class Utils {
    private static final Minecraft mc = Minecraft.getMinecraft();
    static final FontRenderer fr = Utils.mc.fontRendererObj;
    protected static float zLevel;
    public static Pattern patternControlCode;

    public static String withoutColorCodes(String text) {
        return patternControlCode.matcher(text).replaceAll("");
    }

    public static boolean isAreaHovered(int x, int y, int width, int height) {
        int mouseX = Mouse.getX();
        int mouseY = Mouse.getY();
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public static boolean isAreaClicked(int x, int y, int width, int height) {
        int mouseX = Mouse.getX();
        int mouseY = Mouse.getY();
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height && Mouse.isButtonDown((int)0);
    }

    public static void sendMessageToPlayer(String message) {
        if (mc != null && Utils.mc.thePlayer != null) {
            Utils.mc.thePlayer.addChatMessage((IChatComponent)new ChatComponentText("\u00a7b[PUNISHMENTS COUNT] \u00a7c" + message.replace("&", "\u00a7")));
        }
    }

    public static String wrapText(String text, int maxWidth) {
        StringBuilder wrappedText = new StringBuilder();
        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();
        for (String word : words) {
            if (Utils.mc.fontRendererObj.getStringWidth(line + word) <= maxWidth) {
                if (line.length() > 0) {
                    line.append(" ");
                }
                line.append(word);
                continue;
            }
            wrappedText.append((CharSequence)line).append("\n");
            line.setLength(0);
            line.append(word);
        }
        if (line.length() > 0) {
            wrappedText.append((CharSequence)line);
        }
        return wrappedText.toString();
    }

    public static int blendColors(int color1, int color2, float ratio) {
        int r = (int)((1.0f - ratio) * (float)(color1 >> 16 & 0xFF) + ratio * (float)(color2 >> 16 & 0xFF));
        int g = (int)((1.0f - ratio) * (float)(color1 >> 8 & 0xFF) + ratio * (float)(color2 >> 8 & 0xFF));
        int b = (int)((1.0f - ratio) * (float)(color1 & 0xFF) + ratio * (float)(color2 & 0xFF));
        return color1 & 0xFF000000 | r << 16 | g << 8 | b;
    }

    public static void sendTitle(String title, String subtitle, int fadeIn, int stay, int fadeOut) {
        if (mc == null || Utils.mc.ingameGUI == null) {
            return;
        }
        GuiIngame guiIngame = Utils.mc.ingameGUI;
        guiIngame.displayTitle("", null, fadeIn, stay, fadeOut);
        if (Utils.isNotEmpty(title)) {
            guiIngame.displayTitle(Utils.formatText(title), null, fadeIn, stay, fadeOut);
        }
        if (Utils.isNotEmpty(subtitle)) {
            guiIngame.displayTitle(null, Utils.formatText(subtitle), fadeIn, stay, fadeOut);
        }
    }

    public static void sendMainTitle(String title, int fadeIn, int stay, int fadeOut) {
        Utils.sendTitle(title, null, fadeIn, stay, fadeOut);
    }

    public static void sendSubtitle(String subtitle, int fadeIn, int stay, int fadeOut) {
        Utils.sendTitle(null, subtitle, fadeIn, stay, fadeOut);
    }

    private static String formatText(String text) {
        return text.replace("&", "\u00a7");
    }

    private static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }

    public static String formatTimestamp() {
        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");
        return "[" + formatter.format(new Date()) + "]";
    }

    public static boolean isHovered(int x, int y, int width, int height, int mouseX, int mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public static void drawSaveButton(int x, int y, int width, int height, int mouseX, int mouseY) {
        boolean hovered = Utils.isHovered(x, y, width, height, mouseX, mouseY);
        int color = hovered ? new Color(70, 130, 180).getRGB() : new Color(50, 50, 50).getRGB();
        Utils.drawSmoothRoundedRect(x, y, x + width, y + height, 10.0f, color);
        String label = "Save";
        int textWidth = Minecraft.getMinecraft().fontRendererObj.getStringWidth(label);
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(label, (float)(x + (width - textWidth) / 2), (float)(y + (height - 8) / 2), -1);
    }

    public static void drawCancelButton(int x, int y, int width, int height, int mouseX, int mouseY) {
        boolean hovered = Utils.isHovered(x, y, width, height, mouseX, mouseY);
        int color = hovered ? new Color(70, 130, 180).getRGB() : new Color(50, 50, 50).getRGB();
        Utils.drawSmoothRoundedRect(x, y, x + width, y + height, 10.0f, color);
        String label = "Cancel";
        int textWidth = Minecraft.getMinecraft().fontRendererObj.getStringWidth(label);
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(label, (float)(x + (width - textWidth) / 2), (float)(y + (height - 8) / 2), -1);
    }

    public static void drawBackButton(int x, int y, int width, int height, int mouseX, int mouseY) {
        boolean hovered = Utils.isHovered(x, y, width, height, mouseX, mouseY);
        int color = hovered ? new Color(70, 130, 180).getRGB() : new Color(50, 50, 50).getRGB();
        Utils.drawSmoothRoundedRect(x, y, x + width, y + height, 10.0f, color);
        String label = "Back";
        int textWidth = Minecraft.getMinecraft().fontRendererObj.getStringWidth(label);
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(label, (float)(x + (width - textWidth) / 2), (float)(y + (height - 8) / 2), -1);
    }

    public static void enableGL2D() {
        GL11.glDisable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glDepthMask((boolean)true);
        GL11.glEnable((int)2848);
        GL11.glHint((int)3154, (int)4354);
        GL11.glHint((int)3155, (int)4354);
    }

    public static void disableGL2D() {
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2929);
        GL11.glDisable((int)2848);
        GL11.glHint((int)3154, (int)4352);
        GL11.glHint((int)3155, (int)4352);
    }

    public static void drawRoundedRect(float x, float y, float x1, float y1, float radius, int color) {
        int i;
        GL11.glPushAttrib((int)0);
        GL11.glScaled((double)0.5, (double)0.5, (double)0.5);
        x = (float)((double)x * 2.0);
        y = (float)((double)y * 2.0);
        x1 = (float)((double)x1 * 2.0);
        y1 = (float)((double)y1 * 2.0);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glEnable((int)2848);
        Utils.setColor(color);
        GL11.glEnable((int)2848);
        GL11.glBegin((int)9);
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius * -1.0), (double)((double)(y + radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius * -1.0));
        }
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius * -1.0), (double)((double)(y1 - radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius * -1.0));
        }
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius), (double)((double)(y1 - radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius));
        }
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius), (double)((double)(y + radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius));
        }
        GL11.glEnd();
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glDisable((int)2848);
        GL11.glDisable((int)3042);
        GL11.glDisable((int)2848);
        GL11.glScaled((double)2.0, (double)2.0, (double)2.0);
        GL11.glEnable((int)3042);
        GL11.glPopAttrib();
        GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public static void drawSmoothRoundedRect(float x, float y, float x1, float y1, float radius, int color) {
        int i;
        GL11.glPushAttrib((int)1048575);
        GL11.glPushMatrix();
        GL11.glScaled((double)0.5, (double)0.5, (double)0.5);
        x *= 2.0f;
        y *= 2.0f;
        x1 *= 2.0f;
        y1 *= 2.0f;
        GL11.glDisable((int)3553);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glEnable((int)2848);
        GL11.glHint((int)3154, (int)4354);
        Utils.setColor(color);
        GL11.glEnable((int)32823);
        GL11.glPolygonOffset((float)1.0f, (float)1.0f);
        GL11.glBegin((int)6);
        for (i = 0; i <= 90; ++i) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin(Math.toRadians(i)) * (double)(-radius)), (double)((double)(y + radius) + Math.cos(Math.toRadians(i)) * (double)(-radius)));
        }
        for (i = 90; i <= 180; ++i) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin(Math.toRadians(i)) * (double)(-radius)), (double)((double)(y1 - radius) + Math.cos(Math.toRadians(i)) * (double)(-radius)));
        }
        for (i = 0; i <= 90; ++i) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin(Math.toRadians(i)) * (double)radius), (double)((double)(y1 - radius) + Math.cos(Math.toRadians(i)) * (double)radius));
        }
        for (i = 90; i <= 180; ++i) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin(Math.toRadians(i)) * (double)radius), (double)((double)(y + radius) + Math.cos(Math.toRadians(i)) * (double)radius));
        }
        GL11.glEnd();
        GL11.glDisable((int)32823);
        GL11.glLineWidth((float)2.0f);
        GL11.glBegin((int)2);
        for (i = 0; i <= 90; ++i) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin(Math.toRadians(i)) * (double)(-radius)), (double)((double)(y + radius) + Math.cos(Math.toRadians(i)) * (double)(-radius)));
        }
        for (i = 90; i <= 180; ++i) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin(Math.toRadians(i)) * (double)(-radius)), (double)((double)(y1 - radius) + Math.cos(Math.toRadians(i)) * (double)(-radius)));
        }
        for (i = 0; i <= 90; ++i) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin(Math.toRadians(i)) * (double)radius), (double)((double)(y1 - radius) + Math.cos(Math.toRadians(i)) * (double)radius));
        }
        for (i = 90; i <= 180; ++i) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin(Math.toRadians(i)) * (double)radius), (double)((double)(y + radius) + Math.cos(Math.toRadians(i)) * (double)radius));
        }
        GL11.glEnd();
        GL11.glDisable((int)2848);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3553);
        GL11.glPopMatrix();
        GL11.glPopAttrib();
        GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public static void drawRoundedOutline(float x, float y, float x1, float y1, float radius, float lineWidth, int color) {
        int i;
        GL11.glPushAttrib((int)0);
        GL11.glScaled((double)0.5, (double)0.5, (double)0.5);
        x = (float)((double)x * 2.0);
        y = (float)((double)y * 2.0);
        x1 = (float)((double)x1 * 2.0);
        y1 = (float)((double)y1 * 2.0);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        Utils.setColor(color);
        GL11.glEnable((int)2848);
        GL11.glLineWidth((float)lineWidth);
        GL11.glBegin((int)2);
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius * -1.0), (double)((double)(y + radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius * -1.0));
        }
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius * -1.0), (double)((double)(y1 - radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius * -1.0));
        }
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius), (double)((double)(y1 - radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius));
        }
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius), (double)((double)(y + radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius));
        }
        GL11.glEnd();
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glDisable((int)2848);
        GL11.glLineWidth((float)1.0f);
        GL11.glPopAttrib();
        GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public static void drawSelectRoundedRect(float x, float y, float x1, float y1, float radius1, float radius2, float radius3, float radius4, int color) {
        int i;
        GL11.glPushAttrib((int)0);
        GL11.glScaled((double)0.5, (double)0.5, (double)0.5);
        x = (float)((double)x * 2.0);
        y = (float)((double)y * 2.0);
        x1 = (float)((double)x1 * 2.0);
        y1 = (float)((double)y1 * 2.0);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        Utils.setColor(color);
        GL11.glEnable((int)2848);
        GL11.glBegin((int)9);
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius1) + Math.sin((double)i * Math.PI / 180.0) * (double)radius1 * -1.0), (double)((double)(y + radius1) + Math.cos((double)i * Math.PI / 180.0) * (double)radius1 * -1.0));
        }
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius2) + Math.sin((double)i * Math.PI / 180.0) * (double)radius2 * -1.0), (double)((double)(y1 - radius2) + Math.cos((double)i * Math.PI / 180.0) * (double)radius2 * -1.0));
        }
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius3) + Math.sin((double)i * Math.PI / 180.0) * (double)radius3), (double)((double)(y1 - radius3) + Math.cos((double)i * Math.PI / 180.0) * (double)radius3));
        }
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius4) + Math.sin((double)i * Math.PI / 180.0) * (double)radius4), (double)((double)(y + radius4) + Math.cos((double)i * Math.PI / 180.0) * (double)radius4));
        }
        GL11.glEnd();
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glDisable((int)2848);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3553);
        GL11.glScaled((double)2.0, (double)2.0, (double)2.0);
        GL11.glPopAttrib();
        GL11.glLineWidth((float)1.0f);
        GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public static void drawSelectRoundedOutline(float x, float y, float x1, float y1, float radius1, float radius2, float radius3, float radius4, float lineWidth, int color) {
        int i;
        GL11.glPushAttrib((int)0);
        GL11.glScaled((double)0.5, (double)0.5, (double)0.5);
        x = (float)((double)x * 2.0);
        y = (float)((double)y * 2.0);
        x1 = (float)((double)x1 * 2.0);
        y1 = (float)((double)y1 * 2.0);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        Utils.setColor(color);
        GL11.glEnable((int)2848);
        GL11.glLineWidth((float)lineWidth);
        GL11.glBegin((int)2);
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius1) + Math.sin((double)i * Math.PI / 180.0) * (double)radius1 * -1.0), (double)((double)(y + radius1) + Math.cos((double)i * Math.PI / 180.0) * (double)radius1 * -1.0));
        }
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius2) + Math.sin((double)i * Math.PI / 180.0) * (double)radius2 * -1.0), (double)((double)(y1 - radius2) + Math.cos((double)i * Math.PI / 180.0) * (double)radius2 * -1.0));
        }
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius3) + Math.sin((double)i * Math.PI / 180.0) * (double)radius3), (double)((double)(y1 - radius3) + Math.cos((double)i * Math.PI / 180.0) * (double)radius3));
        }
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius4) + Math.sin((double)i * Math.PI / 180.0) * (double)radius4), (double)((double)(y + radius4) + Math.cos((double)i * Math.PI / 180.0) * (double)radius4));
        }
        GL11.glEnd();
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glDisable((int)2848);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3553);
        GL11.glScaled((double)2.0, (double)2.0, (double)2.0);
        GL11.glPopAttrib();
        GL11.glLineWidth((float)1.0f);
        GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public static void setColor(int color) {
        float a = (float)(color >> 24 & 0xFF) / 255.0f;
        float r = (float)(color >> 16 & 0xFF) / 255.0f;
        float g = (float)(color >> 8 & 0xFF) / 255.0f;
        float b = (float)(color & 0xFF) / 255.0f;
        GL11.glColor4f((float)r, (float)g, (float)b, (float)a);
    }

    public static void drawRoundedGradientRectCorner(float x, float y, float x1, float y1, float radius, int color, int color2, int color3, int color4) {
        int i;
        Utils.setColor(-1);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glEnable((int)2848);
        GL11.glShadeModel((int)7425);
        GL11.glPushAttrib((int)0);
        GL11.glScaled((double)0.5, (double)0.5, (double)0.5);
        x = (float)((double)x * 2.0);
        y = (float)((double)y * 2.0);
        x1 = (float)((double)x1 * 2.0);
        y1 = (float)((double)y1 * 2.0);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        Utils.setColor(color);
        GL11.glBegin((int)9);
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius * -1.0), (double)((double)(y + radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius * -1.0));
        }
        Utils.setColor(color2);
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius * -1.0), (double)((double)(y1 - radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius * -1.0));
        }
        Utils.setColor(color3);
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius), (double)((double)(y1 - radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius));
        }
        Utils.setColor(color4);
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius), (double)((double)(y + radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius));
        }
        GL11.glEnd();
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glDisable((int)2848);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3553);
        GL11.glScaled((double)2.0, (double)2.0, (double)2.0);
        GL11.glPopAttrib();
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glDisable((int)2848);
        GL11.glShadeModel((int)7424);
        Utils.setColor(-1);
    }

    public static void drawRoundedGradientOutlineCorner(float x, float y, float x1, float y1, float width, float radius, int color, int color2, int color3, int color4) {
        int i;
        Utils.setColor(-1);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glEnable((int)2848);
        GL11.glShadeModel((int)7425);
        GL11.glPushAttrib((int)0);
        GL11.glScaled((double)0.5, (double)0.5, (double)0.5);
        x = (float)((double)x * 2.0);
        y = (float)((double)y * 2.0);
        x1 = (float)((double)x1 * 2.0);
        y1 = (float)((double)y1 * 2.0);
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        Utils.setColor(color);
        GL11.glLineWidth((float)width);
        GL11.glBegin((int)2);
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius * -1.0), (double)((double)(y + radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius * -1.0));
        }
        Utils.setColor(color2);
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x + radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius * -1.0), (double)((double)(y1 - radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius * -1.0));
        }
        Utils.setColor(color3);
        for (i = 0; i <= 90; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius), (double)((double)(y1 - radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius));
        }
        Utils.setColor(color4);
        for (i = 90; i <= 180; i += 3) {
            GL11.glVertex2d((double)((double)(x1 - radius) + Math.sin((double)i * Math.PI / 180.0) * (double)radius), (double)((double)(y + radius) + Math.cos((double)i * Math.PI / 180.0) * (double)radius));
        }
        GL11.glEnd();
        GL11.glLineWidth((float)1.0f);
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glDisable((int)2848);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3553);
        GL11.glScaled((double)2.0, (double)2.0, (double)2.0);
        GL11.glPopAttrib();
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glDisable((int)2848);
        GL11.glShadeModel((int)7424);
        Utils.setColor(-1);
    }

    public static void drawImage(ResourceLocation image, float x, float y, float width, float height, float alpha) {
        GL11.glPushMatrix();
        GL11.glDisable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glDepthMask((boolean)false);
        OpenGlHelper.glBlendFunc((int)770, (int)771, (int)1, (int)0);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)alpha);
        mc.getTextureManager().bindTexture(image);
        Gui.drawModalRectWithCustomSizedTexture((int)((int)x), (int)((int)y), (float)0.0f, (float)0.0f, (int)((int)width), (int)((int)height), (float)width, (float)height);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2929);
        GL11.glPopMatrix();
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public static void drawImage(ResourceLocation image, int x, int y, float width, float height, float alpha) {
        GL11.glPushMatrix();
        GL11.glDisable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glDepthMask((boolean)false);
        OpenGlHelper.glBlendFunc((int)770, (int)771, (int)1, (int)0);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)alpha);
        mc.getTextureManager().bindTexture(image);
        Gui.drawModalRectWithCustomSizedTexture((int)x, (int)y, (float)0.0f, (float)0.0f, (int)((int)width), (int)((int)height), (float)width, (float)height);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2929);
        GL11.glPopMatrix();
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public static void drawImage(ResourceLocation image, float x, float y, float width, float height) {
        GL11.glDisable((int)2929);
        GL11.glEnable((int)3042);
        GL11.glDepthMask((boolean)false);
        OpenGlHelper.glBlendFunc((int)770, (int)771, (int)1, (int)0);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        mc.getTextureManager().bindTexture(image);
        Gui.drawModalRectWithCustomSizedTexture((int)((int)x), (int)((int)y), (float)0.0f, (float)0.0f, (int)((int)width), (int)((int)height), (float)width, (float)height);
        GL11.glDepthMask((boolean)true);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2929);
    }

    public static void drawRectWithGradient(int left, int top, int right, int bottom, int startColor, int endColor) {
        float f = (float)(startColor >> 24 & 0xFF) / 255.0f;
        float f1 = (float)(startColor >> 16 & 0xFF) / 255.0f;
        float f2 = (float)(startColor >> 8 & 0xFF) / 255.0f;
        float f3 = (float)(startColor & 0xFF) / 255.0f;
        float f4 = (float)(endColor >> 24 & 0xFF) / 255.0f;
        float f5 = (float)(endColor >> 16 & 0xFF) / 255.0f;
        float f6 = (float)(endColor >> 8 & 0xFF) / 255.0f;
        float f7 = (float)(endColor & 0xFF) / 255.0f;
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.disableAlpha();
        GlStateManager.tryBlendFuncSeparate((int)770, (int)771, (int)1, (int)0);
        GlStateManager.shadeModel((int)7425);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
        worldrenderer.pos((double)right, (double)top, (double)zLevel).color(f1, f2, f3, f).endVertex();
        worldrenderer.pos((double)left, (double)top, (double)zLevel).color(f1, f2, f3, f).endVertex();
        worldrenderer.pos((double)left, (double)bottom, (double)zLevel).color(f5, f6, f7, f4).endVertex();
        worldrenderer.pos((double)right, (double)bottom, (double)zLevel).color(f5, f6, f7, f4).endVertex();
        tessellator.draw();
        GlStateManager.shadeModel((int)7424);
        GlStateManager.disableBlend();
        GlStateManager.enableAlpha();
        GlStateManager.enableTexture2D();
    }

    public static void drawGradientString(String text, int x, int y, int startColor, int endColor) {
        Minecraft mc = Minecraft.getMinecraft();
        int textWidth = mc.fontRendererObj.getStringWidth(text);
        for (int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            float ratio = (float)i / (float)(text.length() - 1);
            int color = Utils.blendColors(startColor, endColor, ratio);
            mc.fontRendererObj.drawString(String.valueOf(c), (float)x, (float)y, color, false);
            x += mc.fontRendererObj.getCharWidth(c);
        }
    }

    public static void drawText(String text, int x, int y, double scale, boolean outline) {
        GlStateManager.pushMatrix();
        GlStateManager.scale((double)scale, (double)scale, (double)scale);
        y -= Utils.mc.fontRendererObj.FONT_HEIGHT;
        for (String line : text.split("\n")) {
            y = (int)((double)y + (double)Utils.mc.fontRendererObj.FONT_HEIGHT * scale);
            if (outline) {
                String noColourLine = StringUtils.stripControlCodes((String)line);
                Utils.mc.fontRendererObj.drawString(noColourLine, (float)((int)Math.round((double)x / scale) - 1), (float)((int)Math.round((double)y / scale)), 0, false);
                Utils.mc.fontRendererObj.drawString(noColourLine, (float)((int)Math.round((double)x / scale) + 1), (float)((int)Math.round((double)y / scale)), 0, false);
                Utils.mc.fontRendererObj.drawString(noColourLine, (float)((int)Math.round((double)x / scale)), (float)((int)Math.round((double)y / scale) - 1), 0, false);
                Utils.mc.fontRendererObj.drawString(noColourLine, (float)((int)Math.round((double)x / scale)), (float)((int)Math.round((double)y / scale) + 1), 0, false);
                Utils.mc.fontRendererObj.drawString(line, (float)((int)Math.round((double)x / scale)), (float)((int)Math.round((double)y / scale)), 0xFFFFFF, false);
                continue;
            }
            Utils.mc.fontRendererObj.drawString(line, (float)((int)Math.round((double)x / scale)), (float)((int)Math.round((double)y / scale)), 0xFFFFFF, true);
        }
        GlStateManager.popMatrix();
        GlStateManager.color((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public static void drawCircle(float centerX, float centerY, float radius, int color) {
        int segments = 360;
        GL11.glPushMatrix();
        GL11.glEnable((int)3042);
        GL11.glDisable((int)3553);
        GL11.glBlendFunc((int)770, (int)771);
        float alpha = (float)(color >> 24 & 0xFF) / 255.0f;
        float red = (float)(color >> 16 & 0xFF) / 255.0f;
        float green = (float)(color >> 8 & 0xFF) / 255.0f;
        float blue = (float)(color & 0xFF) / 255.0f;
        GL11.glColor4f((float)red, (float)green, (float)blue, (float)alpha);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(6, DefaultVertexFormats.POSITION_COLOR);
        worldRenderer.pos((double)centerX, (double)centerY, 0.0).endVertex();
        for (int i = 0; i <= segments; ++i) {
            double angle = Math.PI * 2 * (double)i / (double)segments;
            float x = (float)((double)centerX + (double)radius * Math.cos(angle));
            float y = (float)((double)centerY + (double)radius * Math.sin(angle));
            worldRenderer.pos((double)x, (double)y, 0.0).endVertex();
        }
        tessellator.draw();
        GL11.glEnable((int)3553);
        GL11.glDisable((int)3042);
        GL11.glPopMatrix();
    }

    static {
        patternControlCode = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");
    }
}















