package io.github.tr100000.codec2schema.api;

import io.github.tr100000.schema4j.Schema;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public interface SchemaModifier<T> {
    boolean shouldApplyTo(T codec, ModificationStage stage);

    Schema apply(T codec, Schema schema);

    enum ModificationStage {
        REQUEST,
        DEFINITION
    }
}
