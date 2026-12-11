package com.starlight.starlighttreeexpansion.block.custom;

import com.mojang.math.OctahedralGroup;
import com.starlight.starlighttreeexpansion.block.util.RottingLogUtils;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.*;

public class RottingLogBlock extends RotatedPillarBlock
{
    public static final IntegerProperty ROT_PROGRESS = IntegerProperty.create("rot_progress", 0, 7);
    public static final int MAX_ROT_PROGRESS = 7;
    public static final BooleanProperty STRIPPED_LOG = BooleanProperty.create("stripped");


    public RottingLogBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(
                this.stateDefinition
                        .any().setValue(ROT_PROGRESS, 0).setValue(STRIPPED_LOG, false));
    }


    private static final VoxelShape[] SHAPES = {

            Block.box(0,0,0,16,16,16),

            Shapes.or(
                    Block.box(0,0,9,16,16,16),
                    Block.box(9,0,6,16,16,9),
                    Block.box(0,0,0,16,16,6),
                    Block.box(0,0,6,7,16,9)),
            Shapes.or(
                    Block.box(10,0,0,16,16,16),
                    Block.box(6,0,0,10,16,6),
                    Block.box(0,0,0,6,16,16),
                    Block.box(6,0,9,10,16,16) ),
            Shapes.or(
                    Block.box(10,0,0,16,16,16),
                    Block.box(6,0,0,10,16,6),
                    Block.box(0,0,0,6,16,16),
                    Block.box(6,0,10,10,16,16) ),
            Shapes.or(
                    Block.box(11,0,0,16,16,16),
                    Block.box(5,0,0,11,16,5),
                    Block.box(0,0,0,5,16,16),
                    Block.box(5,0,11,11,16,16)),
            Shapes.or(
                    Block.box(12,0,0,16,16,16),
                    Block.box(4,0,0,12,16,4),
                    Block.box(0,0,0,4,16,16),
                    Block.box(4,0,12,12,16,16)),
            Shapes.or(
                    Block.box(14,0,0,16,16,16),
                    Block.box(2,0,0,14,16,2),
                    Block.box(0,0,0,2,16,16),
                    Block.box(2,0,14,14,16,16)),
            Shapes.or(
                    Block.box(15,0,0,16,16,16),
                    Block.box(1,0,0,15,16,1),
                    Block.box(0,0,0,1,16,16),
                    Block.box(1,0,15,15,16,16) )


    };

    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {

        return getRotatedShape(state);
    }

    protected VoxelShape getInteractionShape(BlockState state, BlockGetter level, BlockPos pos) {

        return getRotatedShape(state);    }

    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {

        return getRotatedShape(state);    }


    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState, RandomSource random) {
        return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        super.createBlockStateDefinition(pBuilder);
        pBuilder.add(ROT_PROGRESS);
        pBuilder.add(STRIPPED_LOG);
    }

    @Override
    protected void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        //rot further
        // when hitting new stage, possibly place a mushroom or moss on the side of the log (shelf fungus on an sideways faces, or standard mushroom on upward faces)


        if (RottingLogUtils.shouldRotProgress(pLevel, pPos, pRandom, true, pState.getValue(RotatedPillarBlock.AXIS))) {

            int rotProgressValue = pState.getValue(ROT_PROGRESS);
            if(rotProgressValue != MAX_ROT_PROGRESS)
            {
                pLevel.setBlockAndUpdate(pPos, pState.setValue(ROT_PROGRESS, rotProgressValue + 1));
                pLevel.playSound(null, pPos, SoundEvents.COMPOSTER_FILL, SoundSource.BLOCKS);

            }
        }
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide()) {
            level.scheduleTick(pos, this, 1);
        }

    }
    private VoxelShape getRotatedShape(BlockState state)
    {
        int rotVal = state.getValue(ROT_PROGRESS);
        VoxelShape baseShape = SHAPES[rotVal];

        if(rotVal != 0) {
            switch (state.getValue(AXIS)) {
                case X -> {
                    return Shapes.rotate(
                            baseShape, OctahedralGroup.BLOCK_ROT_Z_90);
                }
                case Z -> {

                    return Shapes.rotate(
                            baseShape, OctahedralGroup.BLOCK_ROT_X_90);
                }
            }
        }
        return baseShape;
    }

    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {

        if (!(
                level.getBlockState(pos.below()).is(BlockTags.LOGS)
                || level.getBlockState(pos.below()).is(BlockTags.DIRT)
                || level.getBlockState(pos.below()).is(BlockTags.GRASS_BLOCKS)
                || level.getBlockState(pos.below()).is(BlockTags.LEAVES)
            ))
        {
                level.destroyBlock(pos, true);
        }

    }

}