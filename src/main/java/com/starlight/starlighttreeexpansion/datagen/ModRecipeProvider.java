package com.starlight.starlighttreeexpansion.datagen;

import com.starlight.starlighttreeexpansion.StarlightTreeExpansion;
import com.starlight.starlighttreeexpansion.block.ModBlocks;
import com.starlight.starlighttreeexpansion.item.ModItems;
import com.starlight.starlighttreeexpansion.tags.ModTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;

public class ModRecipeProvider extends RecipeProvider {
    protected ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes()
    {
        shaped(RecipeCategory.MISC, Items.STICK, 2).define('c', ModTags.Items.WOOD_CHUNKS)
                .pattern("c")
                .pattern("c").unlockedBy(ModTags.Items.WOOD_CHUNKS.toString(), has(ModTags.Items.WOOD_CHUNKS))
                .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stick_from_wood_chunks")));

        shaped(RecipeCategory.TOOLS, ModItems.WOOD_HANDAXE).define('c', ModTags.Items.WOOD_CHUNKS).define('s', Items.STICK)
                .pattern("cc")
                .pattern("sc").unlockedBy(ModTags.Items.WOOD_CHUNKS.toString(), has(ModTags.Items.WOOD_CHUNKS))
                .save(output);

        CobbledBlockFromChunkRecipe(ModBlocks.ACACIA_COBBLED_BLOCK.get(), ModItems.ACACIA_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.APPLE_COBBLED_BLOCK.get(), ModItems.APPLE_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.ORANGE_COBBLED_BLOCK.get(), ModItems.ORANGE_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.BIRCH_COBBLED_BLOCK.get(), ModItems.BIRCH_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.PALE_OAK_COBBLED_BLOCK.get(), ModItems.PALE_OAK_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.POPLAR_COBBLED_BLOCK.get(), ModItems.POPLAR_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.SPRUCE_COBBLED_BLOCK.get(), ModItems.SPRUCE_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.DARK_OAK_COBBLED_BLOCK.get(), ModItems.DARK_OAK_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.CHERRY_COBBLED_BLOCK.get(), ModItems.CHERRY_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.MANGROVE_COBBLED_BLOCK.get(), ModItems.MANGROVE_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.OAK_COBBLED_BLOCK.get(), ModItems.OAK_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.JUNGLE_COBBLED_BLOCK.get(), ModItems.JUNGLE_WOOD_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.WARPED_STEM_COBBLED_BLOCK.get(), ModItems.WARPED_STEM_CHUNK.get());
        CobbledBlockFromChunkRecipe(ModBlocks.CRIMSON_STEM_COBBLED_BLOCK.get(), ModItems.CRIMSON_STEM_CHUNK.get());

    }
    void CobbledBlockFromChunkRecipe(Block cobbled, Item chunk)
    {
        shaped(RecipeCategory.TOOLS, cobbled).define('c', chunk)
                .pattern("cc")
                .pattern("cc").unlockedBy(chunk.toString(), has(chunk))
                .save(output);
    }
}
