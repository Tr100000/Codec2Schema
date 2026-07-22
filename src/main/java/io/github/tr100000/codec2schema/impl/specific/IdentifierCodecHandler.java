package io.github.tr100000.codec2schema.impl.specific;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.Schema;
import net.minecraft.resources.Identifier;

import java.util.Optional;

public class IdentifierCodecHandler implements CodecHandler<Codec<?>> {
    public static final String PATTERN = "([_\\-a-z0-9.]+:)?[_\\-a-z0-9/.]+";

    public static boolean predicate(Codec<?> codec) {
        return codec == Identifier.CODEC;
    }

    @Override
    public Schema toSchema(Codec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        return Schema.createString()
                .pattern(PATTERN);
    }

    @Override
    public Optional<String> getName(Codec<?> codec) {
        return Optional.of("identifier");
    }
}
