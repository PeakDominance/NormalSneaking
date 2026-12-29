package me.peakdominance.normalsneaking.mixin;

import me.peakdominance.normalsneaking.PlayerMixinInterface;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Player.class)
public class PlayerMixin implements PlayerMixinInterface {
    @Override
    public boolean normal_sneaking$canPlayerFitWithinBlocksAndEntitiesWhen(final Pose newPose) {
        return ((Player)(Object)this).level().noCollision((Player)(Object)this, ((Player)(Object)this).getDimensions(newPose).makeBoundingBox(((Player)(Object)this).position()).deflate(1.0E-7));
    }
}
