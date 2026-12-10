/*******************************************************************************
 * Copyright 2022, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package biomesoplenty.api.block;

import biomesoplenty.api.BOPAPI;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.WoodType;

public class BOPWoodTypes
{
    public static final WoodType ORIGIN_OAK = new WoodType(BOPAPI.MOD_ID + "_origin_oak", BOPBlockSetTypes.ORIGIN_OAK);
    public static final WoodType FIR = new WoodType(BOPAPI.MOD_ID + "_fir", BOPBlockSetTypes.FIR);
    public static final WoodType PINE = new WoodType(BOPAPI.MOD_ID + "_pine", BOPBlockSetTypes.PINE);
    public static final WoodType MAPLE = new WoodType(BOPAPI.MOD_ID + "_maple", BOPBlockSetTypes.MAPLE, BlockSoundSets.CHERRY_WOOD, BlockSoundSets.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN);
    public static final WoodType REDWOOD = new WoodType(BOPAPI.MOD_ID + "_redwood", BOPBlockSetTypes.REDWOOD);
    public static final WoodType MAHOGANY = new WoodType(BOPAPI.MOD_ID + "_mahogany", BOPBlockSetTypes.MAHOGANY);
    public static final WoodType JACARANDA = new WoodType(BOPAPI.MOD_ID + "_jacaranda", BOPBlockSetTypes.JACARANDA, BlockSoundSets.CHERRY_WOOD, BlockSoundSets.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN);
    public static final WoodType PALM = new WoodType(BOPAPI.MOD_ID + "_palm", BOPBlockSetTypes.PALM);
    public static final WoodType WILLOW = new WoodType(BOPAPI.MOD_ID + "_willow", BOPBlockSetTypes.WILLOW);
    public static final WoodType DEAD = new WoodType(BOPAPI.MOD_ID + "_dead", BOPBlockSetTypes.DEAD);
    public static final WoodType MAGIC = new WoodType(BOPAPI.MOD_ID + "_magic", BOPBlockSetTypes.MAGIC, BlockSoundSets.CHERRY_WOOD, BlockSoundSets.CHERRY_WOOD_HANGING_SIGN, SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE, SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN);
    public static final WoodType UMBRAN = new WoodType(BOPAPI.MOD_ID + "_umbran", BOPBlockSetTypes.UMBRAN, BlockSoundSets.NETHER_WOOD, BlockSoundSets.NETHER_WOOD_HANGING_SIGN, SoundEvents.NETHER_WOOD_FENCE_GATE_CLOSE, SoundEvents.NETHER_WOOD_FENCE_GATE_OPEN);
    public static final WoodType HELLBARK = new WoodType(BOPAPI.MOD_ID + "_hellbark", BOPBlockSetTypes.HELLBARK, BlockSoundSets.NETHER_WOOD, BlockSoundSets.NETHER_WOOD_HANGING_SIGN, SoundEvents.NETHER_WOOD_FENCE_GATE_CLOSE, SoundEvents.NETHER_WOOD_FENCE_GATE_OPEN);
    public static final WoodType EMPYREAL = new WoodType(BOPAPI.MOD_ID + "_empyreal", BOPBlockSetTypes.EMPYREAL, BlockSoundSets.NETHER_WOOD, BlockSoundSets.NETHER_WOOD_HANGING_SIGN, SoundEvents.NETHER_WOOD_FENCE_GATE_CLOSE, SoundEvents.NETHER_WOOD_FENCE_GATE_OPEN);
}
