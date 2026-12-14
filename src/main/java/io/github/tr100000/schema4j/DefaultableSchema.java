package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;

public interface DefaultableSchema<T> extends Schema {
    T defaultValue(JsonElement value);
}
