package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.DispatchedMapCodec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.api.Utils;
import io.github.tr100000.codec2schema.api.ValueStringPair;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class DispatchedMapCodecHandler<K, V> implements CodecHandler<DispatchedMapCodec<K, V>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof DispatchedMapCodec<?,?>;
    }

    public static DispatchedMapCodecHandler<?, ?> createHandler() {
        return new DispatchedMapCodecHandler<>();
    }

    @Override
    public Schema toSchema(DispatchedMapCodec<K, V> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        Optional<List<ValueStringPair<K>>> possibleKeys = Utils.getPossibleValues(codec.keyCodec());
        return possibleKeys
                .map(valueStringPairs -> toSchema(valueStringPairs.stream()
                .map(pair -> pair.mapValue(codec.valueCodecFunction()::apply)), context))
                .orElseGet(Schema::createEmpty);
    }

    public static <T extends Codec<?>> Schema toSchema(Stream<ValueStringPair<T>> pairs, SchemaContext context) {
        ObjectSchema schema = Schema.createObject();
        pairs.forEachOrdered(key -> schema.property(key.str(), context.requestDefinition(key.value())));
        return schema;
    }
}
