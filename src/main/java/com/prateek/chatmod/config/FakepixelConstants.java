package com.prateek.chatmod.config;

/**
 * Standalone constants kept OUT of FakepixelConfig to prevent
 * OneConfig / GSON reflection from trying to set static-final fields
 * which throws IllegalAccessException on JDK 8.
 */
public final class FakepixelConstants {
    private FakepixelConstants() {}

    public static final String[] COLORS = {"Red", "Yellow", "Gold", "Aqua"};
    public static final String COPY_HOVER_TEXT = "\u00a7bClick to copy this message to your clipboard!";
}
