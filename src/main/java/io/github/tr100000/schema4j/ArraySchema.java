package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.Collection;

public final class ArraySchema extends AbstractSchema<ArraySchema, Collection<Object>> {
    private Schema items;
    private Schema contains;
    private Integer minItems;
    private Integer maxItems;
    private Boolean uniqueItems;

    public ArraySchema items(Schema items) {
        this.items = items;
        return this;
    }

    public ArraySchema contains(Schema contains) {
        this.contains = contains;
        return this;
    }

    public ArraySchema minItems(int minItems) {
        this.minItems = minItems;
        return this;
    }

    public ArraySchema maxItems(int maxItems) {
        this.maxItems = maxItems;
        return this;
    }

    public ArraySchema uniqueItems() {
        this.uniqueItems = true;
        return this;
    }

    public ArraySchema uniqueItems(boolean uniqueItems) {
        this.uniqueItems = uniqueItems;
        return this;
    }

    @Override
    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", "array");
        if (items != null) json.add("items", items.toJson());
        if (contains != null) json.add("contains", contains.toJson());
        if (minItems != null) json.addProperty("minItems", minItems);
        if (maxItems != null) json.addProperty("maxItems", maxItems);
        if (uniqueItems != null) json.addProperty("uniqueItems", uniqueItems);
        writeCommonProperties(json);
        return json;
    }

    @Override
    public ArraySchema self() {
        return this;
    }
}
