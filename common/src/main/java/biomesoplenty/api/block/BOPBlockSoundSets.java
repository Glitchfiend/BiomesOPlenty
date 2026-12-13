/*******************************************************************************
 * Copyright 2026, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package biomesoplenty.api.block;

import biomesoplenty.api.BOPAPI;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

public class BOPBlockSoundSets
{
    public static final ResourceKey<BlockSoundSet> DRIED_SALT = register("dried_salt");
    public static final ResourceKey<BlockSoundSet> FLESH = register("flesh");
    public static final ResourceKey<BlockSoundSet> PUS_BUBBLE = register("pus_bubble");

    private static ResourceKey<BlockSoundSet> register(String name)
    {
        return ResourceKey.create(Registries.BLOCK_SOUND_SET, Identifier.fromNamespaceAndPath(BOPAPI.MOD_ID, name));
    }
}
