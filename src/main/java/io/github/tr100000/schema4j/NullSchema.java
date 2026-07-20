package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class NullSchema implements Schema {
    @Override
    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", "null");
        return json;
    }
}
