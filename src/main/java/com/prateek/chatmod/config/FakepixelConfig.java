package com.prateek.chatmod.config;

import cc.polyfrost.oneconfig.config.Config;
import cc.polyfrost.oneconfig.config.annotations.*;
import cc.polyfrost.oneconfig.config.data.Mod;
import cc.polyfrost.oneconfig.config.data.ModType;
import cc.polyfrost.oneconfig.config.data.OptionSize;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FakepixelConfig extends Config {

    public static FakepixelConfig INSTANCE;

    // ── Feature Toggles ──────────────────────────────────────────────────────

    @Switch(name = "Compact Chat", category = "Features")
    public static boolean compactChat = true;

    @Switch(name = "Mute Button", category = "Features")
    public static boolean muteButton = true;

    @Switch(name = "Copy Button", category = "Features")
    public static boolean copyEnabled = true;

    @Switch(name = "Timestamps", category = "Features")
    public static boolean timestampEnabled = true;

    @Switch(name = "Flood Detection", category = "Features")
    public static boolean floodDetectionEnabled = true;

    @Switch(name = "Block Flood Messages", category = "Features")
    public static boolean blockFloodMessages = false;

    @Switch(name = "Custom Buttons", category = "Features")
    public static boolean buttonsEnabled = true;

    @Switch(name = "Hover Text", category = "Features")
    public static boolean hoverEnabled = true;

    @Switch(name = "Sanitize Flood Messages", category = "Features")
    public static boolean sanitizeFloodMessages = false;


    @Switch(name = "Spam Filter", category = "Features")
    public static boolean spamDetection = true;

    @Switch(name = "Slur Detection", category = "Features")
    public static boolean slurDetection = true;

    @Switch(name = "Notifications", category = "Features")
    public static boolean notification = true;

    // ── HUD ──────────────────────────────────────────────────────────────────

    @Switch(name = "Show Stats HUD", category = "HUD")
    public static boolean showStatsHud = true;

    @Switch(name = "Show Violation HUD", category = "HUD")
    public static boolean showViolationHud = true;

    @Switch(name = "Punishments HUD", category = "HUD")
    public static boolean punishmentsHUD = true;

    @Switch(name = "Flagged List HUD", category = "HUD")
    public static boolean flaggedListHUD = true;

    @Switch(name = "Player Info HUD", category = "HUD")
    public static boolean playerInfoHUD = true;

    // ── Thresholds ────────────────────────────────────────────────────────────

    @Slider(name = "Screenshot Delay (ms)", category = "Advanced", min = 0, max = 1000)
    public static int screenshotDelay = 0;

    @Slider(name = "Flood Threshold", category = "Features", min = 5, max = 30)
    public static int floodThreshold = 15;

    @Slider(name = "Spam Detection Threshold", category = "Features", min = 1, max = 10)
    public static int spamDetectionThreshold = 3;

    @Slider(name = "Chat Flooding Threshold", category = "Features", min = 1, max = 30)
    public static int chatfloodingDetectionThreshold = 15;

    // ── Visuals ───────────────────────────────────────────────────────────────

    @Dropdown(name = "Highlight Color", category = "Visuals", options = {"Red", "Yellow", "Gold", "Aqua"})
    public static int highlightColorIndex = 0;

    // (COLORS and COPY_HOVER_TEXT live in FakepixelConstants to avoid GSON reflection crash)

    // ── Advanced ──────────────────────────────────────────────────────────────

    @Text(name = "FFMPEG Path", category = "Advanced", size = OptionSize.DUAL)
    public static String ffmpegPath = "";

    @Slider(name = "Replay Record FPS", category = "Advanced", min = 15, max = 120)
    public static int replayRecordFps = 60;

    @Slider(name = "Replay Scale", category = "Advanced", min = 0.25f, max = 1.0f)
    public static float replayScale = 0.75f;

    @Text(name = "Staff Ranks (comma-separated)", category = "Advanced", size = OptionSize.DUAL)
    public static String staffRanksStr = "[JR.HELPER],[HELPER],[MOD],[GM],[ADMIN],[MAIN ADMIN],[SUPPORT]";

    @Text(name = "Channel Prefixes (comma-separated)", category = "Advanced", size = OptionSize.DUAL)
    public static String channelPrefixesStr = "Party >,Guild >,Officer >,Co-op >,From ,To ";

    // ── Message Templates ─────────────────────────────────────────────────────

    @Text(name = "Abuse Alert Title", category = "Messages", size = OptionSize.DUAL)
    public static String abuseAlertTitle = "&cInappropriate Language Alert!";

    @Text(name = "Abuse Alert Message", category = "Messages", size = OptionSize.DUAL)
    public static String abuseAlertMessage = "&ePlayer &a%player% &eflagged for &cinappropriate language&e! Use &7\u2018&b%command%&7\u2019&e. Verify context if words like \u2018shit, fuck, ass\u2019 are used; mute only if targeted.";

    @Text(name = "Flood Alert Title", category = "Messages", size = OptionSize.DUAL)
    public static String floodAlertTitle = "&cChat Flooding Alert!";

    @Text(name = "Flood Alert Message", category = "Messages", size = OptionSize.DUAL)
    public static String floodAlertMessage = "&ePlayer &a%player% &eflagged for &cchat flooding&e! Use &7\u2018&b%command%&7\u2019&e.";

    @Text(name = "Compact Count Format", category = "Messages", size = OptionSize.DUAL)
    public static String compactCountFormat = "&d(%count%)";

    @Text(name = "Compact Hover Text", category = "Messages", size = OptionSize.DUAL)
    public static String compactHoverText = "&fMessage has been sent %count% times";

    @Text(name = "Copy Tag", category = "Messages", size = OptionSize.DUAL)
    public static String copyTag = " &b[COPY]";

    @Text(name = "Mute Detected Msg", category = "Messages", size = OptionSize.DUAL)
    public static String muteDetectedMsg = "&aMute detected! &eNew count: &b%count%";

    @Text(name = "Unmute Detected Msg", category = "Messages", size = OptionSize.DUAL)
    public static String unmuteDetectedMsg = "&cUnmute detected! &eNew count: &b%count%";

    @Text(name = "Ban Detected Msg", category = "Messages", size = OptionSize.DUAL)
    public static String banDetectedMsg = "&a%type% detected! &eNew count: &b%count%";

    @Text(name = "Unban Detected Msg", category = "Messages", size = OptionSize.DUAL)
    public static String unbanDetectedMsg = "&cUnban detected! &eNew count: &b%count%";

    @Text(name = "Goal Reached Msg", category = "Messages", size = OptionSize.DUAL)
    public static String goalReachedMsg = "&a&lCongratulations! &eYou have reached your &b%period% %type% &egoal!";

    @Button(
        name = "Open Custom Buttons Menu",
        text = "Open",
        category = "Advanced"
    )
    public Runnable openCustomButtons = new Runnable() {
        @Override
        public void run() {
            com.prateek.chatmod.util.GuiOpener.open(new com.prateek.chatmod.gui.ChatModButtonGui(null));
        }
    };

    @Text(
        name = "Badwords List",
        description = "Format: word=duration. E.g. shit=1h Minor Chat Infraction",
        category = "Advanced",
        multiline = true,
        size = OptionSize.DUAL
    )
    public static String badWordsStr = "";

    // ── Bad Words (persisted separately via custom save) ──────────────────────

    public static transient Map<String, String> badWords = new java.util.HashMap<>();

    static {
        loadBadWords();
    }

    private static void loadDefaultBadWords() {
        badWords.put("milf", "3h Minor Chat Infraction");
        badWords.put("dilf", "3h Minor Chat Infraction");
        badWords.put("stfu", "3h Minor Chat Infraction");
        badWords.put("mofo", "3h Minor Chat Infraction");
        badWords.put("mfs", "3h Minor Chat Infraction");
        badWords.put("gfys", "3h Minor Chat Infraction");
        badWords.put("gtfo", "3h Minor Chat Infraction");
        badWords.put("soab", "3h Minor Chat Infraction");
        badWords.put("kkk", "3h Minor Chat Infraction");
        badWords.put("dtf", "3h Minor Chat Infraction");
        badWords.put("bkl", "3h Minor Chat Infraction");
        badWords.put("bsdk", "3h Minor Chat Infraction");
        badWords.put("jhatu", "3h Minor Chat Infraction");
        badWords.put("tmkc", "3h Minor Chat Infraction");
        badWords.put("bbc", "3h Minor Chat Infraction");
        badWords.put("aand", "6h Minor Chat Infraction");
        badWords.put("behenchod", "6h Minor Chat Infraction");
        badWords.put("bhadwa", "6h Minor Chat Infraction");
        badWords.put("bhosda", "6h Minor Chat Infraction");
        badWords.put("bhosdike", "6h Minor Chat Infraction");
        badWords.put("bhosdiwala", "6h Minor Chat Infraction");
        badWords.put("bhosadchod", "6h Minor Chat Infraction");
        badWords.put("bur", "6h Minor Chat Infraction");
        badWords.put("chuchi", "6h Minor Chat Infraction");
        badWords.put("gaand", "6h Minor Chat Infraction");
        badWords.put("gandu", "6h Minor Chat Infraction");
        badWords.put("haramjada", "6h Minor Chat Infraction");
        badWords.put("lulli", "6h Minor Chat Infraction");
        badWords.put("lauda", "6h Minor Chat Infraction");
        badWords.put("lund", "6h Minor Chat Infraction");
        badWords.put("lodu", "6h Minor Chat Infraction");
        badWords.put("madarchod", "6h Minor Chat Infraction");
        badWords.put("mooth", "6h Minor Chat Infraction");
        badWords.put("randi", "6h Minor Chat Infraction");
        badWords.put("raand", "6h Minor Chat Infraction");
        badWords.put("choot", "6h Minor Chat Infraction");
        badWords.put("chut", "6h Minor Chat Infraction");
        badWords.put("drug", "6h Minor Chat Infraction");
        badWords.put("ganja", "6h Minor Chat Infraction");
        badWords.put("charas", "6h Minor Chat Infraction");
        badWords.put("cocaine", "6h Minor Chat Infraction");
        badWords.put("boob", "6h Minor Chat Infraction");
        badWords.put("nipple", "6h Minor Chat Infraction");
        badWords.put("douche", "6h Minor Chat Infraction");
        badWords.put("vape", "6h Minor Chat Infraction");
        badWords.put("juul", "6h Minor Chat Infraction");
        badWords.put("cigar", "6h Minor Chat Infraction");
        badWords.put("stripper", "6h Minor Chat Infraction");
        badWords.put("ass", "6h Minor Chat Infraction");
        badWords.put("anal", "6h Minor Chat Infraction");
        badWords.put("arse", "6h Minor Chat Infraction");
        badWords.put("anus", "6h Minor Chat Infraction");
        badWords.put("rimming", "6h Minor Chat Infraction");
        badWords.put("ballsack", "6h Minor Chat Infraction");
        badWords.put("nutsack", "6h Minor Chat Infraction");
        badWords.put("bitch", "6h Minor Chat Infraction");
        badWords.put("bastard", "6h Minor Chat Infraction");
        badWords.put("blowjob", "6h Minor Chat Infraction");
        badWords.put("handjob", "6h Minor Chat Infraction");
        badWords.put("succ", "6h Minor Chat Infraction");
        badWords.put("sex", "6h Minor Chat Infraction");
        badWords.put("fuck", "6h Minor Chat Infraction");
        badWords.put("cum", "6h Minor Chat Infraction");
        badWords.put("jizz", "6h Minor Chat Infraction");
        badWords.put("orgasm", "6h Minor Chat Infraction");
        badWords.put("boner", "6h Minor Chat Infraction");
        badWords.put("fucked", "6h Minor Chat Infraction");
        badWords.put("masturbate", "6h Minor Chat Infraction");
        badWords.put("wank", "6h Minor Chat Infraction");
        badWords.put("penis", "6h Minor Chat Infraction");
        badWords.put("dick", "6h Minor Chat Infraction");
        badWords.put("cock", "6h Minor Chat Infraction");
        badWords.put("porn", "6h Minor Chat Infraction");
        badWords.put("hentai", "6h Minor Chat Infraction");
        badWords.put("shit", "6h Minor Chat Infraction");
        badWords.put("tits", "6h Minor Chat Infraction");
        badWords.put("vagina", "6h Minor Chat Infraction");
        badWords.put("pussy", "6h Minor Chat Infraction");
        badWords.put("twat", "6h Minor Chat Infraction");
        badWords.put("cunt", "6h Minor Chat Infraction");
        badWords.put("clitoris", "6h Minor Chat Infraction");
        badWords.put("urethra", "6h Minor Chat Infraction");
        badWords.put("whore", "6h Minor Chat Infraction");
        badWords.put("prostitute", "6h Minor Chat Infraction");
        badWords.put("thot", "6h Minor Chat Infraction");
        badWords.put("slut", "6h Minor Chat Infraction");
        badWords.put("trafficking", "6h Minor Chat Infraction");
        badWords.put("wanker", "6h Minor Chat Infraction");
        badWords.put("nigger", "40d Major Chat Infraction");
        badWords.put("nigga", "40d Major Chat Infraction");
        badWords.put("honkey", "40d Major Chat Infraction");
        badWords.put("beaner", "40d Major Chat Infraction");
        badWords.put("chink", "40d Major Chat Infraction");
        badWords.put("dalit", "40d Major Chat Infraction");
        badWords.put("retard", "40d Major Chat Infraction");
        badWords.put("pedo", "40d Major Chat Infraction");
        badWords.put("pedophile", "40d Major Chat Infraction");
        badWords.put("paedophile", "40d Major Chat Infraction");
        badWords.put("molestation", "40d Major Chat Infraction");
        badWords.put("molester", "40d Major Chat Infraction");
        badWords.put("gay", "15d Minor Chat Infraction");
        badWords.put("lesbian", "40d Major Chat Infraction");
        badWords.put("trans", "40d Major Chat Infraction");
        badWords.put("queer", "40d Major Chat Infraction");
        badWords.put("jihadi", "40d Major Chat Infraction");
        badWords.put("malaun", "40d Major Chat Infraction");
        badWords.put("chuhra", "40d Major Chat Infraction");
        badWords.put("saai", "40d Major Chat Infraction");
        badWords.put("autistic", "40d Major Chat Infraction");
        badWords.put("autism", "40d Major Chat Infraction");
        badWords.put("bleach", "40d Major Chat Infraction");
        badWords.put("midget", "40d Major Chat Infraction");
        badWords.put("castrate", "40d Major Chat Infraction");
        badWords.put("twink", "40d Major Chat Infraction");
        badWords.put("circumcise", "40d Major Chat Infraction");
        badWords.put("fag", "40d Major Chat Infraction");
        badWords.put("faggot", "40d Major Chat Infraction");
        badWords.put("lulha", "40d Major Chat Infraction");
        badWords.put("cuck", "40d Major Chat Infraction");
        badWords.put("dyke", "40d Major Chat Infraction");
        badWords.put("incest", "40d Major Chat Infraction");
        badWords.put("rape", "40d Major Chat Infraction");
        badWords.put("rapist", "40d Major Chat Infraction");
    }

    private static void loadBadWords() {
        if (badWordsStr == null || badWordsStr.trim().isEmpty()) {
            loadDefaultBadWords();
            saveBadWords();
            return;
        }
        badWords.clear();
        for (String line : badWordsStr.split("\n")) {
            String[] parts = line.split("=", 2);
            if (parts.length == 2) {
                badWords.put(parts[0].trim().toLowerCase(), parts[1].trim());
            }
        }
    }

    public static void saveBadWords() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : badWords.entrySet()) {
            sb.append(entry.getKey()).append("=").append(entry.getValue()).append("\n");
        }
        badWordsStr = sb.toString();
        // Trigger OneConfig to save the string
        saveConfig();
    }

    // ── Internal Listener Support ─────────────────────────────────────────────

    private static transient final List<Runnable> listeners = new ArrayList<>();

    public static void registerListener(Runnable listener) {
        listeners.add(listener);
    }

    public static void notifyListeners() {
        // Sync badWords back if the user changed the string directly in GUI
        loadBadWords();
        for (Runnable listener : listeners) {
            try { listener.run(); } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // ── Static Save Helper ────────────────────────────────────────────────────

    public static void saveConfig() {
        if (INSTANCE != null) {
            INSTANCE.save();
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    public static List<String> getStaffRanks() {
        List<String> list = new ArrayList<>();
        for (String s : staffRanksStr.split(",")) {
            if (!s.trim().isEmpty()) list.add(s.trim());
        }
        return list;
    }

    public static List<String> getChannelPrefixes() {
        List<String> list = new ArrayList<>();
        for (String s : channelPrefixesStr.split(",")) {
            if (!s.trim().isEmpty()) list.add(s.trim());
        }
        return list;
    }

    public static int clampReplayFps(int fps) {
        if (fps < 15) return 15;
        if (fps > 120) return 120;
        return fps;
    }

    public static float clampReplayScale(float scale) {
        if (scale < 0.25f) return 0.25f;
        if (scale > 1.0f) return 1.0f;
        return scale;
    }

    // ── Constructor ───────────────────────────────────────────────────────────

    public FakepixelConfig() {
        super(new Mod("Fakepixel Moderation", ModType.UTIL_QOL), "fakepixelmoderation.json");
        initialize();
        loadBadWords(); // Ensure badWords are loaded or defaults restored after OneConfig loads JSON
        INSTANCE = this;
    }
}
