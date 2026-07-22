package io.github.tr100000.codec2schema.impl.wrapped;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.api.codec.WrappedUnitCodec;
import io.github.tr100000.schema4j.Schema;

public class WrappedUnitCodecHandler implements CodecHandler<WrappedUnitCodec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof WrappedUnitCodec<?>;
    }

    @Override
    public Schema toSchema(WrappedUnitCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return Schema.createEmpty();
    }

    @Override
    public boolean shouldInline(WrappedUnitCodec<?> codec) {
        return true;
    }
}
