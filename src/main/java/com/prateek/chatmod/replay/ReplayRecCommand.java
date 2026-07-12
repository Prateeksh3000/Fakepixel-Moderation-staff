package com.prateek.chatmod.replay;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;

import java.util.ArrayList;
import java.util.List;

/**
 * Command interface for the MP4 screen recorder.
 * Usage: /replayrec <start|stop|cancel|list|open|fps> ...
 */
public class ReplayRecCommand extends CommandBase {

    @Override
    public String getCommandName() {
        return "replayrec";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/replayrec <start|stop|cancel|list|open <file>|fps [30|60]>";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0) {
            sender.addChatMessage(new ChatComponentText("\u00a7cUsage: " + getCommandUsage(sender)));
            return;
        }

        String action = args[0].toLowerCase();
        ReplayManager manager = ReplayManager.getInstance();

        if (action.equals("start")) {
            manager.startRecording();
        } else if (action.equals("stop")) {
            manager.stopRecording();
        } else if (action.equals("cancel")) {
            manager.cancelRecording();
        } else if (action.equals("fps")) {
            if (manager.isRecording()) {
                sender.addChatMessage(new ChatComponentText("\u00a7cStop recording before changing FPS."));
                return;
            }
            if (args.length >= 2) {
                try {
                    int fps = Integer.parseInt(args[1]);
                    ReplayManager.setRecordFps(fps);
                    sender.addChatMessage(new ChatComponentText(
                            "\u00a7a[Replay] Recording FPS set to \u00a7e" + ReplayManager.getRecordFps()));
                } catch (NumberFormatException e) {
                    sender.addChatMessage(new ChatComponentText("\u00a7cInvalid FPS. Use 30, 60, or another value (15\u2013120)."));
                }
            } else {
                int fps = ReplayManager.toggleRecordFps();
                sender.addChatMessage(new ChatComponentText(
                        "\u00a7a[Replay] Recording FPS toggled to \u00a7e" + fps));
            }
        } else if (action.equals("list")) {
            List<String> files = ReplayManager.listReplays();
            if (files.isEmpty()) {
                sender.addChatMessage(new ChatComponentText("\u00a7eNo saved replays found in config/chatmod_replays/."));
                return;
            }
            sender.addChatMessage(new ChatComponentText("\u00a7b=== Saved Replays (.mp4) ==="));
            for (String file : files) {
                sender.addChatMessage(new ChatComponentText("\u00a7f - " + file));
            }
            sender.addChatMessage(new ChatComponentText("\u00a7b============================"));
        } else if (action.equals("open")) {
            if (args.length < 2) {
                sender.addChatMessage(new ChatComponentText("\u00a7cUsage: /replayrec open <file>"));
                return;
            }
            ReplayManager.openReplay(args[1]);
        } else {
            sender.addChatMessage(new ChatComponentText("\u00a7cUnknown action. Usage: " + getCommandUsage(sender)));
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos) {
        if (args.length == 1) {
            List<String> options = new ArrayList<String>();
            options.add("start");
            options.add("stop");
            options.add("cancel");
            options.add("list");
            options.add("open");
            options.add("fps");
            return getListOfStringsMatchingLastWord(args, options);
        } else if (args.length == 2 && args[0].equalsIgnoreCase("fps")) {
            List<String> fpsOptions = new ArrayList<String>();
            fpsOptions.add("30");
            fpsOptions.add("60");
            return getListOfStringsMatchingLastWord(args, fpsOptions);
        } else if (args.length == 2 && args[0].equalsIgnoreCase("open")) {
            return getListOfStringsMatchingLastWord(args, ReplayManager.listReplays());
        }
        return null;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}
