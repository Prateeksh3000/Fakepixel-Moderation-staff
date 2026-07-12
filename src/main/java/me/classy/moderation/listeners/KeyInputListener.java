package me.classy.moderation.listeners;

import me.classy.moderation.FakepixelModeration;
import com.prateek.chatmod.config.FakepixelConfig;
import me.classy.moderation.utils.ScreenshotHelper;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;

public class KeyInputListener {
    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        if (FakepixelModeration.INSTANCE.configGUI().isPressed()) {
            if (Minecraft.getMinecraft().currentScreen != null) {
                Minecraft.getMinecraft().currentScreen = null;
            }
            Minecraft.getMinecraft().addScheduledTask(new Runnable() {
                @Override
                public void run() {
                    if (FakepixelConfig.INSTANCE != null) {
                        FakepixelConfig.INSTANCE.openGui();
                    }
                }
            });
        } else if (FakepixelModeration.INSTANCE.screenshotKey().isPressed()) {
            Minecraft.getMinecraft().addScheduledTask(new Runnable() {
                @Override
                public void run() {
                    ScreenshotHelper.takeScreenshot();
                }
            });
        }
    }
}
