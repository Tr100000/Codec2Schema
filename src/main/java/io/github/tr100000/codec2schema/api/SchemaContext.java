package io.github.tr100000.codec2schema.api;

import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.Codec2Schema;
import io.github.tr100000.codec2schema.Codec2SchemaConfig;
import io.github.tr100000.schema4j.Schema;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import org.jspecify.annotations.Nullable;

import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

public class SchemaContext {
    private final Map<String, DefinitionEntry> definitions = new Object2ObjectArrayMap<>();
    private final LinkedList<String> definitionStack = new LinkedList<>();

    public boolean debugMode;
    public boolean allowInline;

    public SchemaContext() {
        debugMode = Codec2SchemaConfig.INSTANCE.defaultDebugMode();
        allowInline = Codec2SchemaConfig.INSTANCE.defaultAllowInline();
    }

    public void addDefinition(String name, @Nullable Codec<?> codec, Schema schema) {
        Objects.requireNonNull(name, "name is null");
        Objects.requireNonNull(schema, "schema is null");
        definitions.put(name, new FinishedDefinitionEntry(codec, schema));
    }

    public Schema requestDefinition(String name, Supplier<Schema> definitionFactory) {
        if (!definitions.containsKey(name)) {
            addDefinition(name, null, definitionFactory.get());
        }
        return createRef(name);
    }

    public Schema requestDefinition(Codec<?> codec) {
        Objects.requireNonNull(codec, "codec is null");
        Optional<Map.Entry<String, DefinitionEntry>> entry = definitions.entrySet().stream()
                .filter(e -> codec.equals(e.getValue().codec()))
                .findAny();

        CodecHandler<Codec<?>> handler = CodecHandlerRegistry.getHandlerOrThrow(codec);

        if (allowInline && handler.shouldInline(codec)) {
            Schema schema = handler.toSchema(codec, this, new DefinitionContext(Optional.empty(), definitionStack));
//            if (debugMode) {
//                json.addProperty("_debug", codec.toString());
//                json.addProperty("_handler", handler.getClass().toString());
//            }
            return CodecHandlerRegistry.applyModifiers(codec, schema, SchemaModifier.ModificationStage.REQUEST);
        }

        if (entry.isEmpty()) {
            String name = getUniqueDefinition(JsonUtils.toSchemaSafeString(handler.getName(codec).orElse("def")));
            definitions.put(name, new IncompleteDefinitionEntry(codec));
            definitionStack.push(name);
            if (debugMode) Codec2Schema.LOGGER.info(codec.toString());
            Schema schema = handler.toSchema(codec, this, new DefinitionContext(Optional.of(name), definitionStack));
            definitionStack.pop();
//            if (debugMode) {
//                json.addProperty("_debug", codec.toString());
//                json.addProperty("_handler", handler.getClass().toString());
//            }
            schema = CodecHandlerRegistry.applyModifiers(codec, schema, SchemaModifier.ModificationStage.REQUEST);
            addDefinition(name, codec, schema);
            return createRef(name);
        }
        else {
            return createRef(entry.get().getKey());
        }
    }

    public Optional<Schema> getDefinitionSchema(Codec<?> codec) {
        return definitions.values().stream()
                .filter(x -> codec.equals(x.codec()))
                .filter(FinishedDefinitionEntry.class::isInstance)
                .map(x -> ((FinishedDefinitionEntry)x).schema)
                .findAny();
    }

    public Optional<String> tryGetDefinitionName(Codec<?> codec) {
        return definitions.entrySet().stream()
                .filter(e -> codec.equals(e.getValue().codec()))
                .map(Map.Entry::getKey)
                .findAny();
    }

    public Schema createRef(String name) {
        if (name.isBlank()) throw new IllegalArgumentException("Name must not be blank!");
        return Schema.createRef(name);
    }

    public void cancel(String name) {
        if (definitions.get(name) instanceof IncompleteDefinitionEntry) {
            definitions.remove(name);
        }
        else {
            throw new IllegalStateException("Definition " + name + " cannot be cancelled");
        }
    }

    private String getUniqueDefinition(String name) {
        if (name.isBlank()) throw new IllegalArgumentException("Name must not be blank!");
        int n = 1;
        String finalName = name;
        while (definitions.containsKey(finalName)) {
            finalName = name + "_" + n++;
        }
        return finalName;
    }

    public void addDefinitions(JsonObject json) {
        if (definitions.isEmpty()) return;

        JsonObject definitionsObject = new JsonObject();
        definitions.forEach((name, definition) -> {
            if (definition instanceof FinishedDefinitionEntry(Codec<?> codec, Schema entrySchema)) {
                if (codec != null) {
                    entrySchema = CodecHandlerRegistry.applyModifiers(codec, entrySchema, SchemaModifier.ModificationStage.DEFINITION);
                }
                definitionsObject.add(name, entrySchema.toJson());
            }
            else {
                throw new IllegalStateException(String.format("Definition %s was never completed! This should never happen!", name));
            }
        });
        json.add("definitions", definitionsObject);
    }

    interface DefinitionEntry {
        Codec<?> codec();
    }

    record IncompleteDefinitionEntry(Codec<?> codec) implements DefinitionEntry {}
    record FinishedDefinitionEntry(@Nullable Codec<?> codec, Schema schema) implements DefinitionEntry {}

    public record DefinitionContext(Optional<String> name, LinkedList<String> definitionStack) {}
}
