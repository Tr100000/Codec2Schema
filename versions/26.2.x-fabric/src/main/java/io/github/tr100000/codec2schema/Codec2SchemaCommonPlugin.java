package io.github.tr100000.codec2schema;

import io.github.tr100000.codec2schema.api.Codec2SchemaEntrypoint;
import io.github.tr100000.codec2schema.api.Codec2SchemaPlugin;
import io.github.tr100000.codec2schema.api.SchemaExporter;
import net.minecraft.advancements.Advancement;
import net.minecraft.gametest.framework.GameTestInstance;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.network.chat.ChatType;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.server.dialog.Dialog;
import net.minecraft.tags.TagFile;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.SulfurCubeArchetype;
import net.minecraft.world.entity.animal.chicken.ChickenSoundVariant;
import net.minecraft.world.entity.animal.chicken.ChickenVariant;
import net.minecraft.world.entity.animal.cow.CowSoundVariant;
import net.minecraft.world.entity.animal.cow.CowVariant;
import net.minecraft.world.entity.animal.feline.CatSoundVariant;
import net.minecraft.world.entity.animal.feline.CatVariant;
import net.minecraft.world.entity.animal.frog.FrogVariant;
import net.minecraft.world.entity.animal.nautilus.ZombieNautilusVariant;
import net.minecraft.world.entity.animal.pig.PigSoundVariant;
import net.minecraft.world.entity.animal.pig.PigVariant;
import net.minecraft.world.entity.animal.wolf.WolfSoundVariant;
import net.minecraft.world.entity.animal.wolf.WolfVariant;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;
import net.minecraft.world.item.Instrument;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.providers.EnchantmentProvider;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.item.equipment.trim.TrimPattern;
import net.minecraft.world.item.trading.TradeSet;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterList;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawnerConfig;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.DensityFunctions;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.flat.FlatLevelGeneratorPreset;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctions;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.timeline.Timeline;
import org.jspecify.annotations.NullMarked;

@NullMarked
@Codec2SchemaEntrypoint(PluginSide.COMMON)
public final class Codec2SchemaCommonPlugin extends Codec2SchemaCommonPluginBase implements Codec2SchemaPlugin {
    @Override
    public void generateSchemas(SchemaExporter exporter) {
        exportedSchemasTracker.clear();

        // https://minecraft.wiki/w/Data_pack#Folder_structure
        exportDataCodec(exporter, TagFile.CODEC, "tags");
        exportDataCodec(exporter, Advancement.CODEC, "advancement");
        exportDataCodec(exporter, BannerPattern.DIRECT_CODEC, "banner_pattern");
        exportDataCodec(exporter, CatSoundVariant.DIRECT_CODEC, "cat_sound_variant");
        exportDataCodec(exporter, CatVariant.DIRECT_CODEC, "cat_variant");
        exportDataCodec(exporter, ChatType.DIRECT_CODEC, "chat_type");
        exportDataCodec(exporter, ChickenSoundVariant.DIRECT_CODEC, "chicken_sound_variant");
        exportDataCodec(exporter, ChickenVariant.DIRECT_CODEC, "chicken_variant");
        exportDataCodec(exporter, CowSoundVariant.DIRECT_CODEC, "cow_sound_variant");
        exportDataCodec(exporter, CowVariant.DIRECT_CODEC, "cow_variant");
        exportDataCodec(exporter, DamageType.DIRECT_CODEC, "damage_type");
        exportDataCodec(exporter, Dialog.DIRECT_CODEC, "dialog");
        exportDataCodec(exporter, LevelStem.CODEC, "dimension");
        exportDataCodec(exporter, DimensionType.DIRECT_CODEC, "dimension_type");
        exportDataCodec(exporter, Enchantment.DIRECT_CODEC, "enchantment");
        exportDataCodec(exporter, EnchantmentProvider.DIRECT_CODEC, "enchantment_provider");
        exportDataCodec(exporter, FrogVariant.DIRECT_CODEC, "frog_variant");
        exportDataCodec(exporter, Instrument.DIRECT_CODEC, "instrument");
        exportDataCodec(exporter, LootItemFunctions.ROOT_CODEC, "item_modifier");
        exportDataCodec(exporter, JukeboxSong.DIRECT_CODEC, "jukebox_song");
        exportDataCodec(exporter, LootTable.DIRECT_CODEC, "loot_table");
        exportDataCodec(exporter, PaintingVariant.DIRECT_CODEC, "painting_variant");
        exportDataCodec(exporter, PigSoundVariant.DIRECT_CODEC, "pig_sound_variant");
        exportDataCodec(exporter, PigVariant.DIRECT_CODEC, "pig_variant");
        exportDataCodec(exporter, LootItemCondition.DIRECT_CODEC, "predicate");
        exportDataCodec(exporter, Recipe.CODEC, "recipe");
        exportDataCodec(exporter, SulfurCubeArchetype.DIRECT_CODEC, "sulfur_cube_archetype");
        exportDataCodec(exporter, TestEnvironmentDefinition.DIRECT_CODEC, "test_environment");
        exportDataCodec(exporter, GameTestInstance.DIRECT_CODEC, "test_instance");
        exportDataCodec(exporter, Timeline.DIRECT_CODEC, "timeline");
        exportDataCodec(exporter, TradeSet.CODEC, "trade_set");
        exportDataCodec(exporter, TrialSpawnerConfig.DIRECT_CODEC, "trial_spawner");
        exportDataCodec(exporter, TrimMaterial.DIRECT_CODEC, "trim_material");
        exportDataCodec(exporter, TrimPattern.DIRECT_CODEC, "trim_pattern");
        exportDataCodec(exporter, VillagerTrade.CODEC, "villager_trade");
        exportDataCodec(exporter, WolfSoundVariant.DIRECT_CODEC, "wolf_sound_variant");
        exportDataCodec(exporter, WolfVariant.DIRECT_CODEC, "wolf_variant");
        exportDataCodec(exporter, WorldClock.DIRECT_CODEC, "world_clock");
        exportDataCodec(exporter, ZombieNautilusVariant.DIRECT_CODEC, "zombie_nautilus_variant");

        exportDataWorldgenCodec(exporter, Biome.DIRECT_CODEC, "biome");
        exportDataWorldgenCodec(exporter, ConfiguredWorldCarver.DIRECT_CODEC, "configured_carver");
        exportDataWorldgenCodec(exporter, ConfiguredFeature.DIRECT_CODEC, "configured_feature");
        exportDataWorldgenCodec(exporter, DensityFunctions.DIRECT_CODEC, "density_function");
        exportDataWorldgenCodec(exporter, NormalNoise.NoiseParameters.DIRECT_CODEC, "noise");
        exportDataWorldgenCodec(exporter, NoiseGeneratorSettings.DIRECT_CODEC, "noise_settings");
        exportDataWorldgenCodec(exporter, PlacedFeature.DIRECT_CODEC, "placed_feature");
        exportDataWorldgenCodec(exporter, StructureProcessorType.DIRECT_CODEC, "processor_list");
        exportDataWorldgenCodec(exporter, Structure.DIRECT_CODEC, "structure");
        exportDataWorldgenCodec(exporter, StructureSet.DIRECT_CODEC, "structure_set");
        exportDataWorldgenCodec(exporter, StructureTemplatePool.DIRECT_CODEC, "template_pool");
        exportDataWorldgenCodec(exporter, WorldPreset.DIRECT_CODEC, "world_preset");
        exportDataWorldgenCodec(exporter, FlatLevelGeneratorPreset.DIRECT_CODEC, "flat_level_generator_preset");
        exportDataWorldgenCodec(exporter, MultiNoiseBiomeSourceParameterList.DIRECT_CODEC, "multi_noise_biome_source_parameter_list");

        checkExportedAll(RegistryDataLoader.WORLDGEN_REGISTRIES, RegistryDataLoader.DIMENSION_REGISTRIES);
    }
}
