package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.github.tr100000.schema4j.util.SchemaUtil;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import java.util.List;
import java.util.Map;

public final class ObjectSchema extends AbstractSchema<ObjectSchema, Map<String, Object>> {
    private final Map<String, Schema> properties = new Object2ObjectArrayMap<>();
    private final Map<String, Schema> patternProperties = new Object2ObjectArrayMap<>();
    private Schema additionalProperties;
    private final List<String> required = new ObjectArrayList<>();
    private Schema propertyNames;
    private Integer minProperties;
    private Integer maxProperties;

    private final Map<String, List<String>> dependentRequired = new Object2ObjectArrayMap<>();
    private final Map<String, Schema> dependentSchemas = new Object2ObjectArrayMap<>();

    @Override
    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", "object");

        if (!properties.isEmpty()) json.add("properties", SchemaUtil.schemaMapToJson(properties));
        if (!patternProperties.isEmpty()) json.add("patternProperties", SchemaUtil.schemaMapToJson(patternProperties));
        if (additionalProperties != null) json.add("additionalProperties", additionalProperties.toJson());
        if (!required.isEmpty()) json.add("required", Schema4J.GSON.toJsonTree(required));
        if (propertyNames != null) json.add("propertyNames", propertyNames.toJson());
        if (minProperties != null) json.addProperty("minProperties", minProperties);
        if (maxProperties != null) json.addProperty("maxProperties", maxProperties);

        if (!dependentRequired.isEmpty()) json.add("dependentRequired", Schema4J.GSON.toJsonTree(dependentRequired));
        if (!dependentSchemas.isEmpty()) json.add("dependentSchemas", SchemaUtil.schemaMapToJson(dependentSchemas));

        writeCommonProperties(json);
        return json;
    }

    public ObjectSchema property(String key, Schema schema) {
        properties.put(key, schema);
        return this;
    }

    public ObjectSchema requiredProperty(String key, Schema schema) {
        properties.put(key, schema);
        required.add(key);
        return this;
    }

    public ObjectSchema required(String key) {
        required.add(key);
        return this;
    }

    public ObjectSchema patternProperty(String pattern, Schema schema) {
        patternProperties.put(pattern, schema);
        return this;
    }

    public ObjectSchema additionalProperties(Schema additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public ObjectSchema propertyNames(Schema propertyNames) {
        this.propertyNames = propertyNames;
        return this;
    }

    public ObjectSchema minProperties(Integer minProperties) {
        this.minProperties = minProperties;
        return this;
    }

    public ObjectSchema maxProperties(Integer maxProperties) {
        this.maxProperties = maxProperties;
        return this;
    }

    public ObjectSchema dependentRequired(String property, String... requiredProperties) {
        this.dependentRequired.computeIfAbsent(property, k -> new ObjectArrayList<>())
                .addAll(List.of(requiredProperties));
        return this;
    }

    public ObjectSchema dependentSchema(String property, Schema schema) {
        this.dependentSchemas.put(property, schema);
        return this;
    }

    @Override
    public ObjectSchema self() {
        return this;
    }
}
