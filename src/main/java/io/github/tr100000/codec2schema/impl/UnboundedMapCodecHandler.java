package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.UnboundedMapCodec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.Schema;

public record UnboundedMapCodecHandler(UnboundedMapCodec<?, ?> codec) implements CodecHandler<UnboundedMapCodec<?, ?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof UnboundedMapCodec<?, ?>;
    }

    @Override
    public Schema toSchema(UnboundedMapCodec<?, ?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return toSchema(codec.keyCodec(), codec.elementCodec(), context);
    }

    public static Schema toSchema(Codec<?> keyCodec, Codec<?> elementCodec, SchemaContext context) {
        return Schema.createObject()
                .propertyNames(context.requestDefinition(keyCodec))
                .additionalProperties(context.requestDefinition(elementCodec));
    }
}
