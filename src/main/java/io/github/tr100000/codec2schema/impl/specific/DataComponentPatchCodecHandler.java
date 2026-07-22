package io.github.tr100000.codec2schema.impl.specific;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.Codec2Schema;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class DataComponentPatchCodecHandler implements CodecHandler<Codec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec == DataComponentPatch.CODEC;
    }

    @Override
    public Schema toSchema(Codec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        ObjectSchema schema = Schema.createObject();

        for (DataComponentType<?> type : BuiltInRegistries.DATA_COMPONENT_TYPE) {
            if (type.isTransient()) continue;

            Identifier id = BuiltInRegistries.DATA_COMPONENT_TYPE.getKey(type);
            assert id != null;
            if (context.debugMode) Codec2Schema.LOGGER.info(id.toString());
            schema.property(id.toString(), context.requestDefinition(type.codecOrThrow()));
            schema.property("!" + id, Schema.createObject());
        }

        return schema;
    }
}
