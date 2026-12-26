package com.example.beachday;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;

/** The mod starts here. Minecraft calls onInitialize() once while loading. */
public class BeachDay implements ModInitializer {
	public static final String MOD_ID = "beachday";

	/** Extra drops from digging sand on a beach: data/beachday/loot_table/gameplay/beachcombing.json */
	private static final ResourceKey<LootTable> BEACHCOMBING =
			ResourceKey.create(Registries.LOOT_TABLE, id("gameplay/beachcombing"));

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		// Entities go first because the spawn eggs need them.
		ModEntities.init();
		ModBlocks.init();
		ModItems.init();

		LootTableEvents.MODIFY.register((key, table, source, registries) -> {
			if (source.isBuiltin() && Blocks.SAND.getLootTable().equals(key)) {
				table.withPool(LootPool.lootPool().add(NestedLootTable.lootTableReference(BEACHCOMBING)));
			}
		});
	}
}
