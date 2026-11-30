package com.enderdevelopment.plugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Breeze;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Plugin enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("Plugin disabled");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("breeze")) {
            if (args.length < 3) {
                sender.sendMessage("Usage: /breeze <action> <target> <percentage>");
                return false;
            }

            String action = args[0];
            String target = args[1];
            double percentage;
            try {
                percentage = Double.parseDouble(args[2].replace("%", "")) / 100.0;
            } catch (NumberFormatException e) {
                sender.sendMessage("Invalid percentage format");
                return false;
            }

            if (sender instanceof Player) {
                Player player = (Player) sender;
                if (action.equalsIgnoreCase("drop")) {
                    if (target.equalsIgnoreCase("multiplayer")) {
                        for (LivingEntity entity : player.getWorld().getLivingEntities()) {
                            if (entity.getType() == EntityType.BREEZE) {
                                Breeze breeze = (Breeze) entity;
                                AttributeInstance attribute = breeze.getAttribute(Attribute.ATTACK_DAMAGE);
                                if (attribute != null) {
                                    double baseValue = attribute.getBaseValue();
                                    attribute.setBaseValue(baseValue * percentage);
                                }
                            }
                        }
                        player.sendMessage("Breeze attack damage modified for all mobs");
                    } else {
                        player.sendMessage("Invalid target");
                    }
                } else {
                    player.sendMessage("Invalid action");
                }
            } else {
                sender.sendMessage("This command can only be used by players");
            }
            return true;
        }
        return false;
    }
}