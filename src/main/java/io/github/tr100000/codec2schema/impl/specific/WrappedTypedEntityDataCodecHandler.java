package io.github.tr100000.codec2schema.impl.specific;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.Schema;
import net.minecraft.nbt.TagParser;

/**
 * @see net.minecraft.world.item.component.TypedEntityData#codec
 */
public class WrappedTypedEntityDataCodecHandler implements CodecHandler<WrappedTypedEntityDataCodec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof WrappedTypedEntityDataCodec<?>;
    }

    @Override
    public Schema toSchema(WrappedTypedEntityDataCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return Schema.createObject()
                .anyOf(context.requestDefinition(TagParser.FLATTENED_CODEC))
                .anyOf(Schema.createObject()
                        .requiredProperty("id", context.requestDefinition(codec.typeCodec())));
    }
}
