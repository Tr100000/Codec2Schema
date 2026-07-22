package io.github.tr100000.codec2schema.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import io.github.tr100000.schema4j.Schema;
import org.jspecify.annotations.Nullable;

public final class JsonUtils {
    private JsonUtils() {}

    public static JsonObject getOrCreateObject(JsonObject json, String name) {
        if (json.has(name)) {
            return json.getAsJsonObject(name);
        }
        else {
            JsonObject newJson = new JsonObject();
            json.add(name, newJson);
            return newJson;
        }
    }

    public static JsonArray getOrCreateArray(JsonObject json, String name) {
        if (json.has(name)) {
            return json.getAsJsonArray(name);
        }
        else {
            JsonArray newJson = new JsonArray();
            json.add(name, newJson);
            return newJson;
        }
    }

    public static void addAllPropertiesFrom(JsonObject json, JsonObject other) {
        other.entrySet().forEach(entry -> json.add(entry.getKey(), entry.getValue()));
    }

    public static Schema schemaIfPropertyEquals(String propertyName, Object value, Schema thenSchema) {
        return schemaIfPropertyEquals(propertyName, value, thenSchema, null);
    }

    public static Schema schemaIfPropertyEquals(String propertyName, Object value, Schema thenSchema, @Nullable Schema elseSchema) {
        return Schema.createEmpty()
                .ifSchema(Schema.createObject()
                        .property(propertyName, Schema.createEmpty()
                                .constValue(value)))
                .thenSchema(thenSchema)
                .elseSchema(elseSchema);
    }

    public static void setProperty(JsonObject json, String property, @Nullable Object value) {
        switch (value) {
            case null -> json.add(property, JsonNull.INSTANCE);
            case String s -> json.addProperty(property, s);
            case Number n -> json.addProperty(property, n);
            case Boolean b -> json.addProperty(property, b);
            case Character c -> json.addProperty(property, c);
            default -> throw new IllegalArgumentException(value.getClass().toString());
        }
    }

    public static String toSchemaSafeString(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }
}
