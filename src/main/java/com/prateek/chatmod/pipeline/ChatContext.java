package com.prateek.chatmod.pipeline;

import net.minecraft.util.IChatComponent;

public class ChatContext {

    private IChatComponent component;
    private boolean cancelled;

    public ChatContext(IChatComponent component) {
        this.component = component;
    }

    public IChatComponent getComponent() {
        return component;
    }

    public void setComponent(IChatComponent component) {
        this.component = component;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }
}