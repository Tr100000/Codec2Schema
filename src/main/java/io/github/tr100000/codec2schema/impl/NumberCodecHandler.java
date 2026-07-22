package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.NumberSchema;
import io.github.tr100000.schema4j.Schema;
import net.minecraft.util.ExtraCodecs;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public record NumberCodecHandler(boolean integer, Optional<Number> min, Optional<Number> max) implements CodecHandler<Codec<?>> {
    public NumberCodecHandler(boolean integer, Number min, Number max) {
        this(integer, Optional.of(min), Optional.of(max));
    }

    public static boolean predicate(Codec<?> codec) {
        return codec instanceof PrimitiveCodec<?>;
    }

    public static @Nullable NumberCodecHandler createHandler(Codec<?> codec) {
        if (codec == Codec.BYTE) {
            return new NumberCodecHandler(true, Byte.MIN_VALUE, Byte.MAX_VALUE);
        } else if (codec == Codec.SHORT) {
            return new NumberCodecHandler(true, Short.MIN_VALUE, Short.MAX_VALUE);
        } else if (codec == Codec.INT) {
            return new NumberCodecHandler(true, Integer.MIN_VALUE, Integer.MAX_VALUE);
        } else if (codec == Codec.LONG) {
            return new NumberCodecHandler(true, Long.MIN_VALUE, Long.MAX_VALUE);
        } else if (codec == Codec.FLOAT || codec == Codec.DOUBLE) {
            return new NumberCodecHandler(false, Optional.empty(), Optional.empty());
        } else {
            return null;
        }
    }

    public static boolean rangePredicate(Codec<?> codec) {
        return codec == ExtraCodecs.UNSIGNED_BYTE;
    }

    public static @Nullable NumberCodecHandler createRangedHandler(Codec<?> codec) {
        if (codec == ExtraCodecs.UNSIGNED_BYTE) {
            return new NumberCodecHandler(true, Optional.empty(), Optional.of(255L));
        } else {
            return null;
        }
    }

    @Override
    public Schema toSchema(Codec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        NumberSchema schema = Schema.createNumber()
                .integer(integer);
        min.ifPresent(schema::minimum);
        max.ifPresent(schema::maximum);
        return schema;
    }

    @Override
    public boolean shouldInline(Codec<?> codec) {
        return true;
    }
}
