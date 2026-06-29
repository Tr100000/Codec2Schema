package io.github.tr100000.codec2schema;

//? if >=1.21.11
import org.jspecify.annotations.NullMarked;

//? if >=1.21.11
@NullMarked
public class ClientDelegateClientImpl extends ClientDelegate {
    @Override
    public void registerHandlers() {
        Codec2Schema.registerHandlers(PluginSide.COMMON, PluginSide.CLIENT);
    }

    @Override
    public void generateSchemas() {
        Codec2Schema.generateSchemas(PluginSide.COMMON, PluginSide.CLIENT);
    }
}
