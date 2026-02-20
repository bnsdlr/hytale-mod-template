package de.bsdlr.plugin.commands;

import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;
import de.bsdlr.plugin.Plugin;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

import java.util.concurrent.CompletableFuture;

public class PluginCommand extends AbstractCommandCollection {
    public PluginCommand() {
        super("plugin", "plugin command");
        this.requirePermission("plugin.command");
        this.addSubCommand(new SetCommand());
        this.addSubCommand(setEnabledCommand("enable", "Enables the plugin.", true, "e", "on"));
        this.addSubCommand(setEnabledCommand("disable", "Disables the plugin.", false, "d", "off"));
    }

    private static AbstractCommand setEnabledCommand(String name, String description, boolean enabled, String... aliases) {
        return new AbstractCommand(name, description) {
            { this.addAliases(aliases); }
            @NullableDecl
            @Override
            protected CompletableFuture<Void> execute(@NonNullDecl CommandContext ctx) {
                Plugin.get().getConfig().get().setEnabled(enabled);
                return null;
            }
        };
    }

    private static class SetCommand extends AbstractCommandCollection {
        public SetCommand() {
            super("set", "Set config values.");
            this.addAliases("s", "se");
        }
    }
}