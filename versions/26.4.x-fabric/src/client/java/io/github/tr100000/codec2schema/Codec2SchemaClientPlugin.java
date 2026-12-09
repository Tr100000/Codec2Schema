package io.github.tr100000.codec2schema;

import dev.kikugie.fletching_table.fabric.Entrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaEntrypoint;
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
@Entrypoint("codec2schema:client")
@Codec2SchemaEntrypoint(PluginSide.CLIENT)
public final class Codec2SchemaClientPlugin extends Codec2SchemaClientPluginBase {
    @Override
    public void generateSchemas(SchemaExporter exporter) {
        // https://minecraft.wiki/w/Resource_pack#Directory_structure
        exportResourceCodec(exporter, SpriteSources.FILE_CODEC, "atlases");
        exportResourceCodec(exporter, BlockStateModelDispatcher.CODEC, "blockstates");
        exportResourceCodec(exporter, EquipmentClientInfo.CODEC, "equipment");
        exportResourceCodec(exporter, FontManager.FontDefinitionFile.CODEC, "font");
        exportResourceCodec(exporter, ClientItem.CODEC, "items");
//            exportResourceCodec(exporter, , "lang");
//            exportResourceCodec(exporter, , "models");
//            exportResourceCodec(exporter, , "particles");
        exportResourceCodec(exporter, PostChainConfig.CODEC, "post_effect");
        exportResourceCodec(exporter, WaypointStyle.CODEC, "waypoint_style");
        exportResourceCodec(exporter, PeriodicNotificationManager.CODEC, "regional_compliancies");
    }
}
