package io.github.derthworks.citizensscale;

import java.util.ArrayList;
import java.util.List;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;

final class ScaleCommand implements TabExecutor {
    private static final List<String> FIRST = List.of("0.5", "1", "1.5", "2", "3", "5", "reset", "info", "reload");
    private final CitizensScale plugin;

    ScaleCommand(CitizensScale plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        Messages text = plugin.messages();
        if (args.length == 0) {
            text.send(sender, "usage");
            text.send(sender, "example");
            return true;
        }
        String action = args[0].toLowerCase(java.util.Locale.ROOT);
        if (action.equals("reload")) {
            if (!sender.hasPermission("citizensscale.reload")) {
                text.send(sender, "no-permission");
                return true;
            }
            plugin.reload();
            text.send(sender, "reloaded");
            return true;
        }
        Double size = null;
        if (!action.equals("reset") && !action.equals("info")) {
            size = Size.parse(action);
            if (size == null) {
                text.send(sender, "not-a-number", args[0]);
                return true;
            }
            if (!Size.allowed(size)) {
                text.send(sender, "out-of-range", Size.format(Size.MIN), Size.format(Size.MAX));
                return true;
            }
        }
        NPC npc = target(sender, args);
        if (npc == null) return true;
        Scales scales = plugin.scales();
        String name = npc.getName();
        switch (action) {
            case "reset" -> {
                scales.reset(npc);
                text.send(sender, "reset", name, npc.getId());
            }
            case "info" -> {
                Double saved = scales.get(npc.getId());
                if (saved == null) text.send(sender, "info-default", name, npc.getId());
                else text.send(sender, "info", name, npc.getId(), Size.format(saved));
            }
            default -> {
                scales.set(npc, size);
                text.send(sender, scales.living(npc) ? "set" : "not-living", name, npc.getId(), Size.format(size));
            }
        }
        return true;
    }

    private NPC target(CommandSender sender, String[] args) {
        if (args.length > 1) {
            try {
                NPC npc = CitizensAPI.getNPCRegistry().getById(Integer.parseInt(args[1]));
                if (npc != null) return npc;
            } catch (NumberFormatException ignored) {
            }
            plugin.messages().send(sender, "unknown-npc", args[1]);
            return null;
        }
        NPC selected = CitizensAPI.getDefaultNPCSelector().getSelected(sender);
        if (selected == null) plugin.messages().send(sender, "no-npc");
        return selected;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> out = new ArrayList<>();
        if (args.length == 1) {
            for (String option : FIRST) {
                if (option.equals("reload") && !sender.hasPermission("citizensscale.reload")) continue;
                if (option.startsWith(args[0].toLowerCase(java.util.Locale.ROOT))) out.add(option);
            }
        } else if (args.length == 2 && !args[0].equalsIgnoreCase("reload")) {
            NPC selected = CitizensAPI.getDefaultNPCSelector().getSelected(sender);
            if (selected != null) out.add(String.valueOf(selected.getId()));
        }
        return out;
    }
}
