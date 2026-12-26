package com.example.beachday.mixin;

import com.example.beachday.spawning.MobLimits;
import net.minecraft.world.entity.MobCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Minecraft asks each mob category "how many of you are allowed?" before spawning anything.
 * We let it answer, then adjust the number.
 */
@Mixin(MobCategory.class)
public abstract class MobCategoryMixin {
	@Inject(method = "getMaxInstancesPerChunk", at = @At("RETURN"), cancellable = true)
	private void beachday$raiseLimit(CallbackInfoReturnable<Integer> info) {
		String name = ((MobCategory) (Object) this).getName();
		int normal = info.getReturnValueI();
		int ours = MobLimits.limitFor(name, normal);
		if (ours != normal) {
			info.setReturnValue(ours);
		}
	}
}
