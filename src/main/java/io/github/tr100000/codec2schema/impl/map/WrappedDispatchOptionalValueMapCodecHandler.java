package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import io.github.tr100000.codec2schema.Codec2Schema;
import io.github.tr100000.codec2schema.api.JsonUtils;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.api.Utils;
import io.github.tr100000.codec2schema.api.ValueStringPair;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import java.util.List;
import java.util.Optional;

public class WrappedDispatchOptionalValueMapCodecHandler<K, V> implements MapCodecHandler<WrappedDispatchOptionalValueMapCodec<K, V>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec instanceof WrappedDispatchOptionalValueMapCodec<?,?>;
    }

    public static WrappedDispatchOptionalValueMapCodecHandler<?, ?> create() {
        return new WrappedDispatchOptionalValueMapCodecHandler<>();
    }

    public static <K, V> Schema createSchema(WrappedDispatchOptionalValueMapCodec<K, V> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return new WrappedDispatchOptionalValueMapCodecHandler<K, V>().toSchema(codec, context, definitionContext);
    }

    @Override
    public void field(ObjectSchema schema, WrappedDispatchOptionalValueMapCodec<K, V> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        String typeKey = codec.typeKey();
        String dispatchKey = codec.dispatchKey();
        if (context.debugMode) Codec2Schema.LOGGER.info("Starting dispatch: {} -> {}", typeKey, dispatchKey);

        Codec<K> keyCodec = codec.keyCodec();
        Optional<List<ValueStringPair<K>>> possibleValues = Utils.getPossibleValues(keyCodec);
        if (possibleValues.isPresent()) {
            List<String> enumValues = new ObjectArrayList<>();

            possibleValues.get().forEach(value -> {
                if (context.debugMode) Codec2Schema.LOGGER.info(value.str());

                Schema valueSchema = Schema.createObject()
                        .property(dispatchKey, context.requestDefinition(codec.valueCodecFunction().apply(value.value())));

                enumValues.add(value.str());
                schema.allOf(JsonUtils.schemaIfPropertyEquals(typeKey, value.str(), valueSchema));
            });

            schema.requiredProperty(typeKey, Schema.createString()
                    .enumValues(enumValues));
        }
        else {
            schema.requiredProperty(typeKey, Schema.createEmpty());
        }

        if (context.debugMode) Codec2Schema.LOGGER.info("Finished dispatch: {} -> {}", typeKey, dispatchKey);
    }
}
