package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.mixin.HolderSetCodecAccessor;
import io.github.tr100000.schema4j.Schema;
import net.minecraft.core.registries.codec.HolderSetCodec;

//?if <26.3
//import io.github.tr100000.codec2schema.impl.specific.IdentifierCodecHandler;

public record HolderSetCodecHandler(HolderSetCodec<?> codec) implements CodecHandler<HolderSetCodec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof HolderSetCodec<?>;
    }

    @Override
    public Schema toSchema(HolderSetCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        //? if >=26.3 {
        return context.requestDefinition(((HolderSetCodecAccessor<?>)codec).getTagKeyOrValuesCodec());
        //? } else {
        /*Schema entrySchema = context.requestDefinition(((HolderSetCodecAccessor<?>)codec).getElementCodec());

        return Schema.createObject()
                .anyOf(Schema.createString()
                        .pattern("#" + IdentifierCodecHandler.PATTERN))
                .anyOf(entrySchema)
                .anyOf(Schema.createArray()
                        .items(entrySchema));
        *///? }
    }
}
