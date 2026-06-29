//? if trutils: >0 {
package io.github.tr100000.codec2schema.compat.trutils;

import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import io.github.tr100000.codec2schema.ModUtils;
import io.github.tr100000.codec2schema.PluginSide;
import io.github.tr100000.codec2schema.api.Codec2SchemaEntrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import io.github.tr100000.codec2schema.api.CodecValueLister;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

@Entrypoint("codec2schema:common")
@Codec2SchemaEntrypoint(PluginSide.COMMON)
public class TrUtilsCompat implements Codec2SchemaPlugin {
    @Override
    public void registerHandlers() {
        CodecValueLister.LISTERS.add(new CodecFromMapLister());
    }

    @Override
    public boolean shouldRun() {
        return ModUtils.hasTrUtils();
    }

    @Override
    public @Nullable Identifier getId() {
        return ModUtils.id("common/trutils_compat");
    }
}
//?}
