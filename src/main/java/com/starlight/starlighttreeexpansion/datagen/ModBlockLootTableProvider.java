package com.starlight.starlighttreeexpansion.datagen;

import com.starlight.starlighttreeexpansion.block.ModBlocks;
import com.starlight.starlighttreeexpansion.item.ModItems;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.UniformContainerBase;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {

    public ModBlockLootTableProvider(LootTableSubProvider.Context output)
    {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
    }

    @Override
    protected void generate() {

         this.dropOther(ModBlocks.ROTTING_OAK_LOG.get(), ModItems.OAK_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_OAK_LOG.get(), ModItems.OAK_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.ROTTING_DARK_OAK_LOG.get(), ModItems.DARK_OAK_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_DARK_OAK_LOG.get(), ModItems.DARK_OAK_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.ROTTING_SPRUCE_LOG.get(), ModItems.SPRUCE_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_SPRUCE_LOG.get(), ModItems.SPRUCE_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.ROTTING_BIRCH_LOG.get(), ModItems.BIRCH_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_BIRCH_LOG.get(), ModItems.BIRCH_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.ROTTING_APPLE_LOG.get(), ModItems.APPLE_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_APPLE_LOG.get(), ModItems.APPLE_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.STRIPPED_ROTTING_ORANGE_LOG.get(), ModItems.ORANGE_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.ROTTING_ORANGE_LOG.get(), ModItems.ORANGE_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.ROTTING_JUNGLE_LOG.get(), ModItems.JUNGLE_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_JUNGLE_LOG.get(), ModItems.JUNGLE_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.ROTTING_ACACIA_LOG.get(), ModItems.ACACIA_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_ACACIA_LOG.get(), ModItems.ACACIA_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.ROTTING_CHERRY_LOG.get(), ModItems.CHERRY_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_CHERRY_LOG.get(), ModItems.CHERRY_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.ROTTING_MANGROVE_LOG.get(), ModItems.MANGROVE_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_MANGROVE_LOG.get(), ModItems.MANGROVE_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.ROTTING_PALE_OAK_LOG.get(), ModItems.PALE_OAK_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_PALE_OAK_LOG.get(), ModItems.PALE_OAK_WOOD_CHUNK.get());

          this.dropOther(ModBlocks.ROTTING_POPLAR_LOG.get(), ModItems.POPLAR_WOOD_CHUNK.get());
          this.dropOther(ModBlocks.STRIPPED_ROTTING_POPLAR_LOG.get(), ModItems.POPLAR_WOOD_CHUNK.get());

//        //block models
        this.dropSelf(ModBlocks.PALE_OAK_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.POPLAR_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.APPLE_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.ORANGE_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.MANGROVE_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.OAK_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.SPRUCE_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.WARPED_STEM_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.ACACIA_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.BIRCH_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.CHERRY_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.CRIMSON_STEM_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.DARK_OAK_COBBLED_BLOCK.get());
        this.dropSelf(ModBlocks.JUNGLE_COBBLED_BLOCK.get());


        this.dropOtherMultipleExactNoFortune(ModBlocks.STRIPPED_APPLE_LOG.get(), ModItems.APPLE_WOOD_CHUNK.get(), 4);
        this.dropOtherMultipleExactNoFortune(ModBlocks.APPLE_LOG.get(), ModItems.APPLE_WOOD_CHUNK.get(), 4);
        this.dropOtherMultipleExactNoFortune(ModBlocks.APPLE_WOOD.get(), ModItems.APPLE_WOOD_CHUNK.get(), 4);
        this.dropOtherMultipleExactNoFortune(ModBlocks.STRIPPED_APPLE_WOOD.get(), ModItems.APPLE_WOOD_CHUNK.get(), 4);


        this.dropOtherMultipleExactNoFortune(ModBlocks.STRIPPED_ORANGE_LOG.get(), ModItems.ORANGE_WOOD_CHUNK.get(), 4);
        this.dropOtherMultipleExactNoFortune(ModBlocks.ORANGE_LOG.get(), ModItems.ORANGE_WOOD_CHUNK.get(), 4);
        this.dropOtherMultipleExactNoFortune(ModBlocks.ORANGE_WOOD.get(), ModItems.ORANGE_WOOD_CHUNK.get(), 4);
        this.dropOtherMultipleExactNoFortune(ModBlocks.STRIPPED_ORANGE_WOOD.get(), ModItems.ORANGE_WOOD_CHUNK.get(), 4);

        this.dropSelf(ModBlocks.ORANGE_PLANKS.get());
        this.dropSelf(ModBlocks.APPLE_PLANKS.get());

        this.dropSelf(ModBlocks.ORANGE_SAPLING.get());
        this.dropSelf(ModBlocks.APPLE_SAPLING.get());
        
//        blockModels.createCrossBlockWithDefaultItem(ModBlocks.PALE_OAK_SEEDLING.get(), BlockModelGenerators.PlantType.TINTED);
//        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.CHERRY_SEEDLING.get());
//        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.JUNGLE_SEEDLING.get());
//        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.ACACIA_SEEDLING.get());
//        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.ORANGE_SEEDLING.get());
//        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.SPRUCE_SEEDLING.get());
//        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.BIRCH_SEEDLING.get());
//        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.OAK_SEEDLING.get());
//        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.DARK_OAK_SEEDLING.get());
//        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.POPLAR_SEEDLING.get());

        dropSelf(ModBlocks.ACACIA_COBBLED_BLOCK.get());
        dropSelf(ModBlocks.ACACIA_COBBLED_BLOCK.get());
        add(ModBlocks.ORANGE_LEAVES.get(), createFruitedLeavesDrops(ModBlocks.ORANGE_LEAVES.get(), ModItems.ORANGE_ITEM.get(), ModBlocks.ORANGE_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(ModBlocks.APPLE_LEAVES.get(), createFruitedLeavesDrops(ModBlocks.APPLE_LEAVES.get(), Items.APPLE, ModBlocks.APPLE_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }

    protected LootTable.Builder createFruitedLeavesDrops(Block original, Item fruit, Block sapling, float... saplingChances) {
        return this.createLeavesDrops(original, sapling, saplingChances).withPool(((LootPool.Builder)LootPool.lootPool().setRolls(ContextIntProviders.exactly(1)).when(doesNotHaveShearsOrSilkTouch())).add((LootPoolEntryContainer.Builder)((UniformContainerBase.Builder)this.applyExplosionCondition(original, LootItem.lootTableItem(fruit))).when(BonusLevelTableCondition.bonusLevelFlatChance(this.enchantments.getOrThrow(Enchantments.FORTUNE), new float[]{0.005F, 0.0055555557F, 0.00625F, 0.008333334F, 0.025F}))));
    }

    private LootItemCondition.Builder hasShearsOrSilkTouch() {
        return (new AnyOfCondition.Builder(new LootItemCondition.Builder[0])).or(this.hasShears()).or(this.hasSilkTouch());
    }

    private LootItemCondition.Builder doesNotHaveShearsOrSilkTouch() {
        return this.hasShearsOrSilkTouch().invert();
    }

    protected void dropOtherMultipleExactNoFortune(Block block, ItemLike drop, int count) {

        this.add(block, createSelfDropDispatchTable(block, this.hasCorrectTool(ItemTags.AXES), (LootPoolEntryContainer.Builder)this.applyExplosionDecay(block, ((UniformContainerBase.Builder)LootItem.lootTableItem(drop).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(count)))))));

    }

    protected Holder<LootItemCondition> hasCorrectTool(TagKey<Item> toolTag)
    {
        return Holder.direct(MatchTool.toolMatches(ItemPredicate.Builder.item().of(items, toolTag)).build());
    }

}

