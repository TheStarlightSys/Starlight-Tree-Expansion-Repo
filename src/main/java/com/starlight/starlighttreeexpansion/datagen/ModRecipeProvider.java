package com.starlight.starlighttreeexpansion.datagen;

import com.starlight.starlighttreeexpansion.StarlightTreeExpansion;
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
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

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
                .pattern(" cc")
                .pattern(" sc").unlockedBy(ModTags.Items.WOOD_CHUNKS.toString(), has(ModTags.Items.WOOD_CHUNKS))
                .save(output);


    }
}
