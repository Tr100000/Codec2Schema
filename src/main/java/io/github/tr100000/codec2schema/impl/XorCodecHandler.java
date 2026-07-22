package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.XorCodec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.Schema;

public class XorCodecHandler implements CodecHandler<XorCodec<?, ?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof XorCodec<?, ?>;
    }

    @Override
    public Schema toSchema(XorCodec<?, ?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return Schema.createEmpty()
                .oneOf(context.requestDefinition(codec.first()), context.requestDefinition(codec.second()));
    }

    @Override
    public boolean shouldInline(XorCodec<?, ?> codec) {
        return true;
    }
}
