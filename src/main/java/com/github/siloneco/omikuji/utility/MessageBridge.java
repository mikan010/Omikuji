package com.github.siloneco.omikuji.utility;

import com.google.common.base.Strings;
import java.util.LinkedList;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class MessageBridge {

  private final LinkedList<TextComponent> textComponents = new LinkedList<>();

  public static MessageBridge create() {
    return new MessageBridge();
  }

  public MessageBridge then(String text) {
    textComponents.add(new TextComponent(text));
    return this;
  }

  public MessageBridge newline() {
    return then("\n");
  }

  public MessageBridge bar() {
    return then(Strings.repeat("-", 53)).color(ChatColor.DARK_GRAY).strikeThought();
  }

  public MessageBridge color(ChatColor color) {
    try {
      textComponents.getLast().setColor(net.md_5.bungee.api.ChatColor.valueOf(color.name()));
    } catch (IllegalArgumentException e) {
      textComponents.getLast().setColor(net.md_5.bungee.api.ChatColor.WHITE);
    }
    return this;
  }

  public MessageBridge strikeThought() {
    textComponents.getLast().setStrikethrough(true);
    return this;
  }

  public MessageBridge runCommand(String command) {
    textComponents.getLast().setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command));
    return this;
  }

  public MessageBridge suggestCommand(String command) {
    textComponents.getLast().setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, command));
    return this;
  }

  public void send(Player... players) {
    TextComponent[] array = textComponents.toArray(new TextComponent[textComponents.size()]);
    for (Player p : players) {
      p.spigot().sendMessage(array);
    }
  }
}
