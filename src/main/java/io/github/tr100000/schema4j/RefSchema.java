package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.Objects;

public final class RefSchema implements DefaultableSchema<RefSchema> {
    private final String ref;

    private JsonElement defaultValue;

    public RefSchema(String ref) {
        this.ref = Objects.requireNonNull(ref);
    }

    public RefSchema defaultValue(JsonElement value) {
        this.defaultValue = value;
        return this;
    }

    @Override
    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("$ref", "#/definitions/" + ref);
        if (defaultValue != null) json.add("default", defaultValue);
        return json;
    }
}
