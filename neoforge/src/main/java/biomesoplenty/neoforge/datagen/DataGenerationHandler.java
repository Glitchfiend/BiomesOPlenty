/*******************************************************************************
 * Copyright 2022, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package biomesoplenty.neoforge.datagen;

import biomesoplenty.core.BiomesOPlenty;
import biomesoplenty.init.*;
import biomesoplenty.neoforge.datagen.provider.*;
import biomesoplenty.util.worldgen.BOPFeatureUtils;
import biomesoplenty.util.worldgen.BOPPlacementUtils;
import biomesoplenty.worldgen.carver.BOPConfiguredCarvers;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = BiomesOPlenty.MOD_ID)
public class DataGenerationHandler
{
    @SubscribeEvent
    public static void onGatherRegistries(GatherDataRegistryEntriesEvent event)
    {
        event.add(Registries.CARVER, BOPConfiguredCarvers::bootstrap)
            .add(Registries.FEATURE, BOPFeatureUtils::bootstrap)
            .add(Registries.PLACED_FEATURE, BOPPlacementUtils::bootstrap)
            .add(Registries.BIOME, ModBiomes::bootstrapBiomes)
            .add(Registries.BLOCK_SOUND_SET, ModBlockSoundSets::bootstrap)
            .add(Registries.DAMAGE_TYPE, ModDamageTypes::bootstrap)
            .add(Registries.JUKEBOX_SONG, ModJukeboxSongs::bootstrap)
            .add(Registries.VILLAGER_TRADE, ModVillagerTrades::bootstrap)
            .add(Registries.TRIM_MATERIAL, ModTrimMaterials::bootstrap)
            .add(Registries.LOOT_TABLE, BOPLootTableProvider.create())
            .add(BOPRecipeProvider.create());
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent.Client event)
    {
        // Tags
        event.addProvider(BOPDamageTypeTagsProvider::new);
        event.addProvider(BOPVillagerTradesTagsProvider::new);

        // Client
        event.addProvider(BOPModelProvider::new);
    }
}
