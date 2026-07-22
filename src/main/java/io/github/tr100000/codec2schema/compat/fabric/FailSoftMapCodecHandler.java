//? if fapi: >0 {
package io.github.tr100000.codec2schema.compat.fabric;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.impl.UnboundedMapCodecHandler;
import io.github.tr100000.schema4j.Schema;
import net.fabricmc.fabric.impl.dimension.FailSoftMapCodec;

@SuppressWarnings("UnstableApiUsage")
public class FailSoftMapCodecHandler implements CodecHandler<FailSoftMapCodec<?, ?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof FailSoftMapCodec<?, ?>;
    }

    @Override
    public Schema toSchema(FailSoftMapCodec<?, ?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return UnboundedMapCodecHandler.toSchema(codec.keyCodec(), codec.elementCodec(), context);
    }
}
//?}
