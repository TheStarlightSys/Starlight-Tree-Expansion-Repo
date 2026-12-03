package com.starlight.starlighttreeexpansion.block.util;

import com.starlight.starlighttreeexpansion.StarlightTreeExpansion;
import com.starlight.starlighttreeexpansion.block.ModBlocks;
import com.starlight.starlighttreeexpansion.block.custom.RottingLogBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;


public class RottingLogUtils {


    public static HashMap<Block, Block> ROTTED_LOG_MAP = createLogMap(); //HashMap.newHashMap(0);

    private static HashMap<Block, Block> createLogMap() {
        HashMap<Block, Block> output = HashMap.newHashMap(26);

        output.put(ModBlocks.APPLE_LOG.get(), ModBlocks.ROTTING_APPLE_LOG.get());
        output.put(ModBlocks.ORANGE_LOG.get(), ModBlocks.ROTTING_ORANGE_LOG.get());
        output.put(Blocks.OAK_LOG, ModBlocks.ROTTING_OAK_LOG.get());
        output.put(Blocks.SPRUCE_LOG, ModBlocks.ROTTING_SPRUCE_LOG.get());
        output.put(Blocks.BIRCH_LOG, ModBlocks.ROTTING_BIRCH_LOG.get());
        output.put(Blocks.JUNGLE_LOG, ModBlocks.ROTTING_JUNGLE_LOG.get());
        output.put(Blocks.ACACIA_LOG, ModBlocks.ROTTING_ACACIA_LOG.get());
        output.put(Blocks.CHERRY_LOG, ModBlocks.ROTTING_CHERRY_LOG.get());
        output.put(Blocks.DARK_OAK_LOG, ModBlocks.ROTTING_DARK_OAK_LOG.get());
        output.put(Blocks.PALE_OAK_LOG, ModBlocks.ROTTING_PALE_OAK_LOG.get());
        output.put(Blocks.MANGROVE_LOG, ModBlocks.ROTTING_MANGROVE_LOG.get());
        output.put(Blocks.POPLAR_LOG, ModBlocks.ROTTING_POPLAR_LOG.get());
        output.put(ModBlocks.STRIPPED_APPLE_LOG.get(), ModBlocks.STRIPPED_ROTTING_APPLE_LOG.get());
        output.put(ModBlocks.STRIPPED_ORANGE_LOG.get(), ModBlocks.STRIPPED_ROTTING_ORANGE_LOG.get());
        output.put(Blocks.STRIPPED_OAK_LOG, ModBlocks.STRIPPED_ROTTING_OAK_LOG.get());
        output.put(Blocks.STRIPPED_SPRUCE_LOG, ModBlocks.STRIPPED_ROTTING_SPRUCE_LOG.get());
        output.put(Blocks.STRIPPED_BIRCH_LOG, ModBlocks.STRIPPED_ROTTING_BIRCH_LOG.get());
        output.put(Blocks.STRIPPED_JUNGLE_LOG, ModBlocks.STRIPPED_ROTTING_JUNGLE_LOG.get());
        output.put(Blocks.STRIPPED_ACACIA_LOG, ModBlocks.STRIPPED_ROTTING_ACACIA_LOG.get());
        output.put(Blocks.STRIPPED_CHERRY_LOG, ModBlocks.STRIPPED_ROTTING_CHERRY_LOG.get());
        output.put(Blocks.STRIPPED_DARK_OAK_LOG, ModBlocks.STRIPPED_ROTTING_DARK_OAK_LOG.get());
        output.put(Blocks.STRIPPED_PALE_OAK_LOG, ModBlocks.STRIPPED_ROTTING_PALE_OAK_LOG.get());
        output.put(Blocks.STRIPPED_MANGROVE_LOG, ModBlocks.STRIPPED_ROTTING_MANGROVE_LOG.get());
        output.put(Blocks.STRIPPED_POPLAR_LOG, ModBlocks.STRIPPED_ROTTING_POPLAR_LOG.get());
        output.put(Blocks.MANGROVE_ROOTS, Blocks.AIR);
        output.put(Blocks.MUDDY_MANGROVE_ROOTS, Blocks.MUD);

        return output;
    }

//    public static void INIT_MAP()
//    {
//        ROTTED_LOG_MAP = createLogMap();
//    }

    public static Block GET_BLOCK_FROM_MAP(Block bBlock)
    {
        return  ROTTED_LOG_MAP.getOrDefault(bBlock, Blocks.LAVA);
    }

    //using a 1 in x random chance to transform a log into a rotting log, so a higher number means it is more likely to happen
    public static final int DRY_WEATHER_ODDS_MULTIPLIER = 64;
    public static final int WET_WEATHER_ODDS_MULTIPLIER = 4;

    //how should water or rotting blocks affect the odds
    public static final int WATER_BLOCK_ODDS_DIVIDER = 2;

    //how many logs for area to be "crowded", and how far out are we checking?
    public static final int CROWDING_THRESHOLD = 4;
    public static final int CROWDING_RANGE_RADIUS = 5;

    //how should this effect the odds
    public static final int CROWDING_ODDS_DIVIDER = 16;

    public static final int NON_EXPOSED_ENDS_MULTIPLIER = 64;

    public static final int ADJACENT_CHECK_DIVIDER = 2;

    public static final Vec3i[] adjacentRottingLogList = {

            new Vec3i(0, -1, 0), new Vec3i(0, 1, 0),
            new Vec3i(-1, 0, 0), new Vec3i(1, 0, 0),
            new Vec3i(0, 0, -1), new Vec3i(0, 0, 1)
    };

    public static boolean shouldRotProgress(ServerLevel level, BlockPos pos, RandomSource rand, boolean shouldAdjacentBlocksHaveEffect, Direction.Axis axis)
    {
        int baseOdds = 4;


        //as one of the ends exposed?
        if(!(level.getBlockState(pos.relative(axis, 1)).is(Blocks.AIR)
        || level.getBlockState(pos.relative(axis, -1)).is(Blocks.AIR)))
            baseOdds = baseOdds * NON_EXPOSED_ENDS_MULTIPLIER;

        //is it raining?
        baseOdds = baseOdds * (level.getWeatherData().isRaining() ? WET_WEATHER_ODDS_MULTIPLIER : DRY_WEATHER_ODDS_MULTIPLIER);

        //is the area crowded?
        if(level.getBlockStates(AABB.ofSize(Vec3.atCenterOf(pos), CROWDING_RANGE_RADIUS*2, CROWDING_RANGE_RADIUS, CROWDING_RANGE_RADIUS*2))
                .filter(b->b.is(BlockTags.LOGS)).count() > CROWDING_THRESHOLD)
        {
            baseOdds = Math.max(baseOdds/CROWDING_ODDS_DIVIDER, 1);
        }
        //is there water or rotting logs adjacent?
        if(shouldAdjacentBlocksHaveEffect) {
            for (Vec3i adj : adjacentRottingLogList) {
                if (level.getBlockState(pos.offset(adj)).is(Blocks.WATER) || level.getBlockState(pos.offset(adj)).getBlock() instanceof RottingLogBlock) {
                    baseOdds = Math.max(baseOdds / ADJACENT_CHECK_DIVIDER, 1);
                }
            }
        }

        return rand.nextInt(baseOdds) == 0;
    }
}
