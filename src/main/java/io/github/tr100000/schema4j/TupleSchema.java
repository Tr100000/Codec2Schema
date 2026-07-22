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
    private Integer minItems;
    private Integer maxItems;
    private Boolean uniqueItems;

    @Override
    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", "array");
        if (!items.isEmpty()) json.add("items", SchemaUtil.schemaListToJson(items));
        if (additionalItems != null) json.add("additionalItems", additionalItems.toJson());
        if (contains != null) json.add("contains", contains.toJson());
        if (minItems != null) json.addProperty("minItems", minItems);
        if (maxItems != null) json.addProperty("maxItems", maxItems);
        if (uniqueItems != null) json.addProperty("uniqueItems", uniqueItems);
        writeCommonProperties(json);
        return json;
    }

    public TupleSchema items(Schema items) {
        this.items.add(items);
        return this;
    }

    public TupleSchema items(Schema... items) {
        this.items.addAll(Arrays.asList(items));
        return this;
    }

    public TupleSchema items(Collection<Schema> items) {
        this.items.addAll(items);
        return this;
    }

    public TupleSchema additionalItems(Schema additionalItems) {
        this.additionalItems = additionalItems;
        return this;
    }

    public TupleSchema contains(Schema contains) {
        this.contains = contains;
        return this;
    }

    public TupleSchema minItems(int minItems) {
        this.minItems = minItems;
        return this;
    }

    public TupleSchema maxItems(int maxItems) {
        this.maxItems = maxItems;
        return this;
    }

    public TupleSchema uniqueItems() {
        this.uniqueItems = true;
        return this;
    }

    public TupleSchema uniqueItems(boolean uniqueItems) {
        this.uniqueItems = uniqueItems;
        return this;
    }

    @Override
    public TupleSchema self() {
        return this;
    }
}
