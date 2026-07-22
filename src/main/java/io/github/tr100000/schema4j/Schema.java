package io.github.tr100000.schema4j;

import com.google.gson.JsonElement;

public interface Schema {
    JsonElement toJson();

    static EmptySchema createEmpty() {
        return new EmptySchema();
    }

    static ArraySchema createArray() {
        return new ArraySchema();
    }

    static BooleanSchema createBool() {
        return new BooleanSchema();
    }

    static NullSchema createNull() {
        return new NullSchema();
    }

    static NumberSchema createNumber() {
        return new NumberSchema();
    }

    static ObjectSchema createObject() {
        return new ObjectSchema();
    }

    static StringSchema createString() {
        return new StringSchema();
    }

    static TupleSchema tuple() {
        return new TupleSchema();
    }

    static RefSchema createRef(String ref) {
        return new RefSchema(ref);
    }

    static TrueSchema always() {
        return TrueSchema.INSTANCE;
    }

    static FalseSchema never() {
        return FalseSchema.INSTANCE;
    }
}
