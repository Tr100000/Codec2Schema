package io.github.tr100000.codec2schema.impl.map;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.KeyDispatchCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.MapCodecHandler;
import io.github.tr100000.codec2schema.api.MapCodecHandlerRegistry;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.api.Utils;
import io.github.tr100000.codec2schema.api.codec.WrappedMapCodec;
import io.github.tr100000.codec2schema.mixin.RecordCodecBuilderAccessor;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;

import java.util.Objects;

public class MapCodecCodecHandler implements CodecHandler<MapCodec.MapCodecCodec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof MapCodec.MapCodecCodec<?>;
    }

    public static MapCodec<?> actually(MapCodec<?> codec) {
        if (codec instanceof WrappedMapCodec<?> wrappedMapCodec && !wrappedMapCodec.isUnitCodec()) {
            return actually(wrappedMapCodec.original());
        }
        return codec;
    }

    @Override
    public Schema toSchema(MapCodec.MapCodecCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return toSchema(codec.codec(), context, definitionContext);
    }

    public static Schema toSchema(MapCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        codec = actually(codec);
        if (codec instanceof WrappedRecordCodec<?> wrappedRecordCodec) {
            return recordCodecSchema(wrappedRecordCodec, context, definitionContext);
        }
        else if (codec instanceof KeyDispatchCodec<?, ?> keyDispatchCodec) {
            return KeyDispatchCodecHandler.createSchema(keyDispatchCodec, context, definitionContext);
        }
        else if (codec instanceof WrappedDispatchOptionalValueMapCodec<?,?> wrappedDispatchOptionalValueMapCodec) {
            return WrappedDispatchOptionalValueMapCodecHandler.createSchema(wrappedDispatchOptionalValueMapCodec, context, definitionContext);
        }
        else if (Utils.isRecursiveMapCodec(codec)) {
            Schema schema = context.createRef(definitionContext.definitionStack().get(1));
            context.cancel(definitionContext.name().orElseThrow());
            return schema;
        }
        else {
            MapCodecHandler<MapCodec<?>> handler = MapCodecHandlerRegistry.getHandlerOrThrow(codec);
            return handler.toSchema(codec, context, definitionContext);
        }
    }

    private static Schema recordCodecSchema(WrappedRecordCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        ObjectSchema schema = Schema.createObject();

        for (var field : codec.fields()) {
            handleField(schema, getFieldCodec(field), context, definitionContext);
        }

        return schema;
    }

    private static MapCodec<?> getFieldCodec(RecordCodecBuilder<?, ?> codecBuilder) {
        return actually((MapCodec<?>)((RecordCodecBuilderAccessor<?>)(Object)codecBuilder).getDecoder());
    }

    private static void handleField(ObjectSchema schema, MapCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        if (Objects.requireNonNull(codec) instanceof WrappedRecordCodec<?> wrappedRecordCodec) {
            schema.allOf(context.requestDefinition(wrappedRecordCodec.codec()));
        } else if (Utils.isRecursiveMapCodec(codec)) {
            schema.allOf(context.createRef(definitionContext.name().orElseThrow()));
        } else {
            MapCodecHandler<MapCodec<?>> handler = MapCodecHandlerRegistry.getHandlerOrThrow(codec);
            handler.field(schema, codec, context, definitionContext);
        }
    }
}
