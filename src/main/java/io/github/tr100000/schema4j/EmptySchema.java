package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class EmptySchema extends AbstractSchema<EmptySchema, Object> {
    @Override
    public EmptySchema self() {
        return this;
    }

    @Override
    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        writeCommonProperties(json);
        return json;
    }
}
