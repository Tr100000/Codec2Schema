package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.github.tr100000.schema4j.util.SchemaUtil;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public final class TupleSchema extends AbstractSchema<TupleSchema, Collection<Object>> {
    private final List<Schema> items = new ObjectArrayList<>();
    private Schema additionalItems;
    private Schema contains;
    private Integer minLength;
    private Integer maxLength;
    private Boolean uniqueItems;

    @Override
    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", "array");
        if (!items.isEmpty()) json.add("items", SchemaUtil.schemaListToJson(items));
        if (additionalItems != null) json.add("additionalItems", additionalItems.toJson());
        if (contains != null) json.add("contains", contains.toJson());
        if (minLength != null) json.addProperty("minLength", minLength);
        if (maxLength != null) json.addProperty("maxLength", maxLength);
        if (uniqueItems != null) json.addProperty("uniqueItems", uniqueItems);
        writeCommonProperties(json);
        return json;
    }

    public TupleSchema withItems(Schema items) {
        this.items.add(items);
        return this;
    }

    public TupleSchema withItems(Schema... items) {
        this.items.addAll(Arrays.asList(items));
        return this;
    }

    public TupleSchema withItems(Collection<Schema> items) {
        this.items.addAll(items);
        return this;
    }

    public TupleSchema withAdditionalItems(Schema additionalItems) {
        this.additionalItems = additionalItems;
        return this;
    }

    public TupleSchema contains(Schema contains) {
        this.contains = contains;
        return this;
    }

    public TupleSchema withMinLength(int minLength) {
        this.minLength = minLength;
        return this;
    }

    public TupleSchema withMaxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
    }

    public TupleSchema withUniqueItems() {
        this.uniqueItems = true;
        return this;
    }

    @Override
    public TupleSchema self() {
        return this;
    }
}
