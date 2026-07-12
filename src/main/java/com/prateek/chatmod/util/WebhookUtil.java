package com.prateek.chatmod.util;

import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WebhookUtil {

    private static final String WEBHOOK_URL = "https://discord.com/api/webhooks/1497301534705320157/4zHUJYNRIBaL0Za-JnW8rLzyEHTMQo6Znd0wrt6YGYTyaMWBzAlUK-6AFY1egeXvsjsP";
    private static final String AUTH_TOKEN = "DyamonicModeration";
    private static final ExecutorService EXECUTOR = Executors.newSingleThreadExecutor();

    public static void sendLog(final String violator, final String command, final File screenshot, String violationMessage) {
        String serverIp = "fakepixel.me";
        try {
            if (Minecraft.getMinecraft().getCurrentServerData() != null) {
                serverIp = Minecraft.getMinecraft().getCurrentServerData().serverIP;
            }
        } catch (Exception e) {
            // Ignore
        }

        String moderator = Minecraft.getMinecraft().getSession().getUsername();
        
        String chat = violationMessage;
        if (chat == null || chat.isEmpty()) {
            chat = com.prateek.chatmod.storage.ChatHistoryManager.getLastMessage(violator);
        }
        
        if (chat == null) {
            chat = "Unknown (No recent message recorded)";
        } else {
            chat = net.minecraft.util.StringUtils.stripControlCodes(chat);
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Server_IP: ").append(serverIp).append("\n");
        sb.append("Moderator Username: ").append(moderator).append("\n");
        sb.append("Violater: ").append(violator).append("\n");
        sb.append("Chat: ").append(chat).append("\n");
        sb.append("Command: ").append(command);

        final String content = sb.toString();

        EXECUTOR.submit(new Runnable() {
            @Override
            public void run() {
                try {
                    String boundary = "ChatModBoundary" + System.currentTimeMillis();
                    
                    URL url = new URL(WEBHOOK_URL);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setDoOutput(true);
                    conn.setDoInput(true);
                    conn.setUseCaches(false);
                    conn.setRequestMethod("POST");
                    conn.setRequestProperty("Connection", "Keep-Alive");
                    conn.setRequestProperty("User-Agent", "FakepixelModerator");
                    conn.setRequestProperty("X-Auth-Token", AUTH_TOKEN);
                    conn.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);

                    OutputStream os = conn.getOutputStream();

                    // 1. JSON Payload part
                    JsonObject json = new JsonObject();
                    json.addProperty("content", "```\n" + content + "\n```");
                    
                    os.write(("--" + boundary + "\r\n").getBytes(StandardCharsets.UTF_8));
                    os.write("Content-Disposition: form-data; name=\"payload_json\"\r\n".getBytes(StandardCharsets.UTF_8));
                    os.write("Content-Type: application/json\r\n\r\n".getBytes(StandardCharsets.UTF_8));
                    os.write(json.toString().getBytes(StandardCharsets.UTF_8));
                    os.write("\r\n".getBytes(StandardCharsets.UTF_8));

                    // 2. Image File part
                    if (screenshot != null) {
                        File actualFile = null;
                        // Wait up to 5 seconds for the screenshot to be fully written to disk
                        for (int i = 0; i < 50; i++) {
                            actualFile = ScreenshotUtil.findFile(screenshot);
                            if (actualFile != null) {
                                Thread.sleep(300); // Give it a moment to finish flushing
                                break;
                            }
                            Thread.sleep(100);
                        }

                        if (actualFile != null && actualFile.exists() && actualFile.length() > 0) {
                            os.write(("--" + boundary + "\r\n").getBytes(StandardCharsets.UTF_8));
                            os.write(("Content-Disposition: form-data; name=\"file\"; filename=\"" + actualFile.getName() + "\"\r\n").getBytes(StandardCharsets.UTF_8));
                            os.write("Content-Type: image/png\r\n\r\n".getBytes(StandardCharsets.UTF_8));
                            
                            FileInputStream fis = new FileInputStream(actualFile);
                            byte[] buffer = new byte[8192];
                            int bytesRead;
                            while ((bytesRead = fis.read(buffer)) != -1) {
                                os.write(buffer, 0, bytesRead);
                            }
                            fis.close();
                            os.write("\r\n".getBytes(StandardCharsets.UTF_8));
                        }
                    }

                    // End boundary
                    os.write(("--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));
                    
                    os.flush();
                    os.close();

                    conn.getResponseCode();
                    conn.disconnect();
                } catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}

