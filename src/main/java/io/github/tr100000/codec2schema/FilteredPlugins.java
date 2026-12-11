package io.github.tr100000.codec2schema;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.ApiStatus;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@ApiStatus.Internal
public record FilteredPlugins(List<ExportContext> pluginsToRun, List<ExportContext> disabledPlugins) {
    public FilteredPlugins(List<ExportContext> pluginsToRun, List<ExportContext> disabledPlugins) {
        Set<Identifier> uniquePluginIds = new HashSet<>();
        List<ExportContext> deduplicatedPlugins = new ObjectArrayList<>();

        for (ExportContext plugin : pluginsToRun) {
            Identifier id = plugin.getPluginId();
            if (uniquePluginIds.add(id)) {
                deduplicatedPlugins.add(plugin);
            }
            else {
                Codec2Schema.LOGGER.warn("Duplicate plugin id found: {}", id);
            }
        }

        this.pluginsToRun = deduplicatedPlugins;
        this.disabledPlugins = disabledPlugins;
    }
}
