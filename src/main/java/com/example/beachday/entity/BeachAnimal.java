package com.example.beachday.entity;

import com.example.beachday.spawning.MobLimits;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.phys.AABB;

/** Shared by all our animals: they spawn on sand and prefer to stay on it. */
public abstract class BeachAnimal extends Animal {
	private static final double LIMIT_RANGE = 64.0;

	protected BeachAnimal(EntityType<? extends BeachAnimal> type, Level level) {
		super(type, level);
	}

	public static boolean checkBeachSpawnRules(EntityType<? extends BeachAnimal> type, LevelAccessor level,
			MobSpawnType reason, BlockPos pos, RandomSource random) {
		if (!level.getBlockState(pos.below()).is(BlockTags.SAND) || level.getRawBrightness(pos, 0) <= 8) {
			return false;
		}
		// New beaches always get their animals. After that, stop once the area is full.
		return reason != MobSpawnType.NATURAL || hasRoom(level, pos);
	}

	private static boolean hasRoom(LevelAccessor level, BlockPos pos) {
		AABB area = new AABB(pos).inflate(LIMIT_RANGE);
		return level.getEntitiesOfClass(BeachAnimal.class, area).size() < MobLimits.settings().beachAnimalLimit;
	}

	/**
	 * Mobs that answer true here aren't counted toward the normal animal limit, so our animals
	 * don't crowd out cows and sheep. hasRoom() keeps them under their own limit instead.
	 */
	@Override
	public boolean requiresCustomPersistence() {
		return true;
	}

	@Override
	public float getWalkTargetValue(BlockPos pos, LevelReader level) {
		return level.getBlockState(pos.below()).is(BlockTags.SAND) ? 10.0F : 0.0F;
	}
}
