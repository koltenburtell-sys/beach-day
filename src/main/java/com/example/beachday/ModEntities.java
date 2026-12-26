package com.example.beachday;

import com.example.beachday.entity.BeachAnimal;
import com.example.beachday.entity.Crab;
import com.example.beachday.entity.Seagull;
import com.example.beachday.entity.Seal;
import com.example.beachday.spawning.MobLimits;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;

public class ModEntities {
	// sized(width, height) is the hitbox, in blocks.
	public static final EntityType<Crab> CRAB = register("crab",
			EntityType.Builder.of(Crab::new, MobCategory.CREATURE).sized(0.7F, 0.45F));
	public static final EntityType<Seagull> SEAGULL = register("seagull",
			EntityType.Builder.of(Seagull::new, MobCategory.CREATURE).sized(0.4F, 0.7F));
	public static final EntityType<Seal> SEAL = register("seal",
			EntityType.Builder.of(Seal::new, MobCategory.CREATURE).sized(0.9F, 0.7F));

	private static <T extends BeachAnimal> EntityType<T> register(String name, EntityType.Builder<T> builder) {
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, BeachDay.id(name), builder.build(name));
	}

	public static void init() {
		FabricDefaultAttributeRegistry.register(CRAB, Crab.createAttributes());
		FabricDefaultAttributeRegistry.register(SEAGULL, Seagull.createAttributes());
		FabricDefaultAttributeRegistry.register(SEAL, Seal.createAttributes());

		// The numbers are: weight (how common), smallest group, biggest group.
		addBeachSpawn(CRAB, 12, 2, 4);
		addBeachSpawn(SEAGULL, 10, 2, 5);
		addBeachSpawn(SEAL, 6, 1, 3);
	}

	private static int bigger(int groupSize) {
		return (int) Math.round(groupSize * MobLimits.settings().beachGroupSize);
	}

	private static <T extends BeachAnimal> void addBeachSpawn(EntityType<T> type, int weight, int min, int max) {
		SpawnPlacements.register(type, SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BeachAnimal::checkBeachSpawnRules);
		BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_BEACH),
				MobCategory.CREATURE, type, weight, bigger(min), bigger(max));
	}
}
