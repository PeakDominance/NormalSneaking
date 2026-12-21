package me.peakdominance;

import net.minecraft.world.entity.Pose;

public interface PlayerMixinInterface {
    boolean normal_sneaking$canPlayerFitWithinBlocksAndEntitiesWhen(final Pose newPose);
}
