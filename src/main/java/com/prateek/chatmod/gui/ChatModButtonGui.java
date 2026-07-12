package com.prateek.chatmod.gui;
 
import com.prateek.chatmod.model.CustomButton;
import com.prateek.chatmod.model.CustomButtonManager;
import com.prateek.chatmod.util.ChatUtils;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import java.io.IOException;
 
public class ChatModButtonGui extends GuiScreen {
 
    private final GuiScreen parent;
    private GuiTextField labelField;
    private GuiTextField commandField;
    private GuiTextField colorField;
    private boolean suggestMode = true;
 
    public ChatModButtonGui(GuiScreen parent) {
        this.parent = parent;
    }
 
    @Override
    public void initGui() {
        this.buttonList.clear();
 
        // New Button Section
        int x = this.width / 2 - 180; // Shifted left to allow more space
        int y = 50;
 
        this.labelField = new GuiTextField(0, this.fontRendererObj, x, y, 150, 20);
        this.labelField.setMaxStringLength(32);
        this.labelField.setText("Label");
        
        y += 40;
        this.colorField = new GuiTextField(1, this.fontRendererObj, x, y, 50, 20);
        this.colorField.setMaxStringLength(1);
        this.colorField.setText("c"); // Default Red
        
        y += 40;
        this.commandField = new GuiTextField(2, this.fontRendererObj, x, y, 320, 20);
        this.commandField.setMaxStringLength(256); // Allow long commands
        this.commandField.setText("/command {player}");
 
        y += 25; // Mode button position
        this.buttonList.add(new GuiButton(10, x, y, 150, 20, getModeText()));
        
        y += 30; // Add and Restore buttons position
        this.buttonList.add(new GuiButton(11, x, y, 70, 20, "\u00a7aAdd"));
        this.buttonList.add(new GuiButton(12, x + 80, y, 100, 20, "\u00a7eRestore"));
 
        // Navigation
        this.buttonList.add(new GuiButton(0, this.width / 2 - 180, this.height - 30, 150, 20, "Done"));
        
        // List existing buttons on the right side if space permits
        int listX = this.width / 2 + 100;
        int listY = 50;
        int id = 100;
        for (CustomButton btn : CustomButtonManager.getButtons()) {
            if (listY > this.height - 60) break;
            this.buttonList.add(new GuiButton(id++, listX, listY, 150, 20, "\u00a74Remove: \u00a7r" + btn.label));
            listY += 25;
        }
    }
 
    private String getModeText() {
        String modeName = suggestMode ? "Suggest" : "Run";
        return "Mode: " + modeName;
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 0) {
            this.mc.displayGuiScreen(parent);
        } else if (button.id == 10) {
            suggestMode = !suggestMode;
            button.displayString = getModeText();
        } else if (button.id == 11) {
            String label = labelField.getText().trim();
            String color = colorField.getText().trim();
            String cmd = commandField.getText().trim();
            if (!label.isEmpty() && !cmd.isEmpty()) {
                CustomButtonManager.addButton(new CustomButton(label, color, cmd, suggestMode));
                this.initGui();
            }
        } else if (button.id == 12) {
            CustomButtonManager.restoreDefaults();
            this.initGui();
        } else if (button.id >= 100) {
            int index = button.id - 100;
            if (index < CustomButtonManager.getButtons().size()) {
                CustomButton btn = CustomButtonManager.getButtons().get(index);
                CustomButtonManager.removeButton(btn.id);
                this.initGui();
            }
        }
    }
 
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, "Chat Button Manager", this.width / 2, 20, 16777215);
        
        this.drawString(this.fontRendererObj, "Label (e.g. Mute)", this.width / 2 - 180, 38, 10526880);
        this.drawString(this.fontRendererObj, "Color Code (0-f)", this.width / 2 - 180, 78, 10526880);
        this.drawString(this.fontRendererObj, "Command ({player}, {message})", this.width / 2 - 180, 118, 10526880);
        this.drawString(this.fontRendererObj, "\u00a77Current Buttons:", this.width / 2 + 100, 38, 10526880);
 
        this.labelField.drawTextBox();
        this.colorField.drawTextBox();
        this.commandField.drawTextBox();
        
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
 
    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        super.keyTyped(typedChar, keyCode);
        this.labelField.textboxKeyTyped(typedChar, keyCode);
        this.colorField.textboxKeyTyped(typedChar, keyCode);
        this.commandField.textboxKeyTyped(typedChar, keyCode);
    }
 
    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        this.labelField.mouseClicked(mouseX, mouseY, mouseButton);
        this.colorField.mouseClicked(mouseX, mouseY, mouseButton);
        this.commandField.mouseClicked(mouseX, mouseY, mouseButton);
    }
}
