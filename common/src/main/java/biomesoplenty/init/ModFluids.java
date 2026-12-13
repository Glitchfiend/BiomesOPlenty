/*******************************************************************************
 * Copyright 2022, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package biomesoplenty.init;

import biomesoplenty.block.BloodFluid;
import biomesoplenty.block.LiquidNullFluid;
import biomesoplenty.core.BiomesOPlenty;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;

import java.util.function.BiConsumer;

import static biomesoplenty.api.block.BOPFluids.*;

public class ModFluids
{
    public static void registerFluids(BiConsumer<Identifier, Fluid> func)
    {
        BLOOD = register(func, new BloodFluid(Fluid.Properties.of().bucketItem(itemId("blood_bucket")).soundEvent(SoundEvents.BUCKET_FILL).explosionResistance(100.0F).drag(0.8F).fallDistanceMultiplier(0.0F).pathfindable()), "blood");
        LIQUID_NULL = register(func, new LiquidNullFluid(Fluid.Properties.of().bucketItem(itemId("liquid_null_bucket")).soundEvent(SoundEvents.BUCKET_FILL).explosionResistance(100.0F).drag(0.8F).fallDistanceMultiplier(0.0F).pathfindable()), "liquid_null");
    }

    private static <T extends Fluid> T register(BiConsumer<Identifier, Fluid> func, T fluid, String name)
    {
        func.accept(Identifier.fromNamespaceAndPath(BiomesOPlenty.MOD_ID, name), fluid);
        return fluid;
    }

    private static ResourceKey<Item> itemId(String name)
    {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BiomesOPlenty.MOD_ID, name));
    }
}