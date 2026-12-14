package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.github.tr100000.schema4j.util.SchemaUtil;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import java.util.List;
import java.util.Map;

public abstract class AbstractSchema<S extends AbstractSchema<S, V>, V> implements DefaultableSchema<S> {
    private List<V> enumValues;
    private V constValue;
    private JsonElement defaultValue;

    private Schema ifSchema;
    private Schema thenSchema;
    private Schema elseSchema;
    private final List<Schema> allOf = new ObjectArrayList<>();
    private final List<Schema> anyOf = new ObjectArrayList<>();
    private final List<Schema> oneOf = new ObjectArrayList<>();
    private Schema not;

    private final Map<String, Schema> definitions = new Object2ObjectArrayMap<>();

    protected abstract S self();

    @SafeVarargs
    public final S enumValues(V... values) {
        this.enumValues = List.of(values);
        return self();
    }

    public S enumValues(List<V> values) {
        this.enumValues = values;
        return self();
    }

    public S constValue(V value) {
        this.constValue = value;
        return self();
    }

    public S defaultValue(JsonElement value) {
        this.defaultValue = value;
        return self();
    }

    public S ifSchema(Schema ifSchema) {
        this.ifSchema = ifSchema;
        return self();
    }

    public S thenSchema(Schema thenSchema) {
        this.thenSchema = thenSchema;
        return self();
    }

    public S elseSchema(Schema elseSchema) {
        this.elseSchema = elseSchema;
        return self();
    }

    public S allOf(Schema... schemas) {
        this.allOf.addAll(List.of(schemas));
        return self();
    }

    public S anyOf(Schema... schemas) {
        this.anyOf.addAll(List.of(schemas));
        return self();
    }

    public S oneOf(Schema... schemas) {
        this.oneOf.addAll(List.of(schemas));
        return self();
    }

    public S not(Schema schema) {
        this.not = schema;
        return self();
    }

    public S definition(String name, Schema schema) {
        this.definitions.put(name, schema);
        return self();
    }

    protected void writeCommonProperties(JsonObject json) {
        if (enumValues != null) json.add("enum", Schema4J.GSON.toJsonTree(enumValues));
        if (constValue != null) json.add("const", Schema4J.GSON.toJsonTree(constValue));
        if (defaultValue != null) json.add("default", defaultValue);
        if (ifSchema != null) json.add("if", ifSchema.toJson());
        if (thenSchema != null) json.add("then", thenSchema.toJson());
        if (elseSchema != null) json.add("else", elseSchema.toJson());
        if (!allOf.isEmpty()) json.add("allOf", SchemaUtil.schemaListToJson(allOf));
        if (!anyOf.isEmpty()) json.add("anyOf", SchemaUtil.schemaListToJson(anyOf));
        if (!oneOf.isEmpty()) json.add("oneOf", SchemaUtil.schemaListToJson(oneOf));
        if (not != null) json.add("not", not.toJson());
        if (!definitions.isEmpty()) json.add("definitions", SchemaUtil.schemaMapToJson(definitions));
    }
}
