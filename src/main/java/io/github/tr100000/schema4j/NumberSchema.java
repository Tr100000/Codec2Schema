package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class NumberSchema extends AbstractSchema<NumberSchema, Number> {
    private boolean integer = false;
    private Number multipleOf;
    private Number minimum;
    private Number exclusiveMinimum;
    private Number maximum;
    private Number exclusiveMaximum;

    @Override
    public JsonElement toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", integer ? "integer" : "number");
        if (multipleOf != null) json.addProperty("multipleOf", multipleOf);
        if (minimum != null) json.addProperty("minimum", minimum);
        if (exclusiveMinimum != null) json.addProperty("exclusiveMinimum", exclusiveMinimum);
        if (maximum != null) json.addProperty("maximum", maximum);
        if (exclusiveMaximum != null) json.addProperty("exclusiveMaximum", exclusiveMaximum);
        writeCommonProperties(json);
        return json;
    }

    public NumberSchema asInteger() {
        this.integer = true;
        return this;
    }

    public NumberSchema integer(boolean integer) {
        this.integer = integer;
        return this;
    }

    public NumberSchema multipleOf(Number multipleOf) {
        this.multipleOf = multipleOf;
        return this;
    }

    public NumberSchema minimum(Number minimum) {
        this.minimum = minimum;
        return this;
    }

    public NumberSchema exclusiveMinimum(Number exclusiveMinimum) {
        this.exclusiveMinimum = exclusiveMinimum;
        return this;
    }

    public NumberSchema maximum(Number maximum) {
        this.maximum = maximum;
        return this;
    }

    public NumberSchema exclusiveMaximum(Number exclusiveMaximum) {
        this.exclusiveMaximum = exclusiveMaximum;
        return this;
    }

    @Override
    public NumberSchema self() {
        return this;
    }
}
