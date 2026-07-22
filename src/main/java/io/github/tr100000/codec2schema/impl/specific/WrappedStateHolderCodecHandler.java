package io.github.tr100000.codec2schema.impl.specific;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.JsonUtils;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.codec2schema.api.Utils;
import io.github.tr100000.schema4j.ObjectSchema;
import io.github.tr100000.schema4j.Schema;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.Collection;
import java.util.List;

public class WrappedStateHolderCodecHandler implements CodecHandler<WrappedStateHolderCodec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof WrappedStateHolderCodec<?>;
    }

    @Override
    public Schema toSchema(WrappedStateHolderCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        ObjectSchema schema = Schema.createObject();
        List<String> enumArray = new ObjectArrayList<>();

        Utils.getPossibleValues(codec.dispatchedCodec()).orElseThrow().forEach(pair -> {
            StateHolder<?, ?> stateHolder = codec.toStateHolderFunction().apply(pair.value());
            enumArray.add(pair.str());
            if (!stateHolder.getProperties().isEmpty()) {
                schema.allOf(JsonUtils.schemaIfPropertyEquals("Name", pair.str(), getPropertiesCodec(stateHolder.getProperties(), context)));
            }
        });

        schema.property("Name", Schema.createEmpty()
                .anyOf(context.requestDefinition(Identifier.CODEC))
                .anyOf(Schema.createString().enumValues(enumArray)));

        return schema;
    }

    private Schema getPropertiesCodec(Collection<Property<?>> propertyCollection, SchemaContext context) {
        ObjectSchema schema = Schema.createObject();
        propertyCollection.forEach(property -> schema.property(property.getName(), context.requestDefinition(property.codec())));
        return schema;
    }
}
