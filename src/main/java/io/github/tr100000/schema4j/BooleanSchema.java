package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class BooleanSchema extends AbstractSchema<BooleanSchema, Boolean> {
    @Override
    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", "boolean");
        writeCommonProperties(json);
        return json;
    }

    @Override
    public BooleanSchema self() {
        return this;
    }
}
