package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.MapCodec;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.ObjectSchema;

public class WrappedFieldMapCodecHandler implements MapCodecHandler<WrappedFieldMapCodec<?>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec instanceof WrappedFieldMapCodec<?>;
    }

    @Override
    public void field(ObjectSchema schema, WrappedFieldMapCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        schema.requiredProperty(codec.fieldName(), context.requestDefinition(codec.original()));
    }
}
