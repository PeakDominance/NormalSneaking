package me.peakdominance;

import net.minecraft.world.entity.Pose;

public interface PlayerMixinInterface {
    boolean canPlayerFitWithinBlocksAndEntitiesWhen(final Pose newPose);
}
