package io.github.tr100000.codec2schema;

import dev.kikugie.fletching_table.fabric.Entrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaEntrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import io.github.tr100000.codec2schema.api.SchemaExporter;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.tags.TagFile;
import org.jspecify.annotations.NullMarked;

@NullMarked
@Entrypoint
@Codec2SchemaEntrypoint(PluginSide.COMMON)
public final class Codec2SchemaCommonPlugin extends Codec2SchemaCommonPluginBase implements Codec2SchemaPlugin {
    @Override
    public void generateSchemas(SchemaExporter exporter) {
        exportedSchemasTracker.clear();

        // https://minecraft.wiki/w/Data_pack#Folder_structure
        exportDataCodec(exporter, TagFile.CODEC, "tags");

        exportAll(exporter, RegistryDataLoader.WORLDGEN_REGISTRIES, RegistryDataLoader.DIMENSION_REGISTRIES);
    }
}
