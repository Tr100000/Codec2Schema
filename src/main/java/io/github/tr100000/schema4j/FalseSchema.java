package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public final class FalseSchema implements Schema {
    public static final FalseSchema INSTANCE = new FalseSchema();

    private FalseSchema() {}

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive(false);
    }
}
