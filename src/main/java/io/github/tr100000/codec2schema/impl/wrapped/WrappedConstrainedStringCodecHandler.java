package io.github.tr100000.codec2schema.impl.wrapped;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.CodecHandler;
import io.github.tr100000.codec2schema.api.SchemaContext;
import io.github.tr100000.schema4j.Schema;
import io.github.tr100000.schema4j.StringSchema;

public class WrappedConstrainedStringCodecHandler implements CodecHandler<WrappedConstrainedStringCodec> {
    public static boolean predicate(Codec<?> codec) {
        return codec instanceof WrappedConstrainedStringCodec;
    }

    @Override
    public Schema toSchema(WrappedConstrainedStringCodec codec, SchemaContext context, SchemaContext.DefinitionContext definitionContext) {
        StringSchema schema = Schema.createString()
                .maxLength(codec.maxLength());
        if (codec.minLength() > 0) schema.minLength(codec.minLength());
        return schema;
    }
}
