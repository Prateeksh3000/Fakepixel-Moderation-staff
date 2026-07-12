/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package me.classy.moderation;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class FMLogger {
    private static final Logger LOGGER = LogManager.getLogger((String)"FakepixelModeration");
    public static FMLogger INSTANCE = new FMLogger();

    private FMLogger() {
    }

    public static void logInfo(String msg, Object ... args) {
        LOGGER.info("[FM] " + msg, args);
    }

    public static void logWarn(String msg, Object ... args) {
        LOGGER.warn("[FM] " + msg, args);
    }

    public static void logError(String msg, Object ... args) {
        LOGGER.error("[FM] " + msg, args);
    }

    public static void logError(String msg, Throwable throwable, Object ... args) {
        LOGGER.error("[FM] " + msg, new Object[]{throwable, args});
    }

    public static void logDebug(String msg, Object ... args) {
        LOGGER.debug("[FM] " + msg, args);
    }

    public static void logTrace(String msg, Object ... args) {
        LOGGER.trace("[FM] " + msg, args);
    }
}















