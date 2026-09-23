package io.github.tr100000.schema4j;

import com.google.gson.Gson;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class Schema4J {
    private Schema4J() {}

    public static final Gson GSON = new Gson();
}
