package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.Schema;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

public record PrimitiveCodecHandler(Supplier<Schema> schemaFactory) implements CodecHandler<PrimitiveCodec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof PrimitiveCodec<?>;
    }

    public static @Nullable PrimitiveCodecHandler createHandler(PrimitiveCodec<?> codec) {
        if (codec == Codec.BOOL) {
            return new PrimitiveCodecHandler(Schema::createBool);
        }
        else if (codec == Codec.STRING) {
            return new PrimitiveCodecHandler(Schema::createString);
        }
        else {
            return null;
        }
    }

    @Override
    public Schema toSchema(PrimitiveCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return schemaFactory.get();
    }

    @Override
    public boolean shouldInline(PrimitiveCodec<?> codec) {
        return true;
    }
}
