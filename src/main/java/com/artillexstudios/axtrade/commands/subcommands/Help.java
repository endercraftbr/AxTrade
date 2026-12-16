package com.artillexstudios.axtrade.commands.subcommands;

import com.artillexstudios.axapi.utils.StringUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.artillexstudios.axtrade.utils.LangPapiUtils;

import static com.artillexstudios.axtrade.AxTrade.LANG;

public enum Help {
    INSTANCE;

    public void execute(CommandSender sender) {
        if (sender.hasPermission("axtrade.admin")) {
            for (String m : LANG.getStringList("admin-help")) {
                if (sender instanceof Player player) {
                    sender.sendMessage(LangPapiUtils.formatToString(m, player, null, null, java.util.Map.of()));
                } else {
                    sender.sendMessage(StringUtils.formatToString(m));
                }
            }
        } else {
            for (String m : LANG.getStringList("player-help")) {
                if (sender instanceof Player player) {
                    sender.sendMessage(LangPapiUtils.formatToString(m, player, null, null, java.util.Map.of()));
                } else {
                    sender.sendMessage(StringUtils.formatToString(m));
                }
            }
        }
    }
}
