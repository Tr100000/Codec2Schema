package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public final class TrueSchema implements Schema {
    public static final TrueSchema INSTANCE = new TrueSchema();

    private TrueSchema() {}

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive(true);
    }
}
