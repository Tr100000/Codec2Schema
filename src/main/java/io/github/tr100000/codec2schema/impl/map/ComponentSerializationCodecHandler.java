package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.MapCodec;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;
import net.minecraft.network.chat.ComponentSerialization;

public class ComponentSerializationCodecHandler implements MapCodecHandler<MapCodec<?>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec instanceof ComponentSerialization.FuzzyCodec<?> || codec instanceof ComponentSerialization.StrictEither<?>;
    }

    @Override
    public void field(ObjectSchema schema, MapCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        switch (codec) {
            case ComponentSerialization.FuzzyCodec<?> fuzzyCodec ->
                fuzzyCodecSchema(schema, fuzzyCodec, context);
            case ComponentSerialization.StrictEither<?> strictEither ->
                strictEitherSchema(schema, strictEither, context);
            default -> throw new IllegalArgumentException(); // this will never happen
        }
    }

    private void fuzzyCodecSchema(ObjectSchema schema, ComponentSerialization.FuzzyCodec<?> codec, SchemaContext context) {
        codec.codecs.forEach(c -> schema.anyOf(context.requestDefinition(c.codec())));
    }

    private void strictEitherSchema(ObjectSchema schema, ComponentSerialization.StrictEither<?> codec, SchemaContext context) {
        schema.allOf(Schema.createEmpty()
                .ifSchema(Schema.createObject()
                        .property(codec.typeFieldName, Schema.createEmpty()))
                .thenSchema(context.requestDefinition(codec.typed.codec()))
                .elseSchema(context.requestDefinition(codec.fuzzy.codec())));
    }
}
