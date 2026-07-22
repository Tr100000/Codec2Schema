package io.github.tr100000.codec2schema.api;

import com.mojang.serialization.Codec;
import io.github.tr100000.schema4j.Schema;

import java.util.Optional;

public interface CodecHandler<T extends Codec<?>> {
    Schema toSchema(T codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext);

    default Optional<String> getName(T codec) {
        return Optional.empty();
    }

    default boolean shouldInline(T codec) {
        return false;
    }
}
