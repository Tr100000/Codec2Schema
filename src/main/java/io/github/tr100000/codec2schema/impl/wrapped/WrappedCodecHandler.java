package io.github.tr100000.codec2schema.impl.wrapped;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.api.codec.WrappedCodec;
import io.github.tr100000.schema4j.Schema;

public record WrappedCodecHandler(WrappedCodec<?> codec) implements CodecHandler<WrappedCodec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof WrappedCodec<?>;
    }

    @Override
    public Schema toSchema(WrappedCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return context.requestDefinition(codec.original());
    }

    @Override
    public boolean shouldInline(WrappedCodec<?> codec) {
        return true;
    }
}
