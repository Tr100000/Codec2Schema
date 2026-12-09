package io.github.tr100000.codec2schema.mixin.bootstrap;

import io.github.tr100000.codec2schema.Codec2Schema;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Main.class)
public abstract class MainMixin {
    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Util;startTimerHackThread()V"), method = "main")
    private static void afterModInit(CallbackInfo info) {
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER) {
            Codec2Schema.afterBootstrap();
        }
    }
}
