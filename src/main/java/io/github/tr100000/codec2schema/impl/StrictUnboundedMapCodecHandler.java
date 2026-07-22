package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.Schema;
import net.minecraft.util.ExtraCodecs;

public class StrictUnboundedMapCodecHandler implements CodecHandler<ExtraCodecs.StrictUnboundedMapCodec<?, ?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof ExtraCodecs.StrictUnboundedMapCodec<?, ?>;
    }

    @Override
    public Schema toSchema(ExtraCodecs.StrictUnboundedMapCodec<?, ?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return Schema.createObject()
                .propertyNames(context.requestDefinition(codec.keyCodec()))
                .additionalProperties(context.requestDefinition(codec.elementCodec()));
    }
}
