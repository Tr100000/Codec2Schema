package io.github.tr100000.codec2schema.impl.wrapped;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.api.ValueStringPair;
import io.github.tr100000.codec2schema.api.codec.CodecWithValuePairs;
import io.github.tr100000.schema4j.Schema;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.stream.Stream;

public class CodecWithValuesHandler implements CodecHandler<CodecWithValuePairs<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof CodecWithValuePairs<?>;
    }

    @Override
    public Schema toSchema(CodecWithValuePairs<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        if (codec.getName().isPresent()) {
            return context.requestDefinition(codec.getName().get(), () -> createFromValues(context, codec.possibleValues().stream().map(ValueStringPair::str), codec.fallbackCodec()));
        }
        else {
            List<? extends ValueStringPair<?>> stringValues = codec.possibleValues();
            if (!stringValues.isEmpty()) {
                return createFromValues(context, stringValues.stream().map(ValueStringPair::str), codec.fallbackCodec());
            }
            return context.requestDefinition(codec.original());
        }
    }

    public static Schema createFromValues(SchemaContext context, Stream<String> values, @Nullable Codec<?> fallbackCodec) {
        Schema enumSchema = Schema.createString()
                .enumValues(values.toArray(String[]::new));

        if (fallbackCodec != null) {
            return Schema.createEmpty()
                    .anyOf(enumSchema)
                    .anyOf(context.requestDefinition(fallbackCodec));
        }
        else {
            return enumSchema;
        }
    }

    @Override
    public boolean shouldInline(CodecWithValuePairs<?> codec) {
        return codec.getName().isPresent();
    }
}
