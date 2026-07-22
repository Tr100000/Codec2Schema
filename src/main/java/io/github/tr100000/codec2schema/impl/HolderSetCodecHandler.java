package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.impl.specific.IdentifierCodecHandler;
import io.github.tr100000.codec2schema.mixin.HolderSetCodecAccessor;
import io.github.tr100000.schema4j.Schema;
import net.minecraft.resources.HolderSetCodec;

public record HolderSetCodecHandler(HolderSetCodec<?> codec) implements CodecHandler<HolderSetCodec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof HolderSetCodec<?>;
    }

    @Override
    public Schema toSchema(HolderSetCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        //? if minecraft: <=26.2 {
        Schema entrySchema = context.requestDefinition(((HolderSetCodecAccessor<?>)codec).getElementCodec());

        return Schema.createObject()
                .anyOf(Schema.createString()
                        .pattern("#" + IdentifierCodecHandler.PATTERN))
                .anyOf(entrySchema)
                .anyOf(Schema.createArray()
                        .items(entrySchema));
        //? } else {
        /*return context.requestDefinition(((HolderSetCodecAccessor<?>)codec).getTagKeyOrValuesCodec());
        *///? }
    }
}
