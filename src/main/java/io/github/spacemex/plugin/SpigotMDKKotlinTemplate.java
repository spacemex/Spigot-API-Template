package io.github.spacemex.plugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class SpigotMDKKotlinTemplate extends JavaPlugin {

    public static final String PLUGIN_ID = "spigot_mdk_kotlin_template";

    @Override
    public void onEnable() {
        getLogger().info("Example Plugin Loaded");
    }

    @Override
    public void onDisable() {
        getLogger().info("Example Plugin disabled");
    }
}
