//? if fabric {
package io.github.tr100000.codec2schema;

import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.ApiStatus;

import java.nio.file.Path;
import java.util.List;

@ApiStatus.Internal
public final class FabricLoaderAccess implements ModLoaderAccess {
    private final FabricLoader loader = FabricLoader.getInstance();

    @Override
    public boolean isClient() {
        return loader.getEnvironmentType() == EnvType.CLIENT;
    }

    @Override
    public boolean isServer() {
        return loader.getEnvironmentType() == EnvType.SERVER;
    }

    @Override
    public boolean isDevEnvironment() {
        return loader.isDevelopmentEnvironment();
    }

    @Override
    public boolean isModLoaded(String id) {
        return loader.isModLoaded(id);
    }

    @Override
    public String getModVersion(String id) {
        return loader.getModContainer(id).orElseThrow().getMetadata().getVersion().getFriendlyString();
    }

    @Override
    public Path getGameDir() {
        return loader.getGameDir();
    }

    @Override
    public FilteredPlugins getFilteredPlugins(PluginSide... sides) {
        List<ExportContext> plugins = new ObjectArrayList<>();
        List<ExportContext> pluginsToDisable = new ObjectArrayList<>();
        for (PluginSide side : sides) {
            for (var container : loader.getEntrypointContainers(side.getEntrypointKey(), Codec2SchemaPlugin.class)) {
                if (shouldRunPlugin(container, side)) {
                    plugins.add(new ExportContext(container.getEntrypoint(), container.getProvider(), side));
                }
                else {
                    pluginsToDisable.add(new ExportContext(container.getEntrypoint(), container.getProvider(), side));
                }
            }
        }
        return new FilteredPlugins(plugins, pluginsToDisable);
    }

    private boolean shouldRunPlugin(EntrypointContainer<Codec2SchemaPlugin> container, PluginSide side) {
        return container.getEntrypoint().shouldRun() && Codec2SchemaConfig.INSTANCE.shouldRunPlugin(getPluginId(container.getEntrypoint(), container.getProvider(), side), side);
    }

    private Identifier getPluginId(Codec2SchemaPlugin plugin, ModContainer modContainer, PluginSide side) {
        return Codec2Schema.getPluginId(plugin, modContainer.getMetadata().getId(), side);
    }
}
//?}
