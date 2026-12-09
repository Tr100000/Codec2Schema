package io.github.tr100000.codec2schema.mixin.client.bootstrap;

import io.github.tr100000.codec2schema.Codec2Schema;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Ljava/lang/Thread;currentThread()Ljava/lang/Thread;"))
    private void afterModInit(CallbackInfo ci) {
        Codec2Schema.afterBootstrap();
    }
}
