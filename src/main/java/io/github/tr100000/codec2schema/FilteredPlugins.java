package io.github.tr100000.codec2schema;

import org.jetbrains.annotations.ApiStatus;

import java.util.List;

@ApiStatus.Internal
public record FilteredPlugins(List<ExportContext> pluginsToRun, List<ExportContext> disabledPlugins) {}
