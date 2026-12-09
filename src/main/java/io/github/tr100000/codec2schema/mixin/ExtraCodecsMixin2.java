//? if >=26.4 {
package io.github.tr100000.codec2schema.mixin;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.impl.wrapped.WrappedSingleKeyDispatchCodec;
import net.minecraft.util.ExtraCodecs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Function;

@Mixin(ExtraCodecs.class)
public abstract class ExtraCodecsMixin2 {
    @Inject(method = "singleKeyDispatch", at = @At("RETURN"), cancellable = true)
    private static <K, V> void singleKeyDispatch(Codec<K> keyCodec, Function<V, K> keyGetter, Function<K, Codec<V>> valueCodecGetter, CallbackInfoReturnable<Codec<V>> cir) {
        Codec<V> capturedReturnValue = cir.getReturnValue();
        cir.setReturnValue(new WrappedSingleKeyDispatchCodec<>(capturedReturnValue, keyCodec, keyGetter, valueCodecGetter));
    }
}
//?}
