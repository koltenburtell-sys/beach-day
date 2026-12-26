package com.example.beachday;

import com.example.beachday.item.DrinkItem;
import com.example.beachday.item.SunscreenItem;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;

public class ModItems {
	// Effect times are in ticks. 20 ticks = 1 second.
	private static final FoodProperties CRAB_LEG_FOOD =
			new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build();
	private static final FoodProperties COOKED_CRAB_LEG_FOOD =
			new FoodProperties.Builder().nutrition(6).saturationModifier(0.7F).build();
	private static final FoodProperties ICE_POP_FOOD =
			new FoodProperties.Builder().nutrition(3).saturationModifier(0.2F).alwaysEdible()
					.effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 15), 1.0F).build();
	private static final FoodProperties TROPICAL_DRINK_FOOD =
			new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).alwaysEdible()
					.effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 45), 1.0F)
					.usingConvertsTo(Items.GLASS_BOTTLE).build();

	public static final Item SEASHELL = register("seashell", new Item(new Item.Properties()));
	public static final Item CRAB_LEG = register("crab_leg", new Item(new Item.Properties().food(CRAB_LEG_FOOD)));
	public static final Item COOKED_CRAB_LEG = register("cooked_crab_leg",
			new Item(new Item.Properties().food(COOKED_CRAB_LEG_FOOD)));
	public static final Item ICE_POP = register("ice_pop", new Item(new Item.Properties().food(ICE_POP_FOOD)));
	public static final Item TROPICAL_DRINK = register("tropical_drink",
			new DrinkItem(new Item.Properties().stacksTo(16).food(TROPICAL_DRINK_FOOD)));
	public static final Item SUNSCREEN = register("sunscreen",
			new SunscreenItem(new Item.Properties().durability(16)));

	public static final Item SANDCASTLE = register("sandcastle",
			new BlockItem(ModBlocks.SANDCASTLE, new Item.Properties()));
	public static final Item BEACH_BALL = register("beach_ball",
			new BlockItem(ModBlocks.BEACH_BALL, new Item.Properties()));

	// The two colors are the egg's background and its spots.
	public static final Item CRAB_SPAWN_EGG = register("crab_spawn_egg",
			new SpawnEggItem(ModEntities.CRAB, 0xD9482B, 0xF7B267, new Item.Properties()));
	public static final Item SEAGULL_SPAWN_EGG = register("seagull_spawn_egg",
			new SpawnEggItem(ModEntities.SEAGULL, 0xF4F4F0, 0x8D99A6, new Item.Properties()));
	public static final Item SEAL_SPAWN_EGG = register("seal_spawn_egg",
			new SpawnEggItem(ModEntities.SEAL, 0x7C8794, 0x4A525C, new Item.Properties()));

	private static Item register(String name, Item item) {
		return Registry.register(BuiltInRegistries.ITEM, BeachDay.id(name), item);
	}

	public static void init() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BeachDay.id("beach_day"),
				FabricItemGroup.builder()
						.title(Component.translatable("itemGroup.beachday"))
						.icon(() -> new ItemStack(SEASHELL))
						.displayItems((parameters, output) -> {
							output.accept(SEASHELL);
							output.accept(CRAB_LEG);
							output.accept(COOKED_CRAB_LEG);
							output.accept(ICE_POP);
							output.accept(TROPICAL_DRINK);
							output.accept(SUNSCREEN);
							output.accept(SANDCASTLE);
							output.accept(BEACH_BALL);
							output.accept(CRAB_SPAWN_EGG);
							output.accept(SEAGULL_SPAWN_EGG);
							output.accept(SEAL_SPAWN_EGG);
						})
						.build());
	}
}
