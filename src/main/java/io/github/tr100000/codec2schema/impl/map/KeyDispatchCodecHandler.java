package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapDecoder;
import com.mojang.serialization.codecs.KeyDispatchCodec;
import io.github.tr100000.codec2schema.Codec2Schema;
import io.github.tr100000.codec2schema.api.JsonUtils;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.api.Utils;
import io.github.tr100000.codec2schema.api.ValueStringPair;
import io.github.tr100000.codec2schema.mixin.KeyDispatchCodecAccessor;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import java.util.List;
import java.util.Optional;

public class KeyDispatchCodecHandler<K, V> implements MapCodecHandler<KeyDispatchCodec<K, V>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec instanceof KeyDispatchCodec<?, ?>;
    }

    public static KeyDispatchCodecHandler<?, ?> create() {
        return new KeyDispatchCodecHandler<>();
    }

    public static <K, V> Schema createSchema(KeyDispatchCodec<K, V> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return new KeyDispatchCodecHandler<K, V>().toSchema(codec, context, definitionContext);
    }

    @Override
    @SuppressWarnings("unchecked")
    public void field(ObjectSchema schema, KeyDispatchCodec<K, V> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        MapCodec<K> keyCodec = ((KeyDispatchCodecAccessor<K, V>)codec).getKeyCodec();
        String typeFieldName = Utils.getFieldNameForDispatch(MapCodecCodecHandler.actually(keyCodec), schema::required);

        if (context.debugMode) Codec2Schema.LOGGER.info("Starting dispatch: {}", typeFieldName);

        Optional<List<ValueStringPair<K>>> possibleValues = Utils.getPossibleValues(keyCodec);
        if (possibleValues.isPresent()) {
            List<String> enumValues = new ObjectArrayList<>();

            possibleValues.get().forEach(value -> {
                if (context.debugMode) Codec2Schema.LOGGER.info(value.str());
                if (value.value() != null) {
                    enumValues.add(value.str());
                    DataResult<MapDecoder<V>> decoder = (DataResult<MapDecoder<V>>)((KeyDispatchCodecAccessor<K, V>)codec).getDecoder().apply(value.value());
                    if (decoder.hasResultOrPartial()) {
                        if (decoder.getPartialOrThrow() instanceof MapCodec<V> mapCodec) {
                            schema.allOf(JsonUtils.schemaIfPropertyEquals(typeFieldName, value.str(), context.requestDefinition(mapCodec.codec())));
                        }
                        else {
                            throw new IllegalStateException(String.format("Map decoder was of type %s", decoder.getClass()));
                        }
                    }
                }
            });

            schema.property(typeFieldName, Schema.createString()
                    .enumValues(enumValues));
        }
        else {
            schema.property(typeFieldName, Schema.createEmpty());
        }

        if (context.debugMode) Codec2Schema.LOGGER.info("Finished dispatch: {}", typeFieldName);
    }
}
