package io.github.tr100000.codec2schema;

import dev.kikugie.fletching_table.fabric.Entrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaEntrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import io.github.tr100000.codec2schema.api.SchemaExporter;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

@Entrypoint
@Codec2SchemaEntrypoint(PluginSide.COMMON)
public class Codec2SchemaConfigPlugin implements Codec2SchemaPlugin {
    @Override
    public void generateSchemas(SchemaExporter exporter) {
        exporter.accept(Codec2SchemaConfig.CODEC, "config", Codec2Schema.MODID + ".json");
    }

    @Override
    public @Nullable Identifier getId() {
        return ModUtils.id("common/config");
    }
}
