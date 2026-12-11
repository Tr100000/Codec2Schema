package io.github.tr100000.codec2schema;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.Codec2SchemaEntrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import io.github.tr100000.codec2schema.api.SchemaExporter;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.tags.TagFile;

import java.util.Collection;
import java.util.List;
import java.util.Set;

//? if fabric
@dev.kikugie.fletching_table.fabric.Entrypoint
@Codec2SchemaEntrypoint
public class Codec2SchemaCommonPlugin implements Codec2SchemaPlugin {
    protected final ExportedSchemasTracker exportedSchemasTracker = new ExportedSchemasTracker();

    @Override
    public void generateSchemas(SchemaExporter exporter) {
        exportedSchemasTracker.clear();

        exportDataCodec(exporter, TagFile.CODEC, "tags");

        //~ if <=26.1 'RegistryDataLoader.WORLD_REGISTRIES, RegistryDataLoader.DIMENSION_REGISTRIES, RegistryDataLoader.RELOADABLE_REGISTRIES' -> 'RegistryDataLoader.WORLDGEN_REGISTRIES, RegistryDataLoader.DIMENSION_REGISTRIES'
        exportAll(exporter, RegistryDataLoader.WORLD_REGISTRIES, RegistryDataLoader.DIMENSION_REGISTRIES, RegistryDataLoader.RELOADABLE_REGISTRIES);
    }

    protected void exportDataCodec(SchemaExporter exporter, Codec<?> codec, String path) {
        exporter.accept(codec, "data", path + ".json");
        exportedSchemasTracker.add(path, codec);
    }

    @SafeVarargs
    protected final void exportAll(SchemaExporter exporter, Collection<RegistryDataLoader.RegistryData<?>>... registryLists) {
        Set<RegistryDataLoader.RegistryData<?>> registries = new ObjectArraySet<>();
        for (Collection<RegistryDataLoader.RegistryData<?>> registryList : registryLists)
            registries.addAll(registryList);

        for (RegistryDataLoader.RegistryData<?> registry : registries)
            exportDataCodec(exporter, registry.elementCodec(), registry.key().identifier().getPath());

        checkExportedAll(registries);
    }

    protected void checkExportedAll(Collection<RegistryDataLoader.RegistryData<?>> registryList) {
        boolean hasAll = true;
        for (RegistryDataLoader.RegistryData<?> r : registryList) {
            if (!exportedSchemasTracker.checkHas(r.key().identifier().getPath(), r.elementCodec()))
                hasAll = false;
        }

        if (!hasAll && ModLoaderAccess.INSTANCE.isDevEnvironment())
            throw new IllegalStateException("Didn't export some codecs");
    }

    protected record ExportedSchemasTracker(List<ExportedSchemaInfo> codecs) {
        public ExportedSchemasTracker() {
            this(new ObjectArrayList<>());
        }

        public void clear() {
            codecs.clear();
        }

        public void add(String path, Codec<?> codec) {
            codecs.add(new ExportedSchemaInfo(path, codec));
        }

        public boolean checkHas(String path, Codec<?> codec) {
            if (!codecs.contains(new ExportedSchemaInfo(path, codec))) {
                Codec2Schema.LOGGER.warn("Didn't export {}", path);
                return false;
            }
            return true;
        }
    }

    private record ExportedSchemaInfo(String path, Codec<?> codec) {}
}
