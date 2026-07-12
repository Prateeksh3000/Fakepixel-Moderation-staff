package com.prateek.chatmod.util;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;

import java.util.List;

public class ModUtils {

    /** Send a message directly to the player's chat */
    public static void sendMessageToPlayer(String message) {
        if (Minecraft.getMinecraft().thePlayer == null) return;
        Minecraft.getMinecraft().thePlayer.addChatMessage(new ChatComponentText(message.replace("&", "\u00a7")));
    }

    public static void drawSmoothRoundedRect(double x, double y, double x2, double y2, double radius, int color) {
        float f = (color >> 24 & 0xFF) / 255.0F;
        float f1 = (color >> 16 & 0xFF) / 255.0F;
        float f2 = (color >> 8 & 0xFF) / 255.0F;
        float f3 = (color & 0xFF) / 255.0F;

        net.minecraft.client.renderer.GlStateManager.enableBlend();
        net.minecraft.client.renderer.GlStateManager.disableTexture2D();
        net.minecraft.client.renderer.GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        net.minecraft.client.renderer.GlStateManager.color(f1, f2, f3, f);

        net.minecraft.client.renderer.Tessellator tessellator = net.minecraft.client.renderer.Tessellator.getInstance();
        net.minecraft.client.renderer.WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, net.minecraft.client.renderer.vertex.DefaultVertexFormats.POSITION);
        
        // Draw the 5 rectangles that make up the cross shape
        drawRectInternal(worldrenderer, x + radius, y, x2 - radius, y + radius);
        drawRectInternal(worldrenderer, x + radius, y2 - radius, x2 - radius, y2);
        drawRectInternal(worldrenderer, x, y + radius, x2, y2 - radius);
        
        // Draw 4 corners
        drawCorner(worldrenderer, x + radius, y + radius, radius, 180);
        drawCorner(worldrenderer, x2 - radius, y + radius, radius, 90);
        drawCorner(worldrenderer, x2 - radius, y2 - radius, radius, 0);
        drawCorner(worldrenderer, x + radius, y2 - radius, radius, 270);
        
        tessellator.draw();

        net.minecraft.client.renderer.GlStateManager.enableTexture2D();
        net.minecraft.client.renderer.GlStateManager.disableBlend();
    }

    private static void drawRectInternal(net.minecraft.client.renderer.WorldRenderer worldrenderer, double x, double y, double x2, double y2) {
        worldrenderer.pos(x, y2, 0.0D).endVertex();
        worldrenderer.pos(x2, y2, 0.0D).endVertex();
        worldrenderer.pos(x2, y, 0.0D).endVertex();
        worldrenderer.pos(x, y, 0.0D).endVertex();
    }

    private static void drawCorner(net.minecraft.client.renderer.WorldRenderer worldrenderer, double x, double y, double radius, int startAngle) {
        for (int i = 0; i <= 90; i += 5) {
            double angle = Math.toRadians(startAngle + i);
            double nextAngle = Math.toRadians(startAngle + i + 5);
            worldrenderer.pos(x, y, 0.0D).endVertex();
            worldrenderer.pos(x + Math.sin(angle) * radius, y + Math.cos(angle) * radius, 0.0D).endVertex();
            worldrenderer.pos(x + Math.sin(nextAngle) * radius, y + Math.cos(nextAngle) * radius, 0.0D).endVertex();
            worldrenderer.pos(x, y, 0.0D).endVertex();
        }
    }

    /** Wrapper for font renderer text wrapping */
    public static String wrapText(String text, int width) {
        List<String> lines = Minecraft.getMinecraft().fontRendererObj.listFormattedStringToWidth(text, width);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lines.size(); i++) {
            sb.append(lines.get(i));
            if (i < lines.size() - 1) sb.append("\n");
        }
        return sb.toString();
    }

    public static String getProgressBar(int current, int goal, int size, String fullChar, String emptyChar, String fullColor, String emptyColor) {
        if (goal <= 0) return "&7[Goal Not Set]";
        
        float percentage = (float) current / goal;
        int completed = (int) (size * percentage);
        if (completed > size) completed = size;
        
        StringBuilder sb = new StringBuilder("&8[&r");
        sb.append(fullColor);
        for (int i = 0; i < completed; i++) {
            sb.append(fullChar);
        }
        sb.append(emptyColor);
        for (int i = completed; i < size; i++) {
            sb.append(emptyChar);
        }
        sb.append("&8]");
        
        return sb.toString().replace("&", "\u00a7");
    }

    public static EnumChatFormatting getColorByChar(String code) {
        if (code == null || code.isEmpty()) return EnumChatFormatting.WHITE;
        char c = code.toLowerCase().charAt(0);
        switch (c) {
            case '0': return EnumChatFormatting.BLACK;
            case '1': return EnumChatFormatting.DARK_BLUE;
            case '2': return EnumChatFormatting.DARK_GREEN;
            case '3': return EnumChatFormatting.DARK_AQUA;
            case '4': return EnumChatFormatting.DARK_RED;
            case '5': return EnumChatFormatting.DARK_PURPLE;
            case '6': return EnumChatFormatting.GOLD;
            case '7': return EnumChatFormatting.GRAY;
            case '8': return EnumChatFormatting.DARK_GRAY;
            case '9': return EnumChatFormatting.BLUE;
            case 'a': return EnumChatFormatting.GREEN;
            case 'b': return EnumChatFormatting.AQUA;
            case 'c': return EnumChatFormatting.RED;
            case 'd': return EnumChatFormatting.LIGHT_PURPLE;
            case 'e': return EnumChatFormatting.YELLOW;
            case 'f': return EnumChatFormatting.WHITE;
            default: return EnumChatFormatting.WHITE;
        }
    }
}
