package io.github.tr100000.codec2schema.mixin;

import io.github.tr100000.codec2schema.ModUtils;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;

public class Codec2SchemaMixinPlugin implements IMixinConfigPlugin {
    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.contains("compat.fabric")) {
            if (targetClassName.endsWith("CustomUnbakedBlockStateModelRegistry"))
                return ModUtils.hasFabricModelLoadingApi();
        }

        return true;
    }
}
