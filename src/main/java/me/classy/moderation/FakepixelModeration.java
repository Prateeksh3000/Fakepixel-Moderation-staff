/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.command.ICommand
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraftforge.client.ClientCommandHandler
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.client.registry.ClientRegistry
 *  net.minecraftforge.fml.common.Mod
 *  net.minecraftforge.fml.common.Mod$EventHandler
 *  net.minecraftforge.fml.common.Mod$Instance
 *  net.minecraftforge.fml.common.event.FMLInitializationEvent
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 */
package me.classy.moderation;

import me.classy.moderation.FMLogger;
import me.classy.moderation.commands.goals.GoalCommand;
import me.classy.moderation.commands.information.BHCommand;
import me.classy.moderation.commands.information.BICommand;
import me.classy.moderation.commands.information.BIICommand;
import me.classy.moderation.commands.information.BLCommand;
import me.classy.moderation.commands.information.DocsCommand;
import me.classy.moderation.commands.information.MHCommand;
import me.classy.moderation.commands.information.MICommand;
import me.classy.moderation.commands.information.MIICommand;
import me.classy.moderation.commands.information.MLCommand;
import me.classy.moderation.commands.punishment.DecrementCommand;
import me.classy.moderation.commands.punishment.IncrementCommand;
import me.classy.moderation.commands.punishment.PunishmentsCommand;
import me.classy.moderation.commands.punishment.ViewStatsCommand;
import me.classy.moderation.commands.staff.IgnoreCommand;
import me.classy.moderation.commands.staff.MsgCommand;
import me.classy.moderation.commands.staff.ReportCommand;
import me.classy.moderation.commands.staff.SendTextCommand;
import me.classy.moderation.commands.staff.StaffListCommand;
import me.classy.moderation.commands.staff.TpaCommand;
import me.classy.moderation.commands.utility.BadwordsCommand;
import me.classy.moderation.commands.utility.BrbCommand;
import me.classy.moderation.commands.utility.CopyCommand;
import me.classy.moderation.commands.utility.FMCommand;
import me.classy.moderation.commands.utility.RfcCommand;
import me.classy.moderation.commands.utility.SctCommand;
import me.classy.moderation.commands.utility.SendQueryCommand;
import me.classy.moderation.commands.utility.TestCommand;

import me.classy.moderation.hud.HudRenderer;
import me.classy.moderation.listeners.ChatListener;
import me.classy.moderation.listeners.KeyInputListener;
import me.classy.moderation.listeners.NotificationRenderHandler;
import me.classy.moderation.storage.FlaggedPlayersManager;
import me.classy.moderation.storage.PunishmentsDataManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.command.ICommand;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod(modid = "fakepixelmoderation", name = "Fakepixel-Moderation", version = "8.1", acceptedMinecraftVersions = "1.8.9", clientSideOnly = true, serverSideOnly = false)
public class FakepixelModeration {
    @Mod.Instance("fakepixelmoderation")
    public static FakepixelModeration INSTANCE;
    private final Minecraft MC = Minecraft.getMinecraft();
    private final KeyBinding configGUI = new KeyBinding("Open Config GUI", 36, "Fakepixel Moderation");
    private final KeyBinding screenshotKey = new KeyBinding("Screenshot Key", 37, "Fakepixel Moderation");
    public GuiScreen openGui = null;
    public long lastOpenedGui;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        FMLogger.logInfo("Registering events...", new Object[0]);
        this.registerEvents(this, new HudRenderer(), new KeyInputListener(),
                new NotificationRenderHandler());
        FMLogger.logInfo("Registered events successfully!", new Object[0]);
        FMLogger.logInfo("Registering keybinds...", new Object[0]);
        this.registerKeybinds(this.configGUI, this.screenshotKey);
        FMLogger.logInfo("Registered keybinds successfully!", new Object[0]);
        FMLogger.logInfo("Registering commands...", new Object[0]);
        this.registerCommands(new ICommand[] { new SendQueryCommand(), new DocsCommand(), new SendTextCommand(),
                new BrbCommand(), new IgnoreCommand(), new MsgCommand(), new TpaCommand(), new ReportCommand(),
                new StaffListCommand(), new MLCommand(), new BLCommand(), new SctCommand(), new MICommand(),
                new BICommand(), new MHCommand(), new MIICommand(), new BHCommand(), new BIICommand(),
                new IncrementCommand(), new DecrementCommand(), new PunishmentsCommand(), new FMCommand(),
                new CopyCommand(), new ViewStatsCommand(), new TestCommand(), new RfcCommand(), new GoalCommand(),
                new BadwordsCommand() });
        FMLogger.logInfo("Registered commands successfully!", new Object[0]);
        FMLogger.logInfo("Loading punishments data...", new Object[0]);
        this.loadPunishmentsData();
        FMLogger.logInfo("Loaded punishments data successfully!", new Object[0]);
        FMLogger.logInfo("Loading flagged players data...", new Object[0]);
        this.loadFlaggedPlayersData();
        FMLogger.logInfo("Loaded flagged players data successfully!", new Object[0]);
        FMLogger.logInfo("Loaded mod's configuration file successfully!", new Object[0]);
    }

    public void registerEvents(Object... eventHandlers) {
        for (Object eventHandler : eventHandlers) {
            MinecraftForge.EVENT_BUS.register(eventHandler);
        }
    }

    public void registerKeybinds(KeyBinding... keybinds) {
        for (KeyBinding key : keybinds) {
            ClientRegistry.registerKeyBinding((KeyBinding) key);
        }
    }

    public void registerCommands(ICommand... commands) {
        for (ICommand command : commands) {
            ClientCommandHandler.instance.registerCommand(command);
        }
    }

    public void loadPunishmentsData() {
        PunishmentsDataManager.loadData();
    }

    public void loadFlaggedPlayersData() {
        FlaggedPlayersManager.loadData();
    }

    // config loaded via OneConfig in ChatMod.java

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }
        if (Minecraft.getMinecraft().thePlayer == null) {
            this.openGui = null;
            return;
        }
        long currentTime = System.currentTimeMillis();
        if (this.openGui != null) {
            if (Minecraft.getMinecraft().thePlayer.openContainer != null) {
                Minecraft.getMinecraft().thePlayer.closeScreen();
            }
            Minecraft.getMinecraft().displayGuiScreen(this.openGui);
            this.openGui = null;
            this.lastOpenedGui = currentTime;
        }
    }

    public void sendClientMessage(String message) {
        if (this.MC != null && this.MC.thePlayer != null) {
            this.MC.thePlayer.addChatMessage(
                    (IChatComponent) new ChatComponentText("\u00a7b[FM] " + message.replace("&", "\u00a7")));
        }
    }

    public KeyBinding screenshotKey() {
        return this.screenshotKey;
    }

    public KeyBinding configGUI() {
        return this.configGUI;
    }
}
