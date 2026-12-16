package com.artillexstudios.axtrade.trade;

import com.artillexstudios.axtrade.utils.SoundUtils;
import com.artillexstudios.axtrade.utils.LangPapiUtils;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Trades {
    private static final List<Trade> trades = new ArrayList<>();

    public static void addTrade(Player p1, Player p2) {
        Trade trade = new Trade(p1, p2);
        trades.add(trade);
        LangPapiUtils.sendLang(p1, "trade.started", p1, p2, Map.of("%player%", p2.getName()));
        LangPapiUtils.sendLang(p2, "trade.started", p1, p2, Map.of("%player%", p1.getName()));
        SoundUtils.playSound(p1, "started");
        SoundUtils.playSound(p2, "started");
    }

    public static void removeTrade(Trade trade) {
        trades.remove(trade);
    }

    public static List<Trade> getTrades() {
        return trades;
    }

    public static boolean isTrading(Player player) {
        return getTrade(player) != null;
    }

    @Nullable
    public static Trade getTrade(Player player) {
        for (Trade trade : trades) {
            if (trade.player1.getPlayer().equals(player) || trade.player2.getPlayer().equals(player)) {
                return trade;
            }
        }
        return null;
    }
}
