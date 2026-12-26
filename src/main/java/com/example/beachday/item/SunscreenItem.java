package com.example.beachday.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Right-click to get fire resistance. Each use costs one durability. */
public class SunscreenItem extends Item {
	private static final int EFFECT_TICKS = 20 * 60;
	private static final int COOLDOWN_TICKS = 20 * 2;

	public SunscreenItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		player.playSound(SoundEvents.HONEY_BLOCK_SLIDE, 0.8F, 1.4F);
		// Only the server changes the game; the client just plays along.
		if (!level.isClientSide()) {
			player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, EFFECT_TICKS));
			player.getCooldowns().addCooldown(this, COOLDOWN_TICKS);
			stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
		}
		return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
	}
}
