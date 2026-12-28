package com.starlight.starlighttreeexpansion.datagen;

import com.starlight.starlighttreeexpansion.StarlightTreeExpansion;
import com.starlight.starlighttreeexpansion.block.ModBlocks;
import com.starlight.starlighttreeexpansion.tags.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider)
    {
        super(pOutput, pLookupProvider, StarlightTreeExpansion.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(BlockTags.SAPLINGS)
                .add(ModBlocks.APPLE_SAPLING.key())
                .add(ModBlocks.ORANGE_SAPLING.key());

        tag(BlockTags.LOGS)
                .add(ModBlocks.APPLE_LOG.key())
                .add(ModBlocks.ORANGE_LOG.key());

        tag(BlockTags.LEAVES)
                .add(ModBlocks.APPLE_LEAVES.key())
                .add(ModBlocks.ORANGE_LEAVES.key());

        tag(ModTags.Blocks.DEGRADABLE_BLOCKS)
        .add(
                ModBlocks.APPLE_LOG.key(),
                ModBlocks.ORANGE_LOG.key(),
                ModBlocks.STRIPPED_APPLE_LOG.key(),
                ModBlocks.STRIPPED_ORANGE_LOG.key(),
                BuiltInRegistries.BLOCK.getResourceKey(Blocks.OAK_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.SPRUCE_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.BIRCH_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.JUNGLE_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.ACACIA_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.CHERRY_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.DARK_OAK_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.PALE_OAK_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.MANGROVE_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.POPLAR_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.STRIPPED_OAK_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.STRIPPED_SPRUCE_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.STRIPPED_BIRCH_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.STRIPPED_JUNGLE_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.STRIPPED_ACACIA_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.STRIPPED_CHERRY_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.STRIPPED_DARK_OAK_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.STRIPPED_PALE_OAK_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.STRIPPED_MANGROVE_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.STRIPPED_POPLAR_LOG).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.MANGROVE_ROOTS).get(),
                BuiltInRegistries.BLOCK.getResourceKey (Blocks.MUDDY_MANGROVE_ROOTS).get()


        );
    }
}
