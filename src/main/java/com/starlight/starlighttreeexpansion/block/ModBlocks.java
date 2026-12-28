package com.starlight.starlighttreeexpansion.block;

import com.starlight.starlighttreeexpansion.StarlightTreeExpansion;
import com.starlight.starlighttreeexpansion.block.custom.RottingLogBlock;
import com.starlight.starlighttreeexpansion.block.custom.SeedlingBlock;
import com.starlight.starlighttreeexpansion.item.ModItems;
import com.starlight.starlighttreeexpansion.worldgen.tree.ModTreeGrower;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(StarlightTreeExpansion.MOD_ID);

    //common properties
    private static final float stdStrength = 1.5f;
    private static final float stdExplosionResist = 1.5f;

    public static final DeferredBlock<Block> APPLE_COBBLED_BLOCK = registerFuelBlock("apple_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "apple_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> PALE_OAK_COBBLED_BLOCK = registerFuelBlock("pale_oak_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "pale_oak_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> POPLAR_COBBLED_BLOCK = registerFuelBlock("poplar_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "poplar_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> ORANGE_COBBLED_BLOCK = registerFuelBlock("orange_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "orange_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> MANGROVE_COBBLED_BLOCK = registerFuelBlock("mangrove_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "mangrove_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> OAK_COBBLED_BLOCK = registerFuelBlock("oak_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "oak_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> SPRUCE_COBBLED_BLOCK = registerFuelBlock("spruce_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "spruce_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> WARPED_STEM_COBBLED_BLOCK = registerFuelBlock("warped_stem_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "warped_stem_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STEM)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> ACACIA_COBBLED_BLOCK = registerFuelBlock("acacia_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "acacia_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> BIRCH_COBBLED_BLOCK = registerFuelBlock("birch_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "birch_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> CHERRY_COBBLED_BLOCK = registerFuelBlock("cherry_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "cherry_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> CRIMSON_STEM_COBBLED_BLOCK = registerFuelBlock("crimson_stem_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "crimson_stem_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STEM)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> DARK_OAK_COBBLED_BLOCK = registerFuelBlock("dark_oak_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "dark_oak_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> JUNGLE_COBBLED_BLOCK = registerFuelBlock("jungle_cobbled_block",
            () -> new Block(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "jungle_cobbled_block")))
                    .strength(stdStrength, stdExplosionResist)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.WOOD)), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);


    public static final DeferredBlock<Block> ORANGE_LOG = registerFuelBlock("orange_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "orange_log")))
            ), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);


    public static final DeferredBlock<Block> ORANGE_WOOD = registerFuelBlock("orange_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "orange_wood")))
            ), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);


    public static final DeferredBlock<Block> STRIPPED_ORANGE_LOG = registerFuelBlock("stripped_orange_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_orange_log")))
            ), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);


    public static final DeferredBlock<Block> STRIPPED_ORANGE_WOOD = registerFuelBlock("stripped_orange_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_orange_wood")))
            ), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> ORANGE_PLANKS = registerFuelBlock("orange_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "orange_planks")))
            )
            {

                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;

                }
            }, ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);




    public static final DeferredBlock<Block> APPLE_LOG = registerFuelBlock("apple_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "apple_log")))
            ), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);


    public static final DeferredBlock<Block> APPLE_WOOD = registerFuelBlock("apple_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "apple_wood")))
            ), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);


    public static final DeferredBlock<Block> STRIPPED_APPLE_LOG = registerFuelBlock("stripped_apple_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_apple_log")))
            ), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);


    public static final DeferredBlock<Block> STRIPPED_APPLE_WOOD = registerFuelBlock("stripped_apple_wood",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_apple_wood")))
            ), ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);

    public static final DeferredBlock<Block> APPLE_PLANKS = registerFuelBlock("apple_planks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "apple_planks")))
            )
            {

                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;

                }
            }, ContextIntProviders.COOKING_TIME_WOOD_BLOCKS);


    public static final DeferredBlock<Block> ORANGE_LEAVES = registerFuelBlock("orange_leaves",
            () -> new TintedParticleLeavesBlock(0.005f, BlockBehaviour.Properties.of().noOcclusion().mapColor(MapColor.GRASS).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(ModBlocks::never).ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(ModBlocks::never)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "orange_leaves")))
            )
            {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;

                }
            }, ContextIntProviders.COOKING_TIME_WOOD_ITEMS_SMALL);

    public static final DeferredBlock<Block> APPLE_LEAVES = registerFuelBlock("apple_leaves",
            () -> new TintedParticleLeavesBlock(0.005f, BlockBehaviour.Properties.of().noOcclusion().mapColor(MapColor.GRASS).strength(0.2F).randomTicks().sound(SoundType.GRASS).noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(ModBlocks::never).ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(ModBlocks::never)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "apple_leaves"))))
            {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;
                }
            }, ContextIntProviders.COOKING_TIME_WOOD_ITEMS_SMALL);


    public static final DeferredBlock<Block> ORANGE_SAPLING = registerBlock("orange_sapling",
            () -> new SaplingBlock(ModTreeGrower.ORANGE, BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "orange_sapling")))));


    public static final DeferredBlock<Block> JUNGLE_SEEDLING = BLOCKS.register("jungle_seedling",
            () -> new SeedlingBlock(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision().noLootTable()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "jungle_seedling"))))
            {
                @Override
                public int getMinLightLevel()
                {
                    return 12;
                }
                @Override
                public float getMinTemperature()
                {
                    return 0.8f;
                }
                @Override
                public Block getSapling()
                {
                    return Blocks.JUNGLE_SAPLING;
                }
            });

    public static final DeferredBlock<Block> POPLAR_SEEDLING = BLOCKS.register("poplar_seedling",
            () -> new SeedlingBlock(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision().noLootTable()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "poplar_seedling"))))
            {
                @Override
                public int getMinLightLevel()
                {
                    return 8;
                }
                @Override
                public float getMinTemperature()
                {
                    return 0.333f;
                }
                @Override
                public Block getSapling()
                {
                    return Blocks.JUNGLE_SAPLING;
                }
            });



    public static final DeferredBlock<Block> PALE_OAK_SEEDLING = BLOCKS.register("pale_oak_seedling",
            () -> new SeedlingBlock(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision().noLootTable()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "pale_oak_seedling"))))
            {
                @Override
                public int getMinLightLevel()
                {
                    return 10;
                }
                @Override
                public float getMinTemperature()
                {
                    return 0.5f;
                }
                @Override
                public Block getSapling()
                {
                    return Blocks.PALE_OAK_SAPLING;
                }
            });



    public static final DeferredBlock<Block> ACACIA_SEEDLING = BLOCKS.register("acacia_seedling",
            () -> new SeedlingBlock(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision().noLootTable()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "acacia_seedling")))
                    )
            {
                @Override
                public int getMinLightLevel()
                {
                    return 10;
                }
                @Override
                public float getMinTemperature()
                {
                    return 0.6f;
                }
                @Override
                public Block getSapling()
                {
                    return Blocks.ACACIA_SAPLING;
                }
            });

    public static final DeferredBlock<Block> ORANGE_SEEDLING = BLOCKS.register("orange_seedling",
            () -> new SeedlingBlock(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision().noLootTable()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "orange_seedling"))))
            {
                @Override
                public int getMinLightLevel()
                {
                    return 12;
                }
                @Override
                public float getMinTemperature()
                {
                    return 0.75f;
                }
                @Override
                public Block getSapling()
                {
                    return ModBlocks.ORANGE_SAPLING.get();
                }
            });

    public static final DeferredBlock<Block> SPRUCE_SEEDLING = BLOCKS.register("spruce_seedling",
            () -> new SeedlingBlock(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision().noLootTable()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "spruce_seedling"))))
            {
                @Override
                public int getMinLightLevel()
                {
                    return 7;
                }
                @Override
                public float getMinTemperature()
                {
                    return -1f;
                }
                @Override
                public Block getSapling()
                {
                    return Blocks.SPRUCE_SAPLING;
                }
                @Override
                protected boolean mayPlaceOn(BlockState pState, BlockGetter pLevel, BlockPos pPos) {
                    return pState.is(Blocks.DIRT) || pState.is(Blocks.FARMLAND) || pState.is(Blocks.PODZOL) || pState.is(Blocks.GRASS_BLOCK);
                }
            });

    public static final DeferredBlock<Block> BIRCH_SEEDLING = BLOCKS.register("birch_seedling",
            () -> new SeedlingBlock(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision().noLootTable()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "birch_seedling"))))
            {
                @Override
                public int getMinLightLevel()
                {
                    return 7;
                }
                @Override
                public float getMinTemperature()
                {
                    return -0.5f;
                }
                @Override
                public Block getSapling()
                {
                    return Blocks.BIRCH_SAPLING;
                }
            });

    public static final DeferredBlock<Block> CHERRY_SEEDLING = BLOCKS.register("cherry_seedling",
            () -> new SeedlingBlock(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision().noLootTable()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "cherry_seedling"))))
            {
                @Override
                public int getMinLightLevel()
                {
                    return 8;
                }
                @Override
                public float getMinTemperature()
                {
                    return -0.5f;
                }
                @Override
                public Block getSapling()
                {
                    return Blocks.CHERRY_SAPLING;
                }
            });


    public static final DeferredBlock<Block> OAK_SEEDLING = BLOCKS.register("oak_seedling",
            () -> new SeedlingBlock(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision().noLootTable()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "oak_seedling"))))
            {
                @Override
                public int getMinLightLevel()
                {
                    return 7;
                }
                @Override
                public float getMinTemperature()
                {
                    return -0.5f;
                }
                @Override
                public Block getSapling()
                {
                    return Blocks.OAK_SAPLING;
                }
            });

    public static final DeferredBlock<Block> DARK_OAK_SEEDLING = BLOCKS.register("dark_oak_seedling",
            () -> new SeedlingBlock(BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision().noLootTable()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "dark_oak_seedling"))))
            {
                @Override
                public int getMinLightLevel()
                {
                    return 5;
                }
                @Override
                public float getMinTemperature()
                {
                    return -1f;
                }
                @Override
                public Block getSapling()
                {
                    return Blocks.DARK_OAK_SAPLING;
                }
            });


    public static final DeferredBlock<Block> APPLE_SAPLING = registerFuelBlock("apple_sapling",
            () -> new SaplingBlock(ModTreeGrower.APPLE, BlockBehaviour.Properties.of().randomTicks().pushReaction(PushReaction.POPPED).instabreak().noCollision()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "apple_sapling")))), ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL);


    //rotting logs
    public static final DeferredBlock<Block> ROTTING_APPLE_LOG = BLOCKS.register("rotting_apple_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_apple_log")))));


    public static final DeferredBlock<Block> ROTTING_ORANGE_LOG = BLOCKS.register("rotting_orange_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_orange_log")))));


    public static final DeferredBlock<Block> ROTTING_OAK_LOG = BLOCKS.register("rotting_oak_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_oak_log")))));


    public static final DeferredBlock<Block> ROTTING_SPRUCE_LOG = BLOCKS.register("rotting_spruce_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_spruce_log")))));


    public static final DeferredBlock<Block> ROTTING_BIRCH_LOG = BLOCKS.register("rotting_birch_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_birch_log")))));


    public static final DeferredBlock<Block> ROTTING_JUNGLE_LOG = BLOCKS.register("rotting_jungle_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_jungle_log")))));


    public static final DeferredBlock<Block> ROTTING_ACACIA_LOG = BLOCKS.register("rotting_acacia_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_acacia_log")))));


    public static final DeferredBlock<Block> ROTTING_CHERRY_LOG = BLOCKS.register("rotting_cherry_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_cherry_log")))));



    public static final DeferredBlock<Block> ROTTING_DARK_OAK_LOG = BLOCKS.register("rotting_dark_oak_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_dark_oak_log")))));


    public static final DeferredBlock<Block> ROTTING_PALE_OAK_LOG = BLOCKS.register("rotting_pale_oak_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_pale_oak_log")))));


    public static final DeferredBlock<Block> ROTTING_MANGROVE_LOG = BLOCKS.register("rotting_mangrove_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_mangrove_log")))));



    public static final DeferredBlock<Block> ROTTING_POPLAR_LOG = BLOCKS.register("rotting_poplar_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rotting_poplar_log")))));

    /*
        //stripped logs, degrade much faster
        */
    public static final DeferredBlock<Block> STRIPPED_ROTTING_APPLE_LOG = BLOCKS.register("stripped_rotting_apple_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_apple_log")
                            )
                    )
            )
    );


    public static final DeferredBlock<Block> STRIPPED_ROTTING_ORANGE_LOG = BLOCKS.register("stripped_rotting_orange_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_orange_log")))));


    public static final DeferredBlock<Block> STRIPPED_ROTTING_OAK_LOG = BLOCKS.register("stripped_rotting_oak_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_oak_log")))));


    public static final DeferredBlock<Block> STRIPPED_ROTTING_SPRUCE_LOG = BLOCKS.register("stripped_rotting_spruce_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_spruce_log")))));


    public static final DeferredBlock<Block> STRIPPED_ROTTING_BIRCH_LOG = BLOCKS.register("stripped_rotting_birch_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_birch_log")))));


    public static final DeferredBlock<Block> STRIPPED_ROTTING_JUNGLE_LOG = BLOCKS.register("stripped_rotting_jungle_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_jungle_log")))));


    public static final DeferredBlock<Block> STRIPPED_ROTTING_ACACIA_LOG = BLOCKS.register("stripped_rotting_acacia_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_acacia_log")))));


    public static final DeferredBlock<Block> STRIPPED_ROTTING_CHERRY_LOG = BLOCKS.register("stripped_rotting_cherry_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_cherry_log")))));



    public static final DeferredBlock<Block> STRIPPED_ROTTING_DARK_OAK_LOG = BLOCKS.register("stripped_rotting_dark_oak_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_dark_oak_log")))));


    public static final DeferredBlock<Block> STRIPPED_ROTTING_PALE_OAK_LOG = BLOCKS.register("stripped_rotting_pale_oak_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_pale_oak_log")))));

    public static final DeferredBlock<Block> STRIPPED_ROTTING_MANGROVE_LOG = BLOCKS.register("stripped_rotting_mangrove_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "rstripped_otting_mangrove_log")))));


    public static final DeferredBlock<Block> STRIPPED_ROTTING_POPLAR_LOG = BLOCKS.register("stripped_rotting_poplar_log",
            ()-> new RottingLogBlock(BlockBehaviour.Properties.of().instabreak().pushReaction(PushReaction.POPPED).noOcclusion().ignitedByLava().sound(SoundType.MANGROVE_ROOTS)
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, "stripped_rotting_poplar_log")))));



    public static void register(IEventBus pEventBus){
        BLOCKS.register(pEventBus);
    }


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T>block){
        DeferredBlock<T> toReturn = BLOCKS.register(name,block);
        registerBlockItem(name,toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block){
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, name)))));
    }

    private static <T extends Block> DeferredBlock<T> registerFuelBlock(String name, Supplier<T> block, ResourceKey<ContextIntProvider>  burnTime){
        DeferredBlock<T> toReturn = BLOCKS.register(name,block);

        registerFuelBlockItem(name, toReturn, burnTime);
        return toReturn;
    }
    private static <T extends Block> void registerFuelBlockItem(String name, DeferredBlock<T> block, ResourceKey<ContextIntProvider> burnTime) {

        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().useBlockDescriptionPrefix().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(StarlightTreeExpansion.MOD_ID, name))).cookingFuel(burnTime)));
    }


    public static Boolean never(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    public static Boolean always(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return true;
    }

}
