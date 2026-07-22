package io.github.tr100000.codec2schema.api;

import com.mojang.serialization.MapCodec;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;

public interface MapCodecHandler<T extends MapCodec<?>> {
    default Schema toSchema(T codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        ObjectSchema schema = Schema.createObject();
        field(schema, codec, context, definitionContext);
        return schema;
    }

    void field(ObjectSchema schema, T codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext);
}
