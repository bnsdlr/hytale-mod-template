package de.bsdlr.plugin.config;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;

public class PluginConfig {
    public static final BuilderCodec<PluginConfig> CODEC = BuilderCodec.builder(PluginConfig.class, PluginConfig::new)
            .appendInherited(new KeyedCodec<>("Enabled", Codec.BOOLEAN),
                    (pluginConfig, s) -> pluginConfig.enabled = s,
                    pluginConfig -> pluginConfig.enabled,
                    (pluginConfig, parent) -> pluginConfig.enabled = parent.enabled)
            .add()
            .build();
    protected boolean enabled = true;

    public void validate() {
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
