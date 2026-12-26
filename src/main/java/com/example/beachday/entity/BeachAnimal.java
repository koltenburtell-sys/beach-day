package com.example.beachday.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;

/** Shared by all our animals: they spawn on sand and prefer to stay on it. */
public abstract class BeachAnimal extends Animal {
	protected BeachAnimal(EntityType<? extends BeachAnimal> type, Level level) {
		super(type, level);
	}

	public static boolean checkBeachSpawnRules(EntityType<? extends BeachAnimal> type, LevelAccessor level,
			MobSpawnType reason, BlockPos pos, RandomSource random) {
		return level.getBlockState(pos.below()).is(BlockTags.SAND) && level.getRawBrightness(pos, 0) > 8;
	}

	@Override
	public float getWalkTargetValue(BlockPos pos, LevelReader level) {
		return level.getBlockState(pos.below()).is(BlockTags.SAND) ? 10.0F : 0.0F;
	}
}
