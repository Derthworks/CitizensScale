package io.github.derthworks.citizensscale;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.plugin.java.JavaPlugin;

// Saved sizes live in scales.yml, keyed by NPC id.
final class Scales {
    private static final boolean DEBUG = Boolean.getBoolean("citizensscale.debug");
    private final JavaPlugin plugin;
    private final Tasks tasks;
    private final Attribute attribute;
    private final File file;
    private final Map<Integer, Double> sizes = new ConcurrentHashMap<>();

    Scales(JavaPlugin plugin, Tasks tasks, Attribute attribute) {
        this.plugin = plugin;
        this.tasks = tasks;
        this.attribute = attribute;
        this.file = new File(plugin.getDataFolder(), "scales.yml");
    }

    // The key changed from generic.scale to scale in 1.21.3. Looking it up keeps one jar working on both sides.
    static Attribute findAttribute() {
        for (String key : new String[] {"scale", "generic.scale"}) {
            Attribute found = Registry.ATTRIBUTE.get(NamespacedKey.minecraft(key));
            if (found != null) return found;
        }
        return null;
    }

    void load() {
        sizes.clear();
        YamlConfiguration data = YamlConfiguration.loadConfiguration(file);
        ConfigurationSection section = data.getConfigurationSection("npcs");
        ConfigurationSection old = plugin.getConfig().getConfigurationSection("npcs");
        boolean migrate = !file.exists() && old != null;
        if (migrate) section = old;
        if (section != null) {
            for (String id : section.getKeys(false)) {
                try {
                    sizes.put(Integer.parseInt(id), section.getDouble(id));
                } catch (NumberFormatException ignored) {
                }
            }
        }
        if (migrate) {
            save();
            plugin.getConfig().set("npcs", null);
            plugin.saveConfig();
            plugin.getLogger().info("Saved sizes moved from config.yml to scales.yml: " + sizes.size());
        }
    }

    synchronized void save() {
        YamlConfiguration data = new YamlConfiguration();
        data.options().setHeader(java.util.List.of("Saved NPC sizes: npc id -> size. Edit with /npcscale, then this file updates itself."));
        sizes.forEach((id, size) -> data.set("npcs." + id, size));
        try {
            data.save(file);
        } catch (IOException e) {
            plugin.getLogger().severe("Could not save scales.yml: " + e.getMessage());
        }
    }

    Double get(int id) {
        return sizes.get(id);
    }

    int count() {
        return sizes.size();
    }

    void set(NPC npc, double size) {
        sizes.put(npc.getId(), size);
        save();
        apply(npc, 1);
    }

    void reset(NPC npc) {
        sizes.remove(npc.getId());
        save();
        Entity entity = npc.getEntity();
        if (entity != null) tasks.entity(entity, () -> write(entity, null), 1);
    }

    void forget(int id) {
        if (sizes.remove(id) != null) save();
    }

    void apply(NPC npc, long delayTicks) {
        Double size = sizes.get(npc.getId());
        Entity entity = npc.getEntity();
        if (size != null && entity != null) tasks.entity(entity, () -> write(entity, sizes.getOrDefault(npc.getId(), size)), delayTicks);
    }

    boolean living(NPC npc) {
        return npc.getEntity() == null || npc.getEntity() instanceof LivingEntity;
    }

    private void write(Entity entity, Double size) {
        if (!(entity instanceof LivingEntity living)) return;
        AttributeInstance instance = living.getAttribute(attribute);
        if (instance == null) return;
        instance.setBaseValue(size == null ? instance.getDefaultValue() : size);
        if (DEBUG) plugin.getLogger().info("Debug: " + entity.getName() + " scale " + instance.getBaseValue() + " on " + Thread.currentThread().getName());
    }
}
