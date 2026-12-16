package com.artillexstudios.axtrade.commands.subcommands;

import com.artillexstudios.axtrade.request.Request;
import com.artillexstudios.axtrade.request.Requests;
import com.artillexstudios.axtrade.utils.LangPapiUtils;
import com.artillexstudios.axtrade.utils.SoundUtils;
import org.bukkit.entity.Player;

import java.util.Map;

public enum Deny {
    INSTANCE;

    public void execute(Player sender, Player other) {
        Request request = Requests.getRequest(sender, other);
        if (request == null || request.getSender().equals(sender) || !request.isActive()) {
            LangPapiUtils.sendLang(sender, "request.no-request", sender, other, Map.of("%player%", other.getName()));
            return;
        }

        request.deactivate();
        LangPapiUtils.sendLang(request.getSender(), "request.deny-sender", request.getSender(), request.getReceiver(), Map.of("%player%", request.getReceiver().getName()));
        LangPapiUtils.sendLang(request.getReceiver(), "request.deny-receiver", request.getSender(), request.getReceiver(), Map.of("%player%", request.getSender().getName()));
        SoundUtils.playSound(request.getSender(), "deny");
        SoundUtils.playSound(request.getReceiver(), "deny");
    }
}
