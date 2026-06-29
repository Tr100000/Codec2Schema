package io.github.tr100000.codec2schema;

import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import net.minecraft.resources.Identifier;

public record ExportContext(Codec2SchemaPlugin plugin, String modid, String modVersion, PluginSide side) {
    //? if fabric {
    public ExportContext(Codec2SchemaPlugin plugin, net.fabricmc.loader.api.ModContainer mod, PluginSide side) {
        this(plugin, mod.getMetadata().getId(), mod.getMetadata().getVersion().getFriendlyString(), side);
    }
    //?}
    
    public Identifier getPluginId() {
        return Codec2Schema.getPluginId(plugin, modid, side);
    }
}
