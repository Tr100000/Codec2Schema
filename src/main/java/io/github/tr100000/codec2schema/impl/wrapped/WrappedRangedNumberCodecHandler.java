package io.github.tr100000.codec2schema.impl.wrapped;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.NumberSchema;
import io.github.tr100000.schema4j.Schema;

public class WrappedRangedNumberCodecHandler implements CodecHandler<WrappedRangedNumberCodec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof WrappedRangedNumberCodec<?>;
    }

    @Override
    public Schema toSchema(WrappedRangedNumberCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        NumberSchema schema = Schema.createNumber()
                .integer(codec.isInteger());

        codec.min().ifPresent(bound -> {
            if (bound.exclusive()) schema.exclusiveMinimum(bound.value());
            else schema.minimum(bound.value());
        });
        codec.max().ifPresent(bound -> {
            if (bound.exclusive()) schema.exclusiveMaximum(bound.value());
            else schema.maximum(bound.value());
        });

        return schema;
    }
}
