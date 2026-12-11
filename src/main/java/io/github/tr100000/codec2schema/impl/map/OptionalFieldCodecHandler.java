package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.OptionalFieldCodec;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.mixin.OptionalFieldCodecAccessor;
import io.github.tr100000.schema4j.AbstractSchema;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;

public class OptionalFieldCodecHandler implements MapCodecHandler<MapCodec<?>> {
    public static boolean predicate(MapCodec<?> codec) {
        return codec instanceof OptionalFieldCodec<?> || codec instanceof WrappedDefaultedOptionalFieldMapCodec<?>;
    }

    @Override
    @SuppressWarnings("unchecked")
    public void field(ObjectSchema schema, MapCodec<?> c, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        String name;
        Schema fieldSchema;
        switch (c) {
            case WrappedDefaultedOptionalFieldMapCodec<?> codec -> {
                name = codec.getName();
                fieldSchema = context.requestDefinition(codec.getElementCodec());

                AbstractSchema<?, ?> definitionSchema = null;
                if (fieldSchema instanceof AbstractSchema<?, ?> abstractSchema) {
                    definitionSchema = abstractSchema;
                }
                else if (context.getDefinitionSchema(codec.getElementCodec()).orElse(null) instanceof AbstractSchema<?, ?> abstractSchema) {
                    definitionSchema = abstractSchema;
                }

                if (definitionSchema != null)
                    ((Codec<Object>)codec.getElementCodec()).encodeStart(JsonOps.INSTANCE, codec.defaultValue()).ifSuccess(definitionSchema::defaultValue);
            }
            case OptionalFieldCodec<?> codec -> {
                OptionalFieldCodecAccessor<?> accessor = (OptionalFieldCodecAccessor<?>)codec;
                name = accessor.getName();
                fieldSchema = context.requestDefinition(accessor.getElementCodec());
            }
            default -> throw new IllegalStateException();
        }
        schema.property(name, fieldSchema);
    }
}
