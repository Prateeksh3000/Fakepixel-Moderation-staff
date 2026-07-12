/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.event.ClickEvent
 *  net.minecraft.event.ClickEvent$Action
 *  net.minecraft.event.HoverEvent
 *  net.minecraft.event.HoverEvent$Action
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.ChatStyle
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 */
package me.classy.moderation.commands.information;

import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class DocsCommand
extends CommandBase {
    private static final List<String> ALLOWED_RANKS = Arrays.asList("[JR HELPER]", "[HELPER]", "[MOD]", "[GM]", "[ADMIN]", "[MAIN ADMIN]", "[OWNER]");

    public String getCommandName() {
        return "docs";
    }

    public String getCommandUsage(ICommandSender sender) {
        return "/docs";
    }

    public void processCommand(ICommandSender sender, String[] args) {
        String formattedName = Minecraft.getMinecraft().thePlayer.getDisplayName().getFormattedText();
        boolean hasPermission = false;
        for (String rank : ALLOWED_RANKS) {
            if (!formattedName.contains(rank)) continue;
            hasPermission = true;
            break;
        }
        if (!hasPermission) {
            sender.addChatMessage((IChatComponent)new ChatComponentText(EnumChatFormatting.RED + "You don't have permission to use this command!"));
            return;
        }
        IChatComponent[] clickableMessages = new IChatComponent[]{this.createClickableMessage("\u00a7eBeginner Guide", "\u00a7d\u00a7lFakepixel Staff Beginner Guide \u00a7r(OUTDATED)", "\u00a7bClick to open Beginner Guide.", "https://docs.google.com/document/d/1WpEXzr8BxkrabyAnTZAACerR4BnaivV2npiaLXD_X48/edit"), this.createClickableMessage("\u00a7eModerator Punishment Guidelines", "\u00a7d\u00a7lFakepixel Moderator Punishment Guidelines \u00a7e(NEW)", "\u00a7bClick to open Moderation and Punishment Guidelines.", "https://docs.google.com/document/d/1qsLUi7ouOjVvDqKMgqpn3zFQRdT-p62atx2j5iWsoeU/edit?usp=drivesdk"), this.createClickableMessage("\u00a7eActivity Spreadsheet", "\u00a7d\u00a7lFakepixel Staff Activity Spreadsheet", "\u00a7bClick to open Activity Spreadsheet.", "https://docs.google.com/spreadsheets/d/12UpWyEHn2UaIrPEP8ZUmrB3nDapTrNc-cO4Ivc55J1k/edit"), this.createClickableMessage("\u00a7eFiltered Words Listings", "\u00a7d\u00a7lFakepixel Filtered Words Listing", "\u00a7bClick to open Filtered Words Listing.", "https://docs.google.com/document/d/1Ix1WCZmF6agqxal089RKBSD_czgqozrSRygdPSPpk-c/edit?usp=sharing"), this.createClickableMessage("\u00a7eSupport Server", "\u00a7d\u00a7lFakepixel Support Server", "\u00a7bClick to join Support Server.", "https://discord.gg/cZFYhmrsCv")};
        ChatComponentText baseMessage = new ChatComponentText("\u00a7b\u00a7lFakepixel Staff Documents\n");
        for (IChatComponent component : clickableMessages) {
            baseMessage.appendSibling(component).appendSibling((IChatComponent)new ChatComponentText("\n"));
        }
        sender.addChatMessage((IChatComponent)baseMessage);
    }

    private IChatComponent createClickableMessage(String docName, String clickableText, String hoverText, String url) {
        ChatComponentText message = new ChatComponentText(docName + " \u00a77\u2014 ");
        ChatComponentText clickable = new ChatComponentText(clickableText);
        clickable.setChatStyle(new ChatStyle().setColor(EnumChatFormatting.AQUA).setChatClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, url)).setChatHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (IChatComponent)new ChatComponentText(hoverText))));
        message.appendSibling((IChatComponent)clickable);
        return message;
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }
}















