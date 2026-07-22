package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.MapCodec;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.api.codec.WrappedMapCodec;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;

public class WrappedUnitMapCodecHandler implements MapCodecHandler<WrappedMapCodec<?>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec instanceof WrappedMapCodec<?> wrappedMapCodec && wrappedMapCodec.isUnitCodec();
    }

    @Override
    public Schema toSchema(WrappedMapCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return Schema.createEmpty();
    }

    @Override
    public void field(ObjectSchema schema, WrappedMapCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        // do nothing
    }
}
