package biomesoplenty.init;

import biomesoplenty.api.block.BOPBlockSoundSets;
import biomesoplenty.api.sound.BOPSounds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundCollection;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

import java.util.Optional;

public class ModBlockSoundSets
{
    public static void bootstrap(BootstrapContext<BlockSoundSet> context)
    {
        context.register(BOPBlockSoundSets.DRIED_SALT, new BlockSoundSet(1.0F, 0.5F, SoundEvents.GRAVEL));
        context.register(BOPBlockSoundSets.FLESH, new BlockSoundSet(1.0F, 0.5F, SoundEvents.CORAL_BLOCK));
        context.register(BOPBlockSoundSets.PUS_BUBBLE, new BlockSoundSet(BlockSoundCollection.create(Optional.of(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(BOPSounds.PUS_BUBBLE_POP))).withPlace(SoundEvents.CORAL_BLOCK.placeSound())));
    }
}
