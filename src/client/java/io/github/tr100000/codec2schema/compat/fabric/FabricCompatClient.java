//? if fapi: >0 {
package io.github.tr100000.codec2schema.compat.fabric;

import com.google.gson.JsonObject;
import dev.kikugie.fletching_table.fabric.Entrypoint;
import io.github.tr100000.codec2schema.ModUtils;
import io.github.tr100000.codec2schema.PluginSide;
import io.github.tr100000.codec2schema.api.Codec2SchemaEntrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
@Entrypoint("codec2schema:client")
@Codec2SchemaEntrypoint(PluginSide.CLIENT)
public class FabricCompatClient implements Codec2SchemaPlugin {
    @Override
    public void registerHandlers() {
        //? if fabric_model_loading_api {
        if (ModUtils.hasFabricModelLoadingApi()) {
            io.github.tr100000.codec2schema.api.MapCodecHandlerRegistry.register(KeyExistsCodecHandler::predicate, KeyExistsCodecHandler::new);
        }
        //? }
    }

    @Override
    public boolean shouldRun() {
        return ModUtils.hasFabricModelLoadingApi();
    }

    @Override
    public void writeExtraInfo(JsonObject pluginInfoJson) {
        if (!ModUtils.hasFabricApi()) {
            pluginInfoJson.addProperty("disabledReason", "Fabric API is not loaded");
        }
    }

    @Override
    public @Nullable Identifier getId() {
        return ModUtils.id("client/fabric_compat");
    }
}
//?}
