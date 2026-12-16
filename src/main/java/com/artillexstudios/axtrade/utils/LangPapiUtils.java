package com.artillexstudios.axtrade.utils;

import com.artillexstudios.axapi.reflection.ClassUtils;
import com.artillexstudios.axapi.utils.StringUtils;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.artillexstudios.axtrade.AxTrade.CONFIG;
import static com.artillexstudios.axtrade.AxTrade.LANG;

public class LangPapiUtils {
    private static final Pattern PAPI_TOKEN = Pattern.compile("\\{papi:(sender|receiver|viewer):([^{}]+)}", Pattern.CASE_INSENSITIVE);
    private static final boolean HAS_PAPI = ClassUtils.INSTANCE.classExists("me.clip.placeholderapi.PlaceholderAPI");

    public static void sendLang(@NotNull Player recipient, @NotNull String path) {
        sendLang(recipient, path, null, null, Map.of());
    }

    public static void sendLang(@NotNull Player recipient, @NotNull String path, @NotNull Map<String, String> replacements) {
        sendLang(recipient, path, null, null, replacements);
    }

    public static void sendLang(@NotNull Player recipient, @NotNull String path, @Nullable Player sender, @Nullable Player receiver, @NotNull Map<String, String> replacements) {
        String raw = LANG.getString(path);
        if (raw == null) return;

        String prefixed = CONFIG.getString("prefix", "") + raw;
        recipient.sendMessage(formatToString(prefixed, recipient, sender, receiver, replacements));
    }

    public static void sendFormatted(@NotNull Player recipient, @NotNull String raw, @NotNull Map<String, String> replacements) {
        sendFormatted(recipient, raw, null, null, replacements);
    }

    public static void sendFormatted(@NotNull Player recipient, @NotNull String raw, @Nullable Player sender, @Nullable Player receiver, @NotNull Map<String, String> replacements) {
        recipient.sendMessage(formatToString(raw, recipient, sender, receiver, replacements));
    }

    @NotNull
    public static String formatToString(@NotNull String raw, @Nullable Player viewer, @Nullable Player sender, @Nullable Player receiver, @NotNull Map<String, String> replacements) {
        return StringUtils.formatToString(apply(raw, viewer, sender, receiver, replacements));
    }

    @NotNull
    public static Component formatComponent(@NotNull String raw, @Nullable Player viewer, @Nullable Player sender, @Nullable Player receiver, @NotNull Map<String, String> replacements) {
        return StringUtils.format(apply(raw, viewer, sender, receiver, replacements));
    }

    @NotNull
    public static Component getLangComponent(@NotNull String path, boolean includePrefix, @Nullable Player viewer, @Nullable Player sender, @Nullable Player receiver, @NotNull Map<String, String> replacements) {
        String raw = LANG.getString(path, "");
        if (includePrefix) raw = CONFIG.getString("prefix", "") + raw;
        return formatComponent(raw, viewer, sender, receiver, replacements);
    }

    @NotNull
    public static String apply(@NotNull String raw, @Nullable Player viewer, @Nullable Player sender, @Nullable Player receiver, @NotNull Map<String, String> replacements) {
        String result = raw;
        for (Map.Entry<String, String> entry : replacements.entrySet()) {
            result = result.replace(entry.getKey(), entry.getValue());
        }

        if (!HAS_PAPI) return result;

        Matcher matcher = PAPI_TOKEN.matcher(result);
        StringBuffer sb = new StringBuffer();

        while (matcher.find()) {
            Player context = switch (matcher.group(1).toLowerCase()) {
                case "sender" -> sender;
                case "receiver" -> receiver;
                default -> viewer;
            };

            String replacement;
            if (context == null) {
                replacement = "";
            } else {
                replacement = PlaceholderAPI.setPlaceholders(context, "%" + matcher.group(2) + "%");
            }

            matcher.appendReplacement(sb, Matcher.quoteReplacement(replacement));
        }

        matcher.appendTail(sb);
        return sb.toString();
    }
}
