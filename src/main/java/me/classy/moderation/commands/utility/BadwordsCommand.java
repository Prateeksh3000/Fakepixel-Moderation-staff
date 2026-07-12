package me.classy.moderation.commands.utility;

import java.util.Arrays;
import me.classy.moderation.NotificationManager;
import com.prateek.chatmod.config.FakepixelConfig;
import me.classy.moderation.utils.Notification;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;

public class BadwordsCommand extends CommandBase {
    private static final String COMMAND_NAME = "badwords";
    private static final String USAGE_MESSAGE = "\u00a7c/badwords <add|remove> <word> <duration> <reason>";
    private static final String ERROR_INVALID_ACTION = "\u00a7cInvalid action! Use \u00a7e'add' \u00a7cor \u00a7e'remove'.";
    private static final String ERROR_INVALID_WORD = "\u00a7cInvalid word! \u00a7eWord cannot be empty.";
    private static final String ERROR_INVALID_DURATION = "\u00a7cInvalid duration! \u00a7eDuration cannot be empty.";
    private static final String SUCCESS_ADD_MESSAGE = "\u00a7aSuccessfully added \u00a77\u2018\u00a7b%s\u00a77\u2019 \u00a7ato the bad words list!";
    private static final String SUCCESS_REMOVE_MESSAGE = "\u00a7aSuccessfully removed \u00a77\u2018\u00a7b%s\u00a77\u2019 \u00a7afrom the bad words list!";
    private static final String ERROR_WORD_NOT_FOUND = "\u00a7cWord not found in the bad words list.";
    private static final String NOTIFICATION_TITLE = "\u00a7eFakepixel Moderation";

    public String getCommandName() {
        return COMMAND_NAME;
    }

    public String getCommandUsage(ICommandSender sender) {
        return USAGE_MESSAGE;
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length < 2) {
            this.sendNotification(ERROR_INVALID_ACTION);
            return;
        }
        String action = args[0].toLowerCase();
        String word = args[1].trim();
        if (word.isEmpty()) {
            this.sendNotification(ERROR_INVALID_WORD);
            return;
        }
        
        String duration = "";
        if (args.length > 2) {
            duration = String.join(" ", Arrays.copyOfRange(args, 2, args.length)).trim();
        }

        if (action.equals("add") && duration.isEmpty()) {
            this.sendNotification(ERROR_INVALID_DURATION);
            return;
        }
        
        switch (action) {
            case "add": {
                this.handleAddAction(word, duration);
                break;
            }
            case "remove": {
                this.handleRemoveAction(word);
                break;
            }
            default: {
                this.sendNotification(ERROR_INVALID_ACTION);
            }
        }
    }

    private void handleAddAction(String word, String duration) {
        FakepixelConfig.badWords.put(word, com.prateek.chatmod.util.BadWordPunishment.normalizeSpec(duration));
        FakepixelConfig.saveBadWords();
        FakepixelConfig.notifyListeners();
        this.sendNotification(String.format(SUCCESS_ADD_MESSAGE, word));
    }

    private void handleRemoveAction(String word) {
        if (FakepixelConfig.badWords.remove(word) != null) {
            FakepixelConfig.saveBadWords();
            FakepixelConfig.notifyListeners();
            this.sendNotification(String.format(SUCCESS_REMOVE_MESSAGE, word));
        } else {
            this.sendNotification(ERROR_WORD_NOT_FOUND);
        }
    }

    private void sendNotification(String message) {
        Notification notification = new Notification(NOTIFICATION_TITLE, message, 200, 5000L, Notification.Position.BOTTOM_RIGHT);
        NotificationManager.addNotification(notification);
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}
