/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiTextField
 */
package me.classy.moderation.mixins;

import net.minecraft.client.gui.GuiTextField;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = { GuiTextField.class })
public class GuiTextFieldMixins {
    @Shadow
    private int maxStringLength;
    private static final int CUSTOM_CHAT_LIMIT = 1000;

    @Inject(method = { "<init>" }, at = { @At(value = "RETURN") })
    private void initCustomChatField(CallbackInfo ci) {
        if (net.minecraft.client.Minecraft.getMinecraft().currentScreen instanceof net.minecraft.client.gui.GuiChat) {
            this.maxStringLength = 1000;
        }
    }

    @Inject(method = { "setMaxStringLength" }, at = { @At(value = "HEAD") }, cancellable = true)
    private void overrideCharLimit(int length, CallbackInfo ci) {
        if (net.minecraft.client.Minecraft.getMinecraft().currentScreen instanceof net.minecraft.client.gui.GuiChat) {
            this.maxStringLength = 1000;
            ci.cancel();
        }
    }
}
