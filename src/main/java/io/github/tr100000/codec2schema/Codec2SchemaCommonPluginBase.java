package io.github.tr100000.codec2schema;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import io.github.tr100000.codec2schema.api.SchemaExporter;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import net.minecraft.resources.RegistryDataLoader;
import org.jetbrains.annotations.ApiStatus;

import java.util.Collection;
import java.util.List;
import java.util.Set;

@ApiStatus.Internal
public abstract sealed class Codec2SchemaCommonPluginBase implements Codec2SchemaPlugin permits Codec2SchemaCommonPlugin {
    protected final ExportedSchemasTracker exportedSchemasTracker = new ExportedSchemasTracker();

    protected void exportDataCodec(SchemaExporter exporter, Codec<?> codec, String path) {
        exporter.accept(codec, "data", path + ".json");
        exportedSchemasTracker.add(path, codec);
    }

    protected void exportDataWorldgenCodec(SchemaExporter exporter, Codec<?> codec, String path) {
        exportDataCodec(exporter, codec, "worldgen/" + path);
    }

    @SafeVarargs
    protected final void checkExportedAll(Collection<RegistryDataLoader.RegistryData<?>>... registryLists) {
        Set<RegistryDataLoader.RegistryData<?>> registries = new ObjectArraySet<>();
        for (Collection<RegistryDataLoader.RegistryData<?>> registryList : registryLists)
            registries.addAll(registryList);
        checkExportedAll(registries);
    }

    protected void checkExportedAll(Collection<RegistryDataLoader.RegistryData<?>> registryList) {
        registryList.forEach(r -> exportedSchemasTracker.checkHas(r.key().identifier().getPath(), r.elementCodec()));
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

        public void checkHas(String path, Codec<?> codec) {
            if (!codecs.contains(new ExportedSchemaInfo(path, codec))) {
                if (ModLoaderAccess.INSTANCE.isDevEnvironment()) {
                    throw new IllegalStateException(String.format("Didn't export %s", path));
                }
                else {
                    Codec2Schema.LOGGER.warn("Didn't export {}", path);
                }
            }
        }
    }

    private record ExportedSchemaInfo(String path, Codec<?> codec) {}
}
