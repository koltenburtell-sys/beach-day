package com.example.beachday.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Extending SlimeBlock gives us the bounce and the "no fall damage" for free. */
public class BeachBallBlock extends SlimeBlock {
	private static final VoxelShape SHAPE = Block.box(2, 0, 2, 14, 12, 14);

	public BeachBallBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}
}
