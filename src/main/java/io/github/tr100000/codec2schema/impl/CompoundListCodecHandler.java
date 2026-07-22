package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.CompoundListCodec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.mixin.CompoundListCodecAccessor;
import io.github.tr100000.schema4j.Schema;

public class CompoundListCodecHandler implements CodecHandler<CompoundListCodec<?, ?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof CompoundListCodec<?, ?>;
    }

    @Override
    public Schema toSchema(CompoundListCodec<?, ?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        CompoundListCodecAccessor<?, ?> accessor = (CompoundListCodecAccessor<?, ?>)(Object)codec;
        assert accessor != null;

        return Schema.createObject()
                .propertyNames(context.requestDefinition(accessor.getKeyCodec()))
                .additionalProperties(context.requestDefinition(accessor.getElementCodec()));
    }
}
