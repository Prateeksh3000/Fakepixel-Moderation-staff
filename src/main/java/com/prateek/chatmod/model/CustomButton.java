package com.prateek.chatmod.model;

import java.util.UUID;

public class CustomButton {
    public String id;
    public String label;
    public String colorCode; // e.g. "c" for Red
    public String commandTemplate;
    public boolean suggestCommand;

    public CustomButton(String label, String colorCode, String commandTemplate, boolean suggestCommand) {
        this.id = UUID.randomUUID().toString();
        this.label = label;
        this.colorCode = colorCode;
        this.commandTemplate = commandTemplate;
        this.suggestCommand = suggestCommand;
    }
}
