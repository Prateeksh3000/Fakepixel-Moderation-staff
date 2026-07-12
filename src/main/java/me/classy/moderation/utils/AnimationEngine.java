/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 */
package me.classy.moderation.utils;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class AnimationEngine {
    private long prevTime;
    private float animationValue;
    private float startValue;
    private float endValue;
    private boolean isIncreasing;
    private float speed;
    private boolean isAnimating;
    private AnimationListener listener;

    public AnimationEngine(float startValue, float endValue, long durationMs) {
        this(startValue, endValue, durationMs, false);
    }

    public AnimationEngine(float startValue, float endValue, long durationMs, boolean startImmediately) {
        this.startValue = startValue;
        this.endValue = startValue == endValue ? endValue + 1.0f : endValue;
        this.animationValue = startValue;
        this.isIncreasing = endValue > startValue;
        this.speed = Math.abs(startValue - endValue) / (float)durationMs;
        this.isAnimating = startImmediately;
        this.prevTime = Minecraft.getSystemTime();
    }

    public void update(TickEvent.ClientTickEvent event) {
        if (!this.isAnimating) {
            return;
        }
        long currentTime = Minecraft.getSystemTime();
        float deltaTime = (float)(currentTime - this.prevTime) / 1000.0f;
        if (this.isIncreasing) {
            this.animationValue += this.speed * deltaTime * 1000.0f;
            if (this.animationValue >= this.endValue) {
                this.animationValue = this.endValue;
                this.stop();
            }
        } else {
            this.animationValue -= this.speed * deltaTime * 1000.0f;
            if (this.animationValue <= this.endValue) {
                this.animationValue = this.endValue;
                this.stop();
            }
        }
        if (this.listener != null) {
            this.listener.onAnimationUpdate(this.animationValue);
        }
        this.prevTime = currentTime;
    }

    public void start() {
        if (!this.isAnimating) {
            this.isAnimating = true;
            this.prevTime = Minecraft.getSystemTime();
            if (this.listener != null) {
                this.listener.onAnimationStart();
            }
        }
    }

    public void stop() {
        this.isAnimating = false;
        if (this.listener != null) {
            this.listener.onAnimationEnd();
        }
    }

    public void reset() {
        this.animationValue = this.startValue;
        this.prevTime = Minecraft.getSystemTime();
    }

    public void reverse() {
        float temp = this.startValue;
        this.startValue = this.endValue;
        this.endValue = temp;
        this.isIncreasing = !this.isIncreasing;
        this.start();
    }

    public boolean isAnimationDone() {
        return this.animationValue == this.endValue;
    }

    public float getAnimationValue() {
        return this.animationValue;
    }

    public void setListener(AnimationListener listener) {
        this.listener = listener;
    }

    public boolean isAnimating() {
        return this.isAnimating;
    }

    public static interface AnimationListener {
        public void onAnimationStart();

        public void onAnimationUpdate(float var1);

        public void onAnimationEnd();
    }
}















