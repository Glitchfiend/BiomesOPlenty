/*******************************************************************************
 * Copyright 2024, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package biomesoplenty.neoforge.init;

import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.api.block.BOPFluids;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidInteractionRegistry;

public class ModFluidInteractions
{
    public static void registerFluidInteractions()
    {
        for (Fluid fluid : BuiltInRegistries.FLUID)
        {
            if (fluid != Fluids.EMPTY && fluid != BOPFluids.BLOOD)
            {
                FluidInteractionRegistry.addInteraction(fluid, new FluidInteractionRegistry.InteractionInformation(
                        BOPFluids.BLOOD,
                        fluidState -> fluidState.isSource() ? BOPBlocks.FLESH.defaultBlockState() : BOPBlocks.POROUS_FLESH.defaultBlockState()
                ));
            }
            if (fluid != Fluids.EMPTY && fluid != BOPFluids.LIQUID_NULL)
            {
                FluidInteractionRegistry.addInteraction(fluid, new FluidInteractionRegistry.InteractionInformation(
                        BOPFluids.LIQUID_NULL, BOPBlocks.NULL_BLOCK.defaultBlockState()));
            }
        }
    }
}
