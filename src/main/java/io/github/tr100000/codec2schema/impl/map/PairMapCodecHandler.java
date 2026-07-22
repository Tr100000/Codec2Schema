package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.PairMapCodec;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.mixin.PairMapCodecAccessor;
import io.github.tr100000.schema4j.ObjectSchema;

public class PairMapCodecHandler implements MapCodecHandler<PairMapCodec<?, ?>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec instanceof PairMapCodec<?, ?>;
    }

    @Override
    public void field(ObjectSchema schema, PairMapCodec<?, ?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        PairMapCodecAccessor<?, ?> accessor = (PairMapCodecAccessor<?, ?>)(Object)codec;
        assert accessor != null;
        schema
                .allOf(context.requestDefinition(accessor.getFirst().codec()))
                .allOf(context.requestDefinition(accessor.getSecond().codec()));
    }
}
