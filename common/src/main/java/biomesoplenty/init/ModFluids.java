/*******************************************************************************
 * Copyright 2022, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package biomesoplenty.init;

import biomesoplenty.block.BloodFluid;
import biomesoplenty.block.LiquidNullFluid;
import biomesoplenty.core.BiomesOPlenty;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;

import java.util.function.BiConsumer;

import static biomesoplenty.api.block.BOPFluids.*;

public class ModFluids
{
    public static void createFluids()
    {
        if (BLOOD == null)
        {
            BLOOD = new BloodFluid();
            FLOWING_BLOOD = BLOOD;
        }
        if (LIQUID_NULL == null)
        {
            LIQUID_NULL = new LiquidNullFluid();
            FLOWING_LIQUID_NULL = LIQUID_NULL;
        }
    }

    public static void registerFluids(BiConsumer<Identifier, Fluid> func)
    {
        createFluids();
        register(func, BLOOD, "blood");
        register(func, LIQUID_NULL, "liquid_null");
    }

    private static FlowingFluid register(BiConsumer<Identifier, Fluid> func, FlowingFluid fluid, String name)
    {
        func.accept(Identifier.fromNamespaceAndPath(BiomesOPlenty.MOD_ID, name), fluid);
        return fluid;
    }
}
