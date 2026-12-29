package me.peakdominance.normalsneaking.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import me.peakdominance.normalsneaking.PlayerMixinInterface;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Pose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Shadow public abstract boolean hasPose(Pose pose);
    @Shadow public abstract EntityType<?> getType();
    @ModifyReturnValue(method = "getEyeHeight()F", at = @At("RETURN"))
    // Changes the eyeHeight to 1.54f (pre 1.9 value) when crouching and not under a slab or something
    private float modify(float original) {
        if (this.hasPose(Pose.CROUCHING) && this.getType() == EntityTypes.PLAYER && ((PlayerMixinInterface) this).normal_sneaking$canPlayerFitWithinBlocksAndEntitiesWhen(Pose.STANDING)) {
            return 1.54f;
        } else return original;
    }
}