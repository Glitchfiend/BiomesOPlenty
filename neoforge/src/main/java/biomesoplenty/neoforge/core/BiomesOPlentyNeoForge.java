/*******************************************************************************
 * Copyright 2022, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/

package biomesoplenty.neoforge.core;

import biomesoplenty.api.block.BOPFluids;
import biomesoplenty.core.BiomesOPlenty;
import biomesoplenty.init.ModClient;
import biomesoplenty.neoforge.init.ModFluidInteractions;
import glitchcore.neoforge.GlitchCoreNeoForge;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(value = BiomesOPlenty.MOD_ID)
public class BiomesOPlentyNeoForge
{
    public BiomesOPlentyNeoForge(IEventBus bus)
    {
        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);

        BiomesOPlenty.init();
        GlitchCoreNeoForge.prepareModEventHandlers(bus);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        event.enqueueWork(() ->
        {
            BiomesOPlenty.setupTerraBlender();
            ModFluidInteractions.registerFluidInteractions();
        });
    }

    private void clientSetup(final FMLClientSetupEvent event)
    {
        event.enqueueWork(ModClient::setup);
    }
}
