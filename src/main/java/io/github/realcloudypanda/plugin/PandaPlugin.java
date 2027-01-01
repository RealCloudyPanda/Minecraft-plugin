package io.github.realcloudypanda.plugin;

import org.bukkit.Statistic;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class PandaPlugin extends JavaPlugin {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players have a playtime.");
            return true;
        }
        // Despite its name, PLAY_ONE_MINUTE counts ticks.
        player.sendMessage("You have played for " + Playtime.format(player.getStatistic(Statistic.PLAY_ONE_MINUTE)) + ".");
        return true;
    }
}
