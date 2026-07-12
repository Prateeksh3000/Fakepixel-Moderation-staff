package com.prateek.chatmod.pipeline;

import java.util.ArrayList;
import java.util.List;

import com.prateek.chatmod.processor.*;

public class ChatProcessorPipeline {

    private final List<IChatProcessor> processors = new ArrayList<IChatProcessor>();

    public ChatProcessorPipeline() {
        processors.add(new PunishmentProcessor());
        processors.add(new AbuseDetectionProcessor());
        processors.add(new FloodProcessor());
        processors.add(new TimestampProcessor());
        processors.add(new CompactProcessor());
    }

    private final CustomButtonProcessor buttonProcessor = new CustomButtonProcessor();

    public ChatContext process(ChatContext context) {
        for (IChatProcessor processor : processors) {

            if (context == null)
                return null;

            if (context.isCancelled())
                break;

            context = processor.process(context);
        }

        // Compact chat prints directly and cancels; it decorates lines itself.
        if (context != null && !context.isCancelled()) {
            context = buttonProcessor.process(context);
        }
        return context;
    }
}