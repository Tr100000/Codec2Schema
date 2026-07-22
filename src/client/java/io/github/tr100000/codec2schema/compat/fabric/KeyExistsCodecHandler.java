//? if fapi: >0 && fabric_model_loading_api {
package io.github.tr100000.codec2schema.compat.fabric;

import com.mojang.serialization.MapCodec;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.mixin.client.compat.fabric.CustomUnbakedBlockStateModelRegistryAccessor;
import io.github.tr100000.schema4j.AbstractSchema;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;
import org.jspecify.annotations.NullMarked;

// This is only used once
@NullMarked
public class KeyExistsCodecHandler implements MapCodecHandler<MapCodec<?>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec == CustomUnbakedBlockStateModelRegistryAccessor.getVariantMapCodec();
    }

    @Override
    public Schema toSchema(MapCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        AbstractSchema<?, ?> schema = Schema.createEmpty();

        schema.ifSchema(Schema.createObject()
                .property(CustomUnbakedBlockStateModelRegistryAccessor.getTypeKey(), Schema.createEmpty()));
        schema.thenSchema(context.requestDefinition(CustomUnbakedBlockStateModelRegistryAccessor.getCustomModelMapCodec().codec()));
        schema.elseSchema(context.requestDefinition(CustomUnbakedBlockStateModelRegistryAccessor.getSimpleModelMapCodec().codec()));

        return schema;
    }

    @Override
    public void field(ObjectSchema schema, MapCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        schema.allOf(toSchema(codec, context, definitionContext));
    }
}
//?}
