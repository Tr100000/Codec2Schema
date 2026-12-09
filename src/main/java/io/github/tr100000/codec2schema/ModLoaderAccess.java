package io.github.tr100000.codec2schema;

import java.nio.file.Path;

public sealed interface ModLoaderAccess
    permits
        //? if fabric
        FabricLoaderAccess
        //? if neoforge
        //NeoforgeLoaderAccess
{
    ModLoaderAccess INSTANCE =
        /*? if fabric{*/new FabricLoaderAccess();
        /*?} elif neoforge *///new NeoforgeLoaderAccess();

    boolean isClient();
    boolean isServer();

    boolean isDevEnvironment();
    boolean isModLoaded(String id);
    String getModVersion(String id);
    Path getGameDir();

    FilteredPlugins getFilteredPlugins(PluginSide... side);
}
