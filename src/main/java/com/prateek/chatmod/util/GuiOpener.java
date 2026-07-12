package com.prateek.chatmod.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.gameevent.TickEvent;

/**
 * Utility to open a GUI with a 1-tick delay.
 * Fixes issues where GuiChat (chat window) closes right after a client command triggers, 
 * which accidentally closes the newly opened GUI on the same frame.
 */
public class GuiOpener {

    private final GuiScreen gui;
    private int ticks = 0;

    public GuiOpener(GuiScreen gui) {
        this.gui = gui;
    }

    /**
     * Registers a one-time tick listener to open the specified GUI on the next tick.
     * @param gui The GUI screen to open.
     */
    public static void open(GuiScreen gui) {
        MinecraftForge.EVENT_BUS.register(new GuiOpener(gui));
    }

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent event) {
        // Only trigger at the end of the tick
        if (event.phase != TickEvent.Phase.END) return;

        ticks++;
        if (ticks >= 1) {
            // Suppress GUI opens during the post-join window so we don't clobber
            // another mod's inventory slot-binding restoration screen.
            if (!com.prateek.chatmod.event.ChatEventHandler.isJustJoined()) {
                Minecraft.getMinecraft().displayGuiScreen(gui);
            }
            // Self-unregister regardless — we only ever attempt this once.
            MinecraftForge.EVENT_BUS.unregister(this);
        }
    }
}
