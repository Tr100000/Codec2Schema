package io.github.tr100000.codec2schema;

import com.mojang.serialization.Codec;
import io.github.tr100000.codec2schema.api.Codec2SchemaEntrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import io.github.tr100000.codec2schema.api.SchemaExporter;
import net.minecraft.client.PeriodicNotificationManager;
import net.minecraft.client.gui.font.FontManager;
import net.minecraft.client.renderer.PostChainConfig;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelDispatcher;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.texture.atlas.SpriteSources;
import net.minecraft.client.resources.WaypointStyle;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import org.jspecify.annotations.NullMarked;

@NullMarked
//? if fabric
@dev.kikugie.fletching_table.fabric.Entrypoint("codec2schema:client")
@Codec2SchemaEntrypoint(PluginSide.CLIENT)
public class Codec2SchemaClientPlugin implements Codec2SchemaPlugin {
    @Override
    public void generateSchemas(SchemaExporter exporter) {
        // https://minecraft.wiki/w/Resource_pack#Directory_structure
        exportResourceCodec(exporter, SpriteSources.FILE_CODEC, "atlases");
        //~ if <=1.21.11 BlockStateModelDispatcher -> BlockModelDefinition
        exportResourceCodec(exporter, BlockStateModelDispatcher.CODEC, "blockstates");
        exportResourceCodec(exporter, EquipmentClientInfo.CODEC, "equipment");
        exportResourceCodec(exporter, FontManager.FontDefinitionFile.CODEC, "font");
        exportResourceCodec(exporter, ClientItem.CODEC, "items");
//        exportResourceCodec(exporter, , "lang");
//        exportResourceCodec(exporter, , "models");
//        exportResourceCodec(exporter, , "particles");
        exportResourceCodec(exporter, PostChainConfig.CODEC, "post_effect");
        exportResourceCodec(exporter, WaypointStyle.CODEC, "waypoint_style");
        exportResourceCodec(exporter, PeriodicNotificationManager.CODEC, "regional_compliancies");
    }

    protected void exportResourceCodec(SchemaExporter exporter, Codec<?> codec, String path) {
        exporter.accept(codec, "resources", path + ".json");
    }
}
