package io.github.tr100000.schema4j;

import com.google.gson.JsonObject;

import java.util.Objects;

public final class RefSchema implements Schema {
    private final String ref;

    public RefSchema(String ref) {
        this.ref = Objects.requireNonNull(ref);
    }

    @Override
    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("$ref", "#/definitions/" + ref);
        return json;
    }
}
