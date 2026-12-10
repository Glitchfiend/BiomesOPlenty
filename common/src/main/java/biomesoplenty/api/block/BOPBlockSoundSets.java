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
    public static final ResourceKey<BlockSoundSet> DRIED_SALT = key("dried_salt");
    public static final ResourceKey<BlockSoundSet> FLESH = key("flesh");
    public static final ResourceKey<BlockSoundSet> PUS_BUBBLE = key("pus_bubble");

    private static ResourceKey<BlockSoundSet> key(String name)
    {
        return ResourceKey.create(Registries.BLOCK_SOUND_SET, Identifier.fromNamespaceAndPath(BOPAPI.MOD_ID, name));
    }
}
