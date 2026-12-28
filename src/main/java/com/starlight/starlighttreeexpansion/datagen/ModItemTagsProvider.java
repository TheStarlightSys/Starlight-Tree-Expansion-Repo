package com.starlight.starlighttreeexpansion.datagen;

import com.starlight.starlighttreeexpansion.StarlightTreeExpansion;
import com.starlight.starlighttreeexpansion.item.ModItems;
import com.starlight.starlighttreeexpansion.tags.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider
{
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, StarlightTreeExpansion.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        tag(ItemTags.AXES)
                .add(ModItems.WOOD_HANDAXE.key());


        tag(ModTags.Items.WOOD_CHUNKS)
                .add(ModItems.ACACIA_WOOD_CHUNK.key())
                .add(ModItems.APPLE_WOOD_CHUNK.key())
                .add(ModItems.BIRCH_WOOD_CHUNK.key())
                .add(ModItems.PALE_OAK_WOOD_CHUNK.key())
                .add(ModItems.POPLAR_WOOD_CHUNK.key())
                .add(ModItems.SPRUCE_WOOD_CHUNK.key())
                .add(ModItems.DARK_OAK_WOOD_CHUNK.key())
                .add(ModItems.CHERRY_WOOD_CHUNK.key())
                .add(ModItems.MANGROVE_WOOD_CHUNK.key())
                .add(ModItems.OAK_WOOD_CHUNK.key())
                .add(ModItems.ORANGE_WOOD_CHUNK.key())
                .add(ModItems.JUNGLE_WOOD_CHUNK.key());

    }
}
