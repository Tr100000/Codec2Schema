package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.Collection;

public final class ArraySchema extends AbstractSchema<ArraySchema, Collection<Object>> {
    private Schema items;
    private Schema contains;
    private Integer minLength;
    private Integer maxLength;
    private Boolean uniqueItems;

    public ArraySchema withItems(Schema items) {
        this.items = items;
        return this;
    }

    public ArraySchema contains(Schema contains) {
        this.contains = contains;
        return this;
    }

    public ArraySchema withMinLength(int minLength) {
        this.minLength = minLength;
        return this;
    }

    public ArraySchema withMaxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
    }

    public ArraySchema withUniqueItems() {
        this.uniqueItems = true;
        return this;
    }

    @Override
    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", "array");
        if (items != null) json.add("items", items.toJson());
        if (contains != null) json.add("contains", contains.toJson());
        if (minLength != null) json.addProperty("minLength", minLength);
        if (maxLength != null) json.addProperty("maxLength", maxLength);
        if (uniqueItems != null) json.addProperty("uniqueItems", uniqueItems);
        writeCommonProperties(json);
        return json;
    }

    @Override
    public ArraySchema self() {
        return this;
    }
}
