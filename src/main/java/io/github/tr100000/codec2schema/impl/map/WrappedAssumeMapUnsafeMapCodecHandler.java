package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.MapCodec;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.ObjectSchema;

public class WrappedAssumeMapUnsafeMapCodecHandler implements MapCodecHandler<WrappedAssumeMapUnsafeMapCodec<?>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec instanceof WrappedAssumeMapUnsafeMapCodec<?>;
    }

    @Override
    public void field(ObjectSchema schema, WrappedAssumeMapUnsafeMapCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        schema.allOf(context.requestDefinition(codec.originalBeforeAssume()));
    }
}
