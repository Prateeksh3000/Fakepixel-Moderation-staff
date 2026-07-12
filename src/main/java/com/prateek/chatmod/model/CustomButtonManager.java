package com.prateek.chatmod.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.minecraft.client.Minecraft;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CustomButtonManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File FILE = new File(new File(Minecraft.getMinecraft().mcDataDir, "config"), "chatmod_buttons.json");
    private static List<CustomButton> buttons = new ArrayList<CustomButton>();
    private static final ExecutorService SAVE_EXECUTOR = Executors.newSingleThreadExecutor();

    public static void load() {
        if (!FILE.exists()) {
            // Default buttons to start with
            buttons.add(new CustomButton("Mute", "c", "/chatmodmute {player} 1h", true));
            buttons.add(new CustomButton("Ban", "4", "/chatmodban {player} 30d", true));
            buttons.add(new CustomButton("Copy", "e", "/chatmodcopy {message}", false));
            save();
            return;
        }
        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE));
            java.lang.reflect.Type listType = new TypeToken<ArrayList<CustomButton>>(){}.getType();
            List<CustomButton> loaded = GSON.fromJson(reader, listType);
            if (loaded != null) {
                buttons = loaded;
            }
            reader.close();
        } catch (Exception e) {
            System.err.println("[ChatMod] Failed to load custom buttons data. Using defaults.");
            e.printStackTrace();
            restoreDefaults();
        }
    }

    public static void save() {
        SAVE_EXECUTOR.submit(new Runnable() {
            @Override
            public void run() {
                try {
                    if (!FILE.getParentFile().exists()) {
                        FILE.getParentFile().mkdirs();
                    }
                    Writer writer = new FileWriter(FILE);
                    GSON.toJson(buttons, writer);
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public static List<CustomButton> getButtons() {
        return buttons;
    }

    public static void addButton(CustomButton b) {
        buttons.add(b);
        save();
    }

    public static void removeButton(String id) {
        for (int i = 0; i < buttons.size(); i++) {
            if (buttons.get(i).id.equals(id)) {
                buttons.remove(i);
                break;
            }
        }
        save();
    }

    public static void restoreDefaults() {
        buttons.clear();
        buttons.add(new CustomButton("Mute", "c", "/chatmodmute {player} 1h", true));
        buttons.add(new CustomButton("Ban", "4", "/chatmodban {player} 30d", true));
        buttons.add(new CustomButton("Copy", "e", "/chatmodcopy {message}", false));
        save();
    }
}
