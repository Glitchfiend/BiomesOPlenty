/*******************************************************************************
 * Copyright 2024, the Glitchfiend Team.
 * All rights reserved.
 ******************************************************************************/
package biomesoplenty.neoforge.mixin;

import biomesoplenty.block.BloodFluid;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.PathType;
import net.neoforged.neoforge.common.SoundAction;
import net.neoforged.neoforge.common.SoundActions;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BloodFluid.class)
public abstract class MixinBloodFluid extends FlowingFluid
{
    protected MixinBloodFluid(Properties properties)
    {
        super(properties);
    }

    @Override
    public String getDescriptionId()
    {
        return "block.biomesoplenty.blood";
    }

    @Override
    public boolean canExtinguish(Entity entity)
    {
        return true;
    }

    @Override
    public boolean canExtinguish(FluidState state, BlockGetter getter, BlockPos pos)
    {
        return true;
    }

    @Override
    public @Nullable SoundEvent getSound(SoundAction action)
    {
        if (action == SoundActions.BUCKET_EMPTY)
            return SoundEvents.BUCKET_EMPTY;
        if (action == SoundActions.FLUID_VAPORIZE)
            return SoundEvents.FIRE_EXTINGUISH;
        return super.getSound(action);
    }

    @Override
    public @Nullable PathType getBlockPathType(FluidState state, BlockGetter level, BlockPos pos, @Nullable Mob mob, boolean canFluidLog)
    {
        return canFluidLog ? super.getBlockPathType(state, level, pos, mob, true) : null;
    }
}
