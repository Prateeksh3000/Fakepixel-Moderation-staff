package me.classy.moderation.listeners;

import me.classy.moderation.storage.PunishmentsDataManager;
import me.classy.moderation.utils.Utils;
import me.classy.moderation.utils.Notification;
import me.classy.moderation.NotificationManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.StringUtils;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/**
 * Listener for handling staff actions and general chat monitoring.
 * Consolidation Note: Redundant bad-word and spam detection moved to 
 * the ChatProcessorPipeline for improved efficiency and consistency.
 */
public class ChatListener {

    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public void chat(ClientChatReceivedEvent event) {
        if (event.message == null || event.type == 2) {
            return;
        }

        String rawMessage = event.message.getUnformattedText();
        if (rawMessage == null || rawMessage.isEmpty()) {
            return;
        }

        // --- STAFF ACTION DETECTION ---
        // Supports various separators and rank prefixes
        if (rawMessage.contains("STAFF") || rawMessage.contains("Moderator") || rawMessage.contains("Admin")) {
            detectStaffAction(rawMessage);
        }
    }

    private void detectStaffAction(String rawMessage) {
        String cleanMsg = StringUtils.stripControlCodes(rawMessage);
        String[] words = cleanMsg.split("\\s+");
        String staffName = null;
        String action = null;
        String victim = null;

        for (int i = 0; i < words.length; i++) {
            String word = words[i].toLowerCase();
            if (word.equals("muted") || word.equals("banned") || word.equals("unbanned") || word.equals("unmuted")) {
                action = word;
                staffName = (i > 0) ? words[i-1] : null;
                // Handle prefixes like [MOD]
                if (staffName != null && (staffName.startsWith("[") || staffName.endsWith("]"))) {
                    staffName = (i > 1) ? words[i-2] : staffName;
                }
                
                victim = (i < words.length - 1) ? words[i+1] : null;
                if (victim != null && (victim.startsWith("[") || victim.endsWith("]"))) {
                    victim = (i < words.length - 2) ? words[i+2] : victim;
                }
                break;
            }
        }

        if (staffName != null && action != null && victim != null) {
            staffName = staffName.replaceAll("[^A-Za-z0-9_]", "");
            victim = victim.replaceAll("[^A-Za-z0-9_]", "");
            
            String myName = Minecraft.getMinecraft().thePlayer.getName();
            boolean isMe = staffName.equalsIgnoreCase(myName);
            
            if (isMe) {
                handleMyAction(action, victim, rawMessage);
            }
        }
    }

    private void handleMyAction(String action, String victim, String rawMessage) {
        switch (action) {
            case "unmuted": {
                PunishmentsDataManager.decrementDailyMutes();
                Utils.sendMessageToPlayer("&cUnmute detected! &eNew count: &b" + PunishmentsDataManager.getDailyMutes());
                break;
            }
            case "muted": {
                PunishmentsDataManager.incrementDailyMutes();
                Utils.sendMessageToPlayer("&aMute detected! &eNew count: &b" + PunishmentsDataManager.getDailyMutes());
                PunishmentsDataManager.isGoalReached("daily", "mutes");
                
                logToWebhook(victim, "Mute", rawMessage);
                break;
            }
            case "unbanned": {
                PunishmentsDataManager.decrementDailyBans();
                Utils.sendMessageToPlayer("&cUnban detected! &eNew count: &b" + PunishmentsDataManager.getDailyBans());
                break;
            }
            case "banned": {
                PunishmentsDataManager.incrementDailyBans();
                String type = rawMessage.toLowerCase().contains("duration") ? "Temporary ban" : "Permanent ban";
                Utils.sendMessageToPlayer("&a" + type + " detected! &eNew count: &b" + PunishmentsDataManager.getDailyBans());
                PunishmentsDataManager.isGoalReached("daily", "bans");
                
                logToWebhook(victim, "Ban", rawMessage);
                break;
            }
        }
    }

    private void logToWebhook(String victim, String type, String rawMessage) {
        com.prateek.chatmod.util.PendingPunishmentManager.PendingPunishment pending = 
            com.prateek.chatmod.util.PendingPunishmentManager.getAndRemove(victim);
        
        if (pending != null) {
            com.prateek.chatmod.util.WebhookUtil.sendLog(
                pending.violator, 
                pending.command, 
                pending.screenshot, 
                pending.violationMessage
            );
        }
    }
}
