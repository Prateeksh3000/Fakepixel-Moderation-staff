package com.prateek.chatmod.processor;

import com.prateek.chatmod.config.FakepixelConfig;
import com.prateek.chatmod.pipeline.ChatContext;

import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TimestampProcessor implements IChatProcessor {

    private final SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");

    @Override
    public ChatContext process(ChatContext context) {

        if (!FakepixelConfig.timestampEnabled)
            return context;

        if (context.isCancelled())
            return context;

        String time = format.format(new Date());
        IChatComponent original = context.getComponent();
        ChatComponentText timestamp = new ChatComponentText("[" + time + "] ");
        timestamp.appendSibling(original);
        context.setComponent(timestamp);
        return context;
    }
}