//? if >=26.4 {
package io.github.tr100000.codec2schema.impl.wrapped;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.api.Utils;
import io.github.tr100000.codec2schema.api.ValueStringPair;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;

import java.util.List;
import java.util.Optional;

public class WrappedSingleKeyDispatchCodecHandler<K, V> implements CodecHandler<WrappedSingleKeyDispatchCodec<K, V>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof WrappedSingleKeyDispatchCodec<?, ?>;
    }

    public static WrappedSingleKeyDispatchCodecHandler<?, ?> createHandler() {
        return new WrappedSingleKeyDispatchCodecHandler<>();
    }

    @Override
    public Schema toSchema(WrappedSingleKeyDispatchCodec<K, V> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        Optional<List<ValueStringPair<K>>> possibleValues = Utils.getPossibleValues(codec.keyCodec());

        ObjectSchema schema = Schema.createObject();

        if (possibleValues.isPresent()) {
            for (ValueStringPair<K> valuePair : possibleValues.get()) {
                schema.oneOf(Schema.createObject()
                        .required(valuePair.str())
                        .property(valuePair.str(), context.requestDefinition(codec.valueCodecGetter().apply(valuePair.value())))
                        .additionalProperties(Schema.never())
                );
            }
        }

        return schema;
    }
}
//?}
