package com.prateek.chatmod;

import com.prateek.chatmod.config.FakepixelConfig;
import com.prateek.chatmod.event.ChatEventHandler;
import com.prateek.chatmod.pipeline.ChatProcessorPipeline;
import com.prateek.chatmod.command.ChatModMuteCommand;
import com.prateek.chatmod.command.ChatModBanCommand;
import com.prateek.chatmod.command.ChatModCopyCommand;
import com.prateek.chatmod.command.ChatModButtonCommand;
import com.prateek.chatmod.model.CustomButtonManager;
import com.prateek.chatmod.command.ChatModStatsCommand;
import com.prateek.chatmod.command.ChatModGoalCommand;
import com.prateek.chatmod.replay.ReplayRecCommand;
import com.prateek.chatmod.replay.ReplayManager;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.client.ClientCommandHandler;

@Mod(
        modid   = ChatMod.MODID,
        name    = ChatMod.NAME,
        version = ChatMod.VERSION,
        clientSideOnly = true
)
public class ChatMod {

    public static final String MODID   = "chatmod";
    public static final String NAME    = "Fakepixel-Moderation";
    public static final String VERSION = "1.0";

    @Mod.Instance(ChatMod.MODID)
    public static ChatMod INSTANCE;

    public static ChatProcessorPipeline PIPELINE;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {

        // Initialize config and buttons
        new com.prateek.chatmod.config.FakepixelConfig();
        CustomButtonManager.load();

        // Load punishment and violation data
        me.classy.moderation.storage.PunishmentsDataManager.loadData();
        me.classy.moderation.storage.FlaggedPlayersManager.loadData();

        // Register client commands
        ClientCommandHandler.instance.registerCommand(new ChatModMuteCommand());
        ClientCommandHandler.instance.registerCommand(new ChatModBanCommand());
        ClientCommandHandler.instance.registerCommand(new ChatModCopyCommand());
        ClientCommandHandler.instance.registerCommand(new ChatModButtonCommand());
        ClientCommandHandler.instance.registerCommand(new ChatModStatsCommand());
        ClientCommandHandler.instance.registerCommand(new ChatModGoalCommand());
        ClientCommandHandler.instance.registerCommand(new com.prateek.chatmod.command.ChatModTestHudCommand());
        ClientCommandHandler.instance.registerCommand(new com.prateek.chatmod.command.ChatModCommand());
        ClientCommandHandler.instance.registerCommand(new ReplayRecCommand());

        // Initialize chat pipeline
        PIPELINE = new ChatProcessorPipeline();

        // Register chat event handlers
        MinecraftForge.EVENT_BUS.register(new ChatEventHandler());
        MinecraftForge.EVENT_BUS.register(new me.classy.moderation.listeners.ChatListener());
        MinecraftForge.EVENT_BUS.register(new com.prateek.chatmod.util.NotificationRenderHandler());
        MinecraftForge.EVENT_BUS.register(ReplayManager.getInstance());
    }
}