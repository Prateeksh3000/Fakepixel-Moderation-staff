/*
 * Decompiled with CFR 0.152.
 */
package me.classy.moderation.utils;

public class Notification {
    private final String title;
    private final String message;
    private final String targetPlayer;
    private final int maxWidth;
    private final long duration;
    private final long startTime;
    private final Position pos;

    public Notification(String title, String message, String targetPlayer, int maxWidth, long duration, Position pos) {
        this.title = title;
        this.message = message;
        this.targetPlayer = targetPlayer;
        this.maxWidth = maxWidth;
        this.duration = duration;
        this.pos = pos;
        this.startTime = System.currentTimeMillis();
    }

    public Notification(String title, String message, int maxWidth, long duration, Position pos) {
        this(title, message, null, maxWidth, duration, pos);
    }

    public boolean isExpired() {
        return System.currentTimeMillis() - this.startTime > this.duration;
    }

    public String getTitle() {
        return this.title;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTargetPlayer() {
        return this.targetPlayer;
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public long getDuration() {
        return this.duration;
    }

    public Position getPosition() {
        return this.pos;
    }

    public static enum Position {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT;

    }
}
