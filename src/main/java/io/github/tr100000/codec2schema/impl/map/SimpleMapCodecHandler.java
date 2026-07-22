package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.SimpleMapCodec;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;

public class SimpleMapCodecHandler<K, V> implements MapCodecHandler<SimpleMapCodec<K, V>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec instanceof SimpleMapCodec<?, ?>;
    }

    public static SimpleMapCodecHandler<?, ?> create() {
        return new SimpleMapCodecHandler<>();
    }

    @Override
    public Schema toSchema(SimpleMapCodec<K, V> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return Schema.createObject()
                .propertyNames(context.requestDefinition(codec.keyCodec()))
                .additionalProperties(context.requestDefinition(codec.elementCodec()));
    }

    @Override
    public void field(ObjectSchema schema, SimpleMapCodec<K, V> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        throw new IllegalStateException();
    }
}
