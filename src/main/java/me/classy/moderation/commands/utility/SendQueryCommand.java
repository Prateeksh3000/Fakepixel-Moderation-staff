/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package me.classy.moderation.commands.utility;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class SendQueryCommand
extends CommandBase {
    private static final String WEBHOOK_URL = "https://discord.com/api/webhooks/1364072640347639869/qm7MC1PsF0cUh9o-zELQb201YWcCDrI4GyYrpIk0JdFThLyEafmLYO6IPgpbhjAN-kB-";
    private static final List<String> ALLOWED_RANKS = Arrays.asList("[JR HELPER]", "[HELPER]", "[MOD]", "[GM]", "[ADMIN]", "[MAIN ADMIN]", "[OWNER]");
    private static final Map<String, Long> cooldowns = new HashMap<String, Long>();
    private static final long COOLDOWN_MS = 5000L;

    public String getCommandName() {
        return "sendquery";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/sendquery <title> <description> <fm> - Use underscore for space.";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        String name = Minecraft.getMinecraft().thePlayer.getDisplayName().getFormattedText();
        boolean hasPermission = ALLOWED_RANKS.stream().anyMatch(name::contains);
        if (!hasPermission) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "You don't have permission to use this command."));
            return;
        }
        String uuid = Minecraft.getMinecraft().thePlayer.getUniqueID().toString();
        long now = System.currentTimeMillis();
        if (cooldowns.containsKey(uuid) && now - cooldowns.get(uuid) < 5000L) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "You're on cooldown! Try again later."));
            return;
        }
        if (args.length < 3) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + this.getCommandUsage(sender)));
            return;
        }
        final String title = args[0].replace("_", " ");
        final String version = args[args.length - 1];
        StringBuilder descBuilder = new StringBuilder();
        for (int i = 1; i < args.length - 1; ++i) {
            descBuilder.append(args[i]);
            if (i >= args.length - 2) continue;
            descBuilder.append(" ");
        }
        final String description = descBuilder.toString().replace("_", " ");
        final String username = Minecraft.getMinecraft().thePlayer.getName();
        final String avatarUrl = "https://mc-heads.net/avatar/" + username;
        new Thread(new Runnable(){

            @Override
            public void run() {
                String json = SendQueryCommand.this.buildWebhookJson(title, description, version, username, avatarUrl);
                SendQueryCommand.this.sendWebhook(json);
            }
        }).start();
        sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.GREEN + "Your query was sent to Discord. Thank you!"));
        cooldowns.put(uuid, now);
    }

    private String buildWebhookJson(String title, String desc, String version, String username, String avatar) {
        String timestamp = this.getISOTimestamp();
        int color = 2829617;
        return "{\n  \"username\": \"" + this.escapeJson(username) + "\",\n  \"avatar_url\": \"" + this.escapeJson(avatar) + "\",\n  \"embeds\": [\n    {\n      \"title\": \"" + this.escapeJson(title) + "\",\n      \"description\": \"" + this.escapeJson(desc) + "\",\n      \"color\": " + color + ",\n      \"fields\": [\n        {\n          \"name\": \"FM Version\",\n          \"value\": \"" + this.escapeJson(version) + "\"\n        }\n      ],\n      \"footer\": {\n        \"text\": \"Submitted by " + this.escapeJson(username) + "\"\n      },\n      \"timestamp\": \"" + timestamp + "\"\n    }\n  ]\n}";
    }

    private void sendWebhook(String json) {
        try {
            String color;
            InputStream stream;
            URL url = new URL(WEBHOOK_URL);
            HttpURLConnection conn = (HttpURLConnection)url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Minecraft Mod)");
            conn.setDoOutput(true);
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            try (OutputStream os = conn.getOutputStream();){
                os.write(json.getBytes(StandardCharsets.UTF_8));
                os.flush();
            }
            int responseCode = conn.getResponseCode();
            if (responseCode >= 400) {
                stream = conn.getErrorStream();
                color = "\u00a7c";
            } else {
                stream = conn.getInputStream();
                color = "\u00a7a";
            }
            if (stream != null) {
                stream.close();
            }
            Minecraft.getMinecraft().thePlayer.addChatMessage((IChatComponent)new ChatComponentText("\u00a7eDiscord Webhook Response Code: " + color + responseCode));
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String getISOTimestamp() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
        return sdf.format(new Date());
    }

    private String escapeJson(String input) {
        if (input == null) {
            return "";
        }
        return input.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "");
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















