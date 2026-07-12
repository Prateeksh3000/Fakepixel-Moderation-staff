package com.prateek.chatmod.util;

import net.minecraft.util.StatCollector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChatUtils {

    // Minecraft username rules
    private static final String USERNAME = "([A-Za-z0-9_]{3,16})";

    // <Player> message
    private static final Pattern VANILLA_PATTERN =
            Pattern.compile("<" + USERNAME + ">");

    // Player: message
    private static final Pattern COLON_PATTERN =
            Pattern.compile(USERNAME + ":");

    // Player » message
    private static final Pattern ARROW_PATTERN =
            Pattern.compile(USERNAME + "\\s*[»>\\-]+");

    // [Rank] Player: message
    private static final Pattern RANK_PATTERN =
            Pattern.compile("\\[[^\\]]+\\]\\s*" + USERNAME);

    /**
     * Translates a localization key using Minecraft's StatCollector.
     * Supports optional formatting arguments.
     */
    public static String translate(String key, Object... args) {
        if (args == null || args.length == 0) {
            return StatCollector.translateToLocal(key);
        }
        return StatCollector.translateToLocalFormatted(key, args);
    }

    public static String extractPlayer(String message) {

        Matcher m;

        // <Player>
        m = VANILLA_PATTERN.matcher(message);
        if (m.find()) return m.group(1);

        // [Rank] Player
        m = RANK_PATTERN.matcher(message);
        if (m.find()) return m.group(1);

        // Player:
        m = COLON_PATTERN.matcher(message);
        if (m.find()) return m.group(1);

        // Player »
        m = ARROW_PATTERN.matcher(message);
        if (m.find()) return m.group(1);

        return null;
    }
}