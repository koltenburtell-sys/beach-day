package com.example.beachday;

import com.example.beachday.spawning.MobCommands;
import com.example.beachday.spawning.MobLimits;
import com.example.beachday.spawning.MobSettings;
import java.io.IOException;
import java.nio.file.Path;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** The mod starts here. Minecraft calls onInitialize() once while loading. */
public class BeachDay implements ModInitializer {
	public static final String MOD_ID = "beachday";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	private static final int LAG_CHECK_TICKS = 20 * 5;

	/** Extra drops from digging sand on a beach: data/beachday/loot_table/gameplay/beachcombing.json */
	private static final ResourceKey<LootTable> BEACHCOMBING =
			ResourceKey.create(Registries.LOOT_TABLE, id("gameplay/beachcombing"));

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	public static Path settingsFile() {
		return FabricLoader.getInstance().getConfigDir().resolve("beachday.json");
	}

	@Override
	public void onInitialize() {
		// Settings come first because the beach group sizes use them.
		setUpMobLimits();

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

	private static void setUpMobLimits() {
		try {
			MobLimits.use(MobSettings.load(settingsFile()));
		} catch (IOException e) {
			LOGGER.error("Using the default mob settings. {}", e.getMessage());
		}

		CommandRegistrationCallback.EVENT.register((dispatcher, registries, environment) ->
				MobCommands.register(dispatcher));

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			if (server.getTickCount() % LAG_CHECK_TICKS == 0) {
				MobLimits.updateForLag(server.getAverageTickTimeNanos() / 1_000_000.0);
			}
		});
	}
}
