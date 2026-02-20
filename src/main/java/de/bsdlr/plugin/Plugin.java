package de.bsdlr.plugin;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.util.Config;
import de.bsdlr.plugin.commands.PluginCommand;
import de.bsdlr.plugin.config.PluginConfig;

public class Plugin extends JavaPlugin {
    public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    private static Plugin instance;

    private final Config<PluginConfig> config;

    public static Plugin get() {
        return instance;
    }

    public Plugin(JavaPluginInit init) {
        super(init);
        config = this.withConfig("config", PluginConfig.CODEC);
        instance = this;
    }

    @Override
    protected void setup() {
        LOGGER.atInfo().log("=========================================================");
        LOGGER.atInfo().log("             Setting up " + this.getManifest().getName() + "!");
        LOGGER.atInfo().log("=========================================================");

        config.get().validate();
        config.save();

        this.getCommandRegistry().registerCommand(new PluginCommand());
    }

    @Override
    protected void start() {
        LOGGER.atInfo().log(this.getManifest().getName() + " starting!");
    }

    @Override
    protected void shutdown() {
        LOGGER.atInfo().log("Shutting down " + this.getManifest().getName() + "!");
        config.save();
    }

    public Config<PluginConfig> getConfig() {
        return this.config;
    }
}
