package com.prateek.chatmod.processor;

import com.prateek.chatmod.pipeline.ChatContext;

public interface IChatProcessor {

    ChatContext process(ChatContext context);

}