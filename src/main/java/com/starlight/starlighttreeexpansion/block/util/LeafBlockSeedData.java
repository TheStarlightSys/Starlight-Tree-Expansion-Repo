package com.starlight.starlighttreeexpansion.block.util;

import com.starlight.starlighttreeexpansion.block.ModBlocks;
import com.starlight.starlighttreeexpansion.item.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashMap;
import java.util.Map;

public record LeafBlockSeedData(Item pSeedItem, int pSpawnChances) {

    public static LeafBlockSeedData getSeedDataFromSheet(BlockState pState)
    {
        return LEAF_DROPS.get(pState.getBlock());
    }

    public static final HashMap<Block, LeafBlockSeedData> LEAF_DROPS = createLeafDropMap();

    private static HashMap<Block, LeafBlockSeedData> createLeafDropMap() {
        HashMap<Block, LeafBlockSeedData> toReturn = new HashMap<Block, LeafBlockSeedData>(13);

        toReturn.put(Blocks.OAK_LEAVES, new LeafBlockSeedData(ModItems.ACORN.get(), 32));
        toReturn.put(Blocks.PALE_OAK_LEAVES,  new LeafBlockSeedData(ModItems.PALE_ACORN.get(), 32));
        toReturn.put(Blocks.DARK_OAK_LEAVES,  new LeafBlockSeedData(ModItems.DARK_ACORN.get(), 32));
        toReturn.put(Blocks.SPRUCE_LEAVES,  new LeafBlockSeedData(ModItems.SPRUCE_PINECONE.get(), 64));
        toReturn.put(Blocks.BIRCH_LEAVES,  new LeafBlockSeedData(ModItems.BIRCH_CATKIN.get(), 32));
        toReturn.put(Blocks.JUNGLE_LEAVES,  new LeafBlockSeedData(ModItems.JUNGLE_SEED_POD.get(), 72));
        toReturn.put(Blocks.ACACIA_LEAVES,  new LeafBlockSeedData(ModItems.ACACIA_SEED_POD.get(), 96));
        toReturn.put(Blocks.ORANGE_POPLAR_LEAVES,  new LeafBlockSeedData(ModItems.POPLAR_SEED.get(), 48));
        toReturn.put(Blocks.RED_POPLAR_LEAVES,  new LeafBlockSeedData(ModItems.POPLAR_SEED.get(), 48));
        toReturn.put(Blocks.YELLOW_POPLAR_LEAVES,  new LeafBlockSeedData(ModItems.POPLAR_SEED.get(), 48));
        toReturn.put(ModBlocks.APPLE_LEAVES.get(),  new LeafBlockSeedData(Items.APPLE, 96));
        toReturn.put(ModBlocks.ORANGE_LEAVES.get(),  new LeafBlockSeedData(ModItems.ORANGE_ITEM.get(), 96));

        return toReturn;
    }

    public static final HashMap<Item, Block> SEED_SAPLING_MAP = createSeedSaplingMap();

    private static HashMap<Item, Block> createSeedSaplingMap()
    {
        HashMap<Item, Block> toReturn = new HashMap<Item, Block>(13);

        toReturn.put(ModItems.ACORN.get(), ModBlocks.OAK_SEEDLING.get());
        toReturn.put(ModItems.DARK_ACORN.get(), ModBlocks.DARK_OAK_SEEDLING.get());
        toReturn.put(ModItems.PALE_ACORN.get(), ModBlocks.PALE_OAK_SEEDLING.get());
        toReturn.put(ModItems.POPLAR_SEED.get(), ModBlocks.POPLAR_SEEDLING.get());
        toReturn.put(ModItems.BIRCH_SEED.get(), ModBlocks.BIRCH_SEEDLING.get());
        toReturn.put(ModItems.ACACIA_SEED.get(), ModBlocks.ACACIA_SEEDLING.get());
        toReturn.put(ModItems.CHERRY_SEED.get(), ModBlocks.CHERRY_SEEDLING.get());
        toReturn.put(ModItems.JUNGLE_SEED.get(), ModBlocks.JUNGLE_SEEDLING.get());
        toReturn.put(ModItems.SPRUCE_SEED.get(), ModBlocks.SPRUCE_SEEDLING.get());
        toReturn.put(ModItems.ORANGE_SEED.get(), ModBlocks.ORANGE_SEEDLING.get());
        toReturn.put(ModItems.APPLE_SEED.get(), ModBlocks.APPLE_SAPLING.get());

        return toReturn;
    }






//        output.put(Blocks.MANGROVE_LOG, ModBlocks.ROTTING_MANGROVE_LOG.get());
//        output.put(Blocks.POPLAR_LOG, ModBlocks.ROTTING_POPLAR_LOG.get());

}
