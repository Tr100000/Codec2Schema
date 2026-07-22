package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.EitherMapCodec;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.mixin.EitherMapCodecAccessor;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;

public class EitherMapCodecHandler implements MapCodecHandler<EitherMapCodec<?, ?>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec instanceof EitherMapCodec<?, ?>;
    }

    @Override
    public Schema toSchema(EitherMapCodec<?, ?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        EitherMapCodecAccessor<?, ?> accessor = (EitherMapCodecAccessor<?, ?>)(Object)codec;
        assert accessor != null;
        return Schema.createEmpty()
                .anyOf(context.requestDefinition(accessor.getFirst().codec()))
                .anyOf(context.requestDefinition(accessor.getSecond().codec()));
    }

    @Override
    public void field(ObjectSchema schema, EitherMapCodec<?, ?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        EitherMapCodecAccessor<?, ?> accessor = (EitherMapCodecAccessor<?, ?>)(Object)codec;
        assert accessor != null;
        schema
                .anyOf(context.requestDefinition(accessor.getFirst().codec()))
                .anyOf(context.requestDefinition(accessor.getSecond().codec()));
    }
}
