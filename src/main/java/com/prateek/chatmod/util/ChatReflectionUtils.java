package com.prateek.chatmod.util;

import java.lang.reflect.Field;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.IChatComponent;

public class ChatReflectionUtils {

    @SuppressWarnings("unchecked")
    public static void replaceLastMessage(String player, IChatComponent newComponent) {

        try {

            GuiNewChat chat = Minecraft.getMinecraft().ingameGUI.getChatGUI();

            Field field = chat.getClass().getDeclaredField("field_146253_i");
            field.setAccessible(true);

            List<ChatLine> list = (List<ChatLine>) field.get(chat);

            for (int i = list.size() - 1; i >= 0; i--) {

                ChatLine line = list.get(i);
                String text = line.getChatComponent().getUnformattedText();

                if (text.contains(player + ":")) {

                    ChatLine newLine = new ChatLine(
                            line.getUpdatedCounter(),
                            newComponent,
                            line.getChatLineID()
                    );

                    list.set(i, newLine);
                    return;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}