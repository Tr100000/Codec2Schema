package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.Schema;

public class PassthroughCodecHandler implements CodecHandler<Codec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec == Codec.PASSTHROUGH;
    }

    @Override
    public Schema toSchema(Codec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return Schema.createEmpty();
    }

    @Override
    public boolean shouldInline(Codec<?> codec) {
        return true;
    }
}
