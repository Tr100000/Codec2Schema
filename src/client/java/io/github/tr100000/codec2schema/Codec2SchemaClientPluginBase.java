package io.github.tr100000.codec2schema;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import io.github.tr100000.codec2schema.api.SchemaExporter;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

@ApiStatus.Internal
@NullMarked
public abstract sealed class Codec2SchemaClientPluginBase implements Codec2SchemaPlugin permits Codec2SchemaClientPlugin {
    protected void exportResourceCodec(SchemaExporter exporter, Codec<?> codec, String path) {
        exporter.accept(codec, "resources", path + ".json");
    }
}
