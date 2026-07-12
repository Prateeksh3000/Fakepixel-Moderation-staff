package com.prateek.chatmod.util;

/**
 * Parses bad-word punishment specs from the config map, e.g. {@code 3h mci} or
 * {@code 40d Major Chat Infraction}.
 */
public final class BadWordPunishment {

    public static final String MINOR_CHAT_INFRACTION = "Minor Chat Infraction";
    public static final String MAJOR_CHAT_INFRACTION = "Major Chat Infraction";

    public final String duration;
    public final String reason;

    public BadWordPunishment(String duration, String reason) {
        this.duration = duration;
        this.reason = reason;
    }

    public String toMuteCommand(String player) {
        return "/mute " + player + " " + duration + " " + reason;
    }

    /** Canonical config form, e.g. {@code 40d Major Chat Infraction}. */
    public String toConfigValue() {
        return duration + " " + reason;
    }

    public static String normalizeSpec(String spec) {
        return parse(spec).toConfigValue();
    }

    public static BadWordPunishment parse(String spec) {
        if (spec == null || spec.trim().isEmpty()) {
            return new BadWordPunishment("1h", MINOR_CHAT_INFRACTION);
        }

        String trimmed = spec.trim();

        if (trimmed.endsWith(" " + MINOR_CHAT_INFRACTION)) {
            String duration = trimmed.substring(0, trimmed.length() - MINOR_CHAT_INFRACTION.length() - 1).trim();
            return new BadWordPunishment(duration, MINOR_CHAT_INFRACTION);
        }

        if (trimmed.endsWith(" " + MAJOR_CHAT_INFRACTION)) {
            String duration = trimmed.substring(0, trimmed.length() - MAJOR_CHAT_INFRACTION.length() - 1).trim();
            return new BadWordPunishment(duration, MAJOR_CHAT_INFRACTION);
        }

        if (trimmed.endsWith(" mci") || "mci".equalsIgnoreCase(trimmed)) {
            String duration = trimmed.equalsIgnoreCase("mci")
                    ? "1h"
                    : trimmed.substring(0, trimmed.length() - 4).trim();
            return new BadWordPunishment(duration, MINOR_CHAT_INFRACTION);
        }

        if (trimmed.endsWith(" mji") || "mji".equalsIgnoreCase(trimmed)) {
            String duration = trimmed.equalsIgnoreCase("mji")
                    ? "1h"
                    : trimmed.substring(0, trimmed.length() - 4).trim();
            return new BadWordPunishment(duration, MAJOR_CHAT_INFRACTION);
        }

        int firstSpace = trimmed.indexOf(' ');
        if (firstSpace > 0) {
            String duration = trimmed.substring(0, firstSpace).trim();
            String reason = expandReasonAbbrev(trimmed.substring(firstSpace + 1).trim());
            return new BadWordPunishment(duration, reason);
        }

        return new BadWordPunishment(trimmed, MINOR_CHAT_INFRACTION);
    }

    private static String expandReasonAbbrev(String reason) {
        if ("mci".equalsIgnoreCase(reason)) {
            return MINOR_CHAT_INFRACTION;
        }
        if ("mji".equalsIgnoreCase(reason)) {
            return MAJOR_CHAT_INFRACTION;
        }
        return reason;
    }
}
