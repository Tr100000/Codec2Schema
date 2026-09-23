package io.github.tr100000.codec2schema.impl;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.Schema;
import net.minecraft.core.registries.codec.RegistryFileCodec;

import java.util.Optional;

public class RegistryFileCodecHandler implements CodecHandler<RegistryFileCodec<?>> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof RegistryFileCodec<?>;
    }

    @Override
    public Schema toSchema(RegistryFileCodec<?> codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        if (codec.allowInline) {
            return Schema.createEmpty()
                    .anyOf(context.requestDefinition(codec.elementCodec))
                    .anyOf(RegistryFixedCodecHandler.requestDefinition(codec.registryKey, context));
        }
        else {
            return RegistryFixedCodecHandler.requestDefinition(codec.registryKey, context);
        }
    }

    @Override
    public Optional<String> getName(RegistryFileCodec<?> codec) {
        if (codec.allowInline) {
            return Optional.of("registry_file_inline:" + codec.registryKey.identifier());
        }
        else {
            return Optional.of("registry_file:" + codec.registryKey.identifier());
        }
    }
}
