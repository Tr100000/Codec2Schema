package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.EitherCodec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.Schema;

public class EitherCodecHandler implements CodecHandler<EitherCodec<?, ?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof EitherCodec<?, ?>;
    }

    @Override
    public Schema toSchema(EitherCodec<?, ?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return Schema.createEmpty()
                .anyOf(context.requestDefinition(codec.first()), context.requestDefinition(codec.second()));
    }

    @Override
    public boolean shouldInline(EitherCodec<?, ?> codec) {
        return true;
    }
}
