package io.github.tr100000.codec2schema.api;

import io.github.tr100000.codec2schema.PluginSide;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Only needed for NeoForge support
 * Use fabric.mod.json entrypoints for Fabric
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Codec2SchemaEntrypoint {
    PluginSide value() default PluginSide.COMMON;
}
