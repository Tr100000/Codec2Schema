package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.Arrays;

public final class StringSchema extends AbstractSchema<StringSchema, String> {
    private Integer minLength;
    private Integer maxLength;
    private String pattern;

    @Override
    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", "string");
        if (minLength != null) json.addProperty("minLength", minLength);
        if (maxLength != null) json.addProperty("maxLength", maxLength);
        if (pattern != null) json.addProperty("pattern", pattern);
        writeCommonProperties(json);
        return json;
    }

    public StringSchema minLength(int minLength) {
        this.minLength = minLength;
        return this;
    }

    public StringSchema maxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
    }

    public StringSchema pattern(String pattern) {
        this.pattern = pattern;
        return this;
    }

    @SafeVarargs
    public final <E extends Enum<E>> StringSchema enumValues(E... values) {
        return enumValues(Arrays.stream(values).map(Enum::name).toArray(String[]::new));
    }

    @Override
    public StringSchema self() {
        return this;
    }
}
