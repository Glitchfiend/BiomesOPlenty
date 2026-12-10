/*******************************************************************************
 * Copyright 2022, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package biomesoplenty.api.block;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class BOPBlockSetTypes
{
    public static final BlockSetType ORIGIN_OAK = wood();
    public static final BlockSetType FIR = wood();
    public static final BlockSetType PINE = wood();
    public static final BlockSetType MAPLE = cherryWood();
    public static final BlockSetType REDWOOD = wood();
    public static final BlockSetType MAHOGANY = wood();
    public static final BlockSetType JACARANDA = cherryWood();
    public static final BlockSetType PALM = wood();
    public static final BlockSetType WILLOW = wood();
    public static final BlockSetType DEAD = wood();
    public static final BlockSetType MAGIC = cherryWood();
    public static final BlockSetType UMBRAN = netherWood();
    public static final BlockSetType HELLBARK = netherWood();
    public static final BlockSetType EMPYREAL = netherWood();

    private static BlockSetType wood()
    {
        return new BlockSetType(true, true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, BlockSoundSets.WOOD, SoundEvents.WOODEN_DOOR_CLOSE, SoundEvents.WOODEN_DOOR_OPEN, SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundEvents.WOODEN_TRAPDOOR_OPEN, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_OFF, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_ON, SoundEvents.WOODEN_BUTTON_CLICK_OFF, SoundEvents.WOODEN_BUTTON_CLICK_ON);
    }

    private static BlockSetType cherryWood()
    {
        return new BlockSetType(true, true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, BlockSoundSets.CHERRY_WOOD, SoundEvents.CHERRY_WOOD_DOOR_CLOSE, SoundEvents.CHERRY_WOOD_DOOR_OPEN, SoundEvents.CHERRY_WOOD_TRAPDOOR_CLOSE, SoundEvents.CHERRY_WOOD_TRAPDOOR_OPEN, SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.CHERRY_WOOD_BUTTON_CLICK_OFF, SoundEvents.CHERRY_WOOD_BUTTON_CLICK_ON);
    }

    private static BlockSetType netherWood()
    {
        return new BlockSetType(true, true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, BlockSoundSets.NETHER_WOOD, SoundEvents.NETHER_WOOD_DOOR_CLOSE, SoundEvents.NETHER_WOOD_DOOR_OPEN, SoundEvents.NETHER_WOOD_TRAPDOOR_CLOSE, SoundEvents.NETHER_WOOD_TRAPDOOR_OPEN, SoundEvents.NETHER_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.NETHER_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.NETHER_WOOD_BUTTON_CLICK_OFF, SoundEvents.NETHER_WOOD_BUTTON_CLICK_ON);
    }
}
