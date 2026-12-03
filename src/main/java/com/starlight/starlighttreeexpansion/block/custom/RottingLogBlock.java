package com.starlight.starlighttreeexpansion.block.custom;

import com.starlight.starlighttreeexpansion.block.util.RottingLogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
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
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston)
    {
        super.onPlace(state, level, pos, oldState, movedByPiston);
    }
}