package io.github.derthworks.citizensscale;

import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.event.NPCRemoveEvent;
import net.citizensnpcs.api.event.NPCSpawnEvent;
import net.citizensnpcs.api.npc.NPC;
import org.bstats.bukkit.Metrics;
import org.bstats.charts.SimplePie;
import org.bukkit.attribute.Attribute;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class CitizensScale extends JavaPlugin implements Listener {
    // bstats.org plugin id. 0 keeps metrics off until the plugin is registered there.
    private static final int BSTATS_ID = 0;

    private Tasks tasks;
    private Messages messages;
    private Scales scales;
    private UpdateChecker updates;

    @Override
    public void onEnable() {
        if (!getServer().getPluginManager().isPluginEnabled("Citizens")) {
            getLogger().severe("Citizens is not running, so CitizensScale turns itself off. Check the console above: your Citizens build may not support this Minecraft version.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        Attribute attribute = Scales.findAttribute();
        if (attribute == null) {
            getLogger().severe("This server has no scale attribute. CitizensScale needs Minecraft 1.20.5 or newer.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        saveDefaultConfig();
        getConfig().options().copyDefaults(true);
        saveConfig();
        tasks = Tasks.create(this);
        messages = new Messages(this);
        messages.load(getConfig().getString("language", "en"));
        scales = new Scales(this, tasks, attribute);
        scales.load();

        ScaleCommand command = new ScaleCommand(this);
        getCommand("npcscale").setExecutor(command);
        getCommand("npcscale").setTabCompleter(command);
        getServer().getPluginManager().registerEvents(this, this);

        tasks.global(this::applyAll, 20);
        if (getConfig().getBoolean("update-checker", true)) {
            updates = new UpdateChecker(this);
            updates.start();
        }
        if (getConfig().getBoolean("metrics", true) && BSTATS_ID > 0) {
            Metrics metrics = new Metrics(this, BSTATS_ID);
            metrics.addCustomChart(new SimplePie("scaled_npcs", () -> bucket(scales.count())));
            metrics.addCustomChart(new SimplePie("language", () -> getConfig().getString("language", "en")));
        }
        getLogger().info("Ready on " + (Tasks.folia() ? "Folia" : getServer().getName()) + " " + Versions.game(getServer().getBukkitVersion()) + ", " + scales.count() + " saved sizes.");
    }

    @Override
    public void onDisable() {
        if (tasks != null) tasks.cancelAll();
    }

    void reload() {
        reloadConfig();
        messages.load(getConfig().getString("language", "en"));
        scales.load();
        applyAll();
    }

    // isSpawned() reads the entity, which Folia only allows on the entity's own region, so the check happens inside apply().
    private void applyAll() {
        for (NPC npc : CitizensAPI.getNPCRegistry()) scales.apply(npc, 1);
    }

    private static String bucket(int count) {
        if (count == 0) return "0";
        if (count <= 5) return "1-5";
        if (count <= 20) return "6-20";
        return "21+";
    }

    @EventHandler
    public void onSpawn(NPCSpawnEvent event) {
        scales.apply(event.getNPC(), 5);
    }

    @EventHandler
    public void onRemove(NPCRemoveEvent event) {
        scales.forget(event.getNPC().getId());
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        if (updates != null) updates.tell(event.getPlayer());
    }

    Tasks tasks() {
        return tasks;
    }

    Messages messages() {
        return messages;
    }

    Scales scales() {
        return scales;
    }
}
