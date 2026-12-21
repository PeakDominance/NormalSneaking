package me.peakdominance.mixin;

import me.peakdominance.PlayerMixinInterface;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(Player.class)
public class PlayerMixin implements PlayerMixinInterface {
    /**
     * @author Matthew
     * @reason canPlayerFitWithinBlocksAndEntitiesWhen freedom
     */
    @Overwrite
    public boolean canPlayerFitWithinBlocksAndEntitiesWhen(final Pose newPose) {
        return ((Player)(Object)this).level().noCollision((Player)(Object)this, ((Player)(Object)this).getDimensions(newPose).makeBoundingBox(((Player)(Object)this).position()).deflate(1.0E-7));

    }
}
