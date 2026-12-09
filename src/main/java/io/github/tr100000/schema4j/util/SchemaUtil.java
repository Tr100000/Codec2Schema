package io.github.tr100000.schema4j.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import io.github.tr100000.schema4j.Schema;

import java.util.Collection;
import java.util.Map;

public final class SchemaUtil {
    private SchemaUtil() {}

    public static JsonArray schemaListToJson(Collection<Schema> schemas) {
        JsonArray arr = new JsonArray(schemas.size());
        schemas.forEach(item -> arr.add(item.toJson()));
        return arr;
    }

    public static JsonObject schemaMapToJson(Map<String, Schema> schemaMap) {
        JsonObject json = new JsonObject();
        schemaMap.forEach((key, schema) -> json.add(key, schema.toJson()));
        return json;
    }

    public static Schema fromJsonObject(JsonObject json) {
        return () -> json;
    }
}
