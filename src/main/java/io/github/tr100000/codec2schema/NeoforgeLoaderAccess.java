//? if neoforge {
/*package io.github.tr100000.codec2schema;

import io.github.tr100000.codec2schema.api.Codec2SchemaEntrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModFileInfo;
import net.neoforged.neoforgespi.language.ModFileScanData;
import org.jetbrains.annotations.ApiStatus;

import java.lang.reflect.Type;
import java.nio.file.Path;
import java.util.List;

@ApiStatus.Internal
public final class NeoforgeLoaderAccess implements ModLoaderAccess {
    private final net.neoforged.api.distmarker.Dist dist =
            /^? if >=1.21.9 {^/net.neoforged.fml.loading.FMLEnvironment.getDist();
            /^?} else^///net.neoforged.fml.loading.FMLEnvironment.dist;
    private final net.neoforged.fml.loading.LoadingModList mods =
            /^? if >=1.21.9 {^/net.neoforged.fml.loading.FMLLoader.getCurrent().getLoadingModList();
            /^?} else^///net.neoforged.fml.loading.FMLLoader.getLoadingModList();
    private final Path gameDir =
            /^? if >=1.21.9 {^/net.neoforged.fml.loading.FMLLoader.getCurrent().getGameDir();
            /^?} else^///net.neoforged.fml.loading.FMLLoader.getGamePath();


    @Override
    public boolean isClient() {
        return dist.isClient();
    }

    @Override
    public boolean isServer() {
        return dist.isDedicatedServer();
    }

    @Override
    public boolean isModLoaded(String id) {
        return mods.getModFileById(id) != null;
    }

    @Override
    public String getModVersion(String id) {
        return mods.getModFileById(id).versionString();
    }

    @Override
    public Path getGameDir() {
        return gameDir;
    }

    @Override
    public List<ExportContext> getFilteredPlugins(PluginSide... sides) {
        List<ExportContext> plugins = new ObjectArrayList<>();
        Type entrypointType = Codec2SchemaEntrypoint.class;
        for (ModFileScanData data : ModList.get().getAllScanData()) {
            for (ModFileScanData.AnnotationData annotationData : data.getAnnotations()) {
                try {
                    if (entrypointType.equals(annotationData.annotationType())) {
                        Class<?> memberClass = Class.forName(annotationData.memberName());
                        if (Codec2SchemaPlugin.class.isAssignableFrom(memberClass)) {
                            Class<? extends Codec2SchemaPlugin> pluginClass = memberClass.asSubclass(Codec2SchemaPlugin.class);
                            Codec2SchemaPlugin plugin = pluginClass.getConstructor().newInstance();

                            IModFileInfo mod = data.getIModInfoData().getFirst();
                            String modId = mod.getMods().getFirst().getModId();
                            String modVersion = mod.versionString();

                            plugins.add(new ExportContext(plugin, modId, modVersion, null));
                        }
                        else {
                            Codec2Schema.LOGGER.error("Codec2SchemaEntrypoint {} doesn't implement Codec2SchemaPlugin", annotationData.memberName());
                        }
                    }
                }
                catch (Exception e) {
                    Codec2Schema.LOGGER.error("Error while constructing entrypoint:", e);
                }
            }
        }

        return plugins;
    }
}
*///?}
