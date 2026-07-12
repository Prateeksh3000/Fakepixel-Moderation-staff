package com.prateek.chatmod.event;

import com.prateek.chatmod.ChatMod;
import com.prateek.chatmod.pipeline.ChatContext;

import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;

import net.minecraftforge.fml.common.network.FMLNetworkEvent;

public class ChatEventHandler {

    /**
     * Timestamp (ms) of the last time the player connected to a server.
     * Used to suppress GuiOpener during the world-join window so it
     * cannot interfere with another mod's container/slot-binding restoration.
     */
    private static long joinTimestamp = 0L;

    /** Grace period after joining a server during which GuiOpener is suppressed. */
    private static final long JOIN_SUPPRESS_MS = 5000L;

    /**
     * Returns true if we are still within the post-join suppression window.
     * Called by GuiOpener before opening any GUI.
     */
    public static boolean isJustJoined() {
        return System.currentTimeMillis() - joinTimestamp < JOIN_SUPPRESS_MS;
    }

    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Records the server-join timestamp so GuiOpener can suppress itself
     * for the first few seconds after a (re)join.
     */
    @SubscribeEvent
    public void onClientConnected(FMLNetworkEvent.ClientConnectedToServerEvent event) {
        joinTimestamp = System.currentTimeMillis();
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)

    public void onChat(ClientChatReceivedEvent event) {

        // Type 2 = action bar — skip them
        if (event.type == 2)
            return;

        if (ChatMod.PIPELINE == null)
            return;

        String raw = event.message.getUnformattedText();
        String player = com.prateek.chatmod.util.ChatComponentAnalyzer.findPlayer(event.message);

        // Record the chat message for Webhook logging
        com.prateek.chatmod.storage.ChatHistoryManager.record(player != null ? player : "System", raw);

        ChatContext context = new ChatContext(event.message);

        context = ChatMod.PIPELINE.process(context);

        if (context == null)
            return;

        if (context.isCancelled()) {
            event.setCanceled(true);
            return;
        }

        event.message = context.getComponent();
    }
}