package com.example.beachday;

import com.example.beachday.block.BeachBallBlock;
import com.example.beachday.block.SandcastleBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class ModBlocks {
	public static final Block SANDCASTLE = register("sandcastle", new SandcastleBlock(
			BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.5F).sound(SoundType.SAND).noOcclusion()));
	public static final Block BEACH_BALL = register("beach_ball", new BeachBallBlock(
			BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.2F).sound(SoundType.WOOL).noOcclusion()));

	private static Block register(String name, Block block) {
		return Registry.register(BuiltInRegistries.BLOCK, BeachDay.id(name), block);
	}

	/** Calling this makes Java load the class, which registers everything above. */
	public static void init() {
	}
}
