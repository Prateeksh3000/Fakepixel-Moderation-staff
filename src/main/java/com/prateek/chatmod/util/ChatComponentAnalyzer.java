package com.prateek.chatmod.util;

import net.minecraft.util.IChatComponent;
import net.minecraft.util.StringUtils;

public class ChatComponentAnalyzer {

        /** Plain text for clipboard copy — no § or & color/format codes. */
    public static String getCopyableText(String raw) {
        if (raw == null || raw.isEmpty()) {
            return "";
        }
        String clean = StringUtils.stripControlCodes(raw);
        clean = clean.replaceAll("(?i)&[0-9a-fk-or]", "");
        return clean.trim();
    }

    public static String findPlayer(IChatComponent component) {

        if (component == null)
            return null;

        String message = component.getUnformattedText();

        // =========================
        // CLEAN MESSAGE
        // =========================

        // Remove § color codes
        String cleanMessage = StringUtils.stripControlCodes(message);

        // Remove & color codes
        cleanMessage = cleanMessage.replaceAll("(?i)&[0-9a-fk-or]", "");

        // Remove timestamp [12:30:00] or [12:30:00 AM]
        cleanMessage = cleanMessage.replaceAll("^\\[\\d{1,2}:\\d{2}:\\d{2}(?:\\s?(?:AM|PM))?\\]\\s*", "");

        // =========================
        // IGNORE PRIVATE CHANNELS & SYSTEM
        // =========================

        if (cleanMessage.startsWith("Party >") || cleanMessage.startsWith("Guild >") ||
                cleanMessage.startsWith("Officer >") || cleanMessage.startsWith("Co-op >") ||
                cleanMessage.startsWith("From ") || cleanMessage.startsWith("To ") ||
                cleanMessage.startsWith("[Server]") || cleanMessage.startsWith("Server >") ||
                cleanMessage.startsWith("Broadcast >") || cleanMessage.startsWith("Info >") ||
                cleanMessage.startsWith("Alert >") || cleanMessage.startsWith("Global >") ||
                cleanMessage.startsWith("Mystery Box >") || cleanMessage.startsWith("Friend >") ||
                cleanMessage.startsWith("System >") || cleanMessage.startsWith("[System]") ||
                cleanMessage.startsWith("Lobby >") || cleanMessage.startsWith("Bazaar >") ||
                cleanMessage.startsWith("Auction >") || cleanMessage.startsWith("Fakepixel >")) {
            return null; // Stop parsing, ignore message
        }

        // =========================
        // EXTRACT PLAYER
        // =========================

        int delimiterIndex = cleanMessage.indexOf(":");
        if (delimiterIndex == -1) {
            delimiterIndex = cleanMessage.indexOf(">");
        }
        
        if (delimiterIndex == -1)
            return null;

        String prefix = cleanMessage.substring(0, delimiterIndex).trim();

        // Robust regex from snippet: ensure it's a player chat message and extract the username
        // Must contain a right-bracket ']', '>', or 'From'/'To' before the name
        // Must have ONLY an optional single symbol between the tag and the name
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("(?:.*\\]|\\b(?:From|To)|>)\\s*(?:[^\\]\\w\\s]\\s*)?([a-zA-Z0-9_]{2,16})$")
                .matcher(prefix);

        if (m.find()) {
            return validatePlayerName(m.group(1));
        }

        // Fallback: match the last word in the prefix if there's no rank tag
        // If the robust regex failed (meaning no brackets/tags were found), then for this to be a valid 
        // unranked player chat, the prefix should JUST be the player's name. It should not contain spaces.
        // This prevents parsing sentences like "Find out more here: url" as a player named "here".
        if (!prefix.contains(" ")) {
            java.util.regex.Matcher fallback = java.util.regex.Pattern.compile("^([a-zA-Z0-9_]{2,16})$").matcher(prefix);
            if (fallback.find()) {
                return validatePlayerName(fallback.group(1));
            }
        }

        return null;
    }

    private static String validatePlayerName(String name) {
        if (name == null) return null;
        String lower = name.toLowerCase();
        if (lower.equals("server") || lower.equals("system") || lower.equals("fakepixel") || 
            lower.equals("broadcast") || lower.equals("alert") || lower.equals("info") ||
            lower.equals("reminder") || lower.equals("note") || lower.equals("warning") ||
            lower.equals("click") || lower.equals("here")) {
            return null;
        }
        return name;
    }
}