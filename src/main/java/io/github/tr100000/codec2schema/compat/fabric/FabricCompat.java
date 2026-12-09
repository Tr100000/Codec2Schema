//? if fapi: >0 {
package io.github.tr100000.codec2schema.compat.fabric;

import com.google.gson.JsonObject;
import dev.kikugie.fletching_table.fabric.Entrypoint;
import io.github.tr100000.codec2schema.ModUtils;
import io.github.tr100000.codec2schema.PluginSide;
import io.github.tr100000.codec2schema.api.Codec2SchemaEntrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import io.github.tr100000.codec2schema.api.CodecHandlerRegistry;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

@Entrypoint
@Codec2SchemaEntrypoint(PluginSide.COMMON)
public class FabricCompat implements Codec2SchemaPlugin {
    @Override
    public void registerHandlers() {
        if (ModUtils.hasFabricDimensionsApi()) {
            CodecHandlerRegistry.register(FailSoftMapCodecHandler::predicate, FailSoftMapCodecHandler::new);
        }
    }

    @Override
    public boolean shouldRun() {
        return ModUtils.hasFabricDimensionsApi();
    }

    @Override
    public void writeExtraInfo(JsonObject pluginInfoJson) {
        if (!ModUtils.hasFabricApi()) {
            pluginInfoJson.addProperty("disabledReason", "Fabric API is not loaded");
        }
    }

    @Override
    public @Nullable Identifier getId() {
        return ModUtils.id("common/fabric_compat");
    }
}
//?}
