package com.prateek.chatmod.processor;

import com.prateek.chatmod.pipeline.ChatContext;
import net.minecraft.client.Minecraft;
import net.minecraft.util.IChatComponent;

public class PunishmentProcessor implements IChatProcessor {

    @Override
    public ChatContext process(ChatContext context) {
        IChatComponent component = context.getComponent();
        String raw = component.getUnformattedText();
        
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) return context;
        
        String myName = mc.thePlayer.getName().toLowerCase();
        String lowerRaw = raw.toLowerCase();
        
        /*
        boolean isStaffLog = lowerRaw.startsWith("staff") || lowerRaw.startsWith("[staff]") || raw.contains("\u25b6") || raw.contains("\u27a4");
        
        if (isStaffLog && lowerRaw.contains(myName)) {
            if (lowerRaw.contains("unmuted")) {
                me.classy.moderation.storage.PunishmentsDataManager.decrementDailyMutes();
                com.prateek.chatmod.util.ModUtils.sendMessageToPlayer("\u00a7cUnmute detected! \u00a7eNew count: \u00a7b" + me.classy.moderation.storage.PunishmentsDataManager.getDailyMutes());
            } else if (lowerRaw.contains("muted")) {
                me.classy.moderation.storage.PunishmentsDataManager.incrementDailyMutes();
                com.prateek.chatmod.util.ModUtils.sendMessageToPlayer("\u00a7aMute detected! \u00a7eNew count: \u00a7b" + me.classy.moderation.storage.PunishmentsDataManager.getDailyMutes());
                me.classy.moderation.storage.PunishmentsDataManager.isGoalReached("daily", "mutes");
            } else if (lowerRaw.contains("unbanned")) {
                me.classy.moderation.storage.PunishmentsDataManager.decrementDailyBans();
                com.prateek.chatmod.util.ModUtils.sendMessageToPlayer("\u00a7cUnban detected! \u00a7eNew count: \u00a7b" + me.classy.moderation.storage.PunishmentsDataManager.getDailyBans());
            } else if (lowerRaw.contains("banned")) {
                me.classy.moderation.storage.PunishmentsDataManager.incrementDailyBans();
                String type = lowerRaw.contains("duration") ? "Temporary ban" : "Permanent ban";
                com.prateek.chatmod.util.ModUtils.sendMessageToPlayer("\u00a7a" + type + " detected! \u00a7eNew count: \u00a7b" + me.classy.moderation.storage.PunishmentsDataManager.getDailyBans());
                me.classy.moderation.storage.PunishmentsDataManager.isGoalReached("daily", "bans");
            }
        }
        */

        return context;
    }
}
