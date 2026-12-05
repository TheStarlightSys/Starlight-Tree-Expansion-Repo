package com.starlight.starlighttreeexpansion.datagen;

import com.mojang.math.Quadrant;
import com.starlight.starlighttreeexpansion.StarlightTreeExpansion;
import com.starlight.starlighttreeexpansion.block.ModBlocks;
import com.starlight.starlighttreeexpansion.block.custom.RottingLogBlock;
import com.starlight.starlighttreeexpansion.block.custom.SeedlingBlock;
import com.starlight.starlighttreeexpansion.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.Optional;

import static net.minecraft.client.data.models.BlockModelGenerators.*;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, StarlightTreeExpansion.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels)
    {
        createrottingLogBlockWithTextureSet(blockModels, ModBlocks.ROTTING_OAK_LOG.get(), "rotting_oak_log", "rotting_oak_log_top", "rotting_oak_log_inner");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_SPRUCE_LOG.get(), "minecraft:block/spruce_log", "minecraft:block/spruce_log_top", "minecraft:block/stripped_spruce_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_BIRCH_LOG.get(), "minecraft:block/birch_log", "minecraft:block/birch_log_top", "minecraft:block/stripped_birch_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_JUNGLE_LOG.get(), "minecraft:block/jungle_log", "minecraft:block/jungle_log_top", "minecraft:block/stripped_jungle_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_ACACIA_LOG.get(), "minecraft:block/acacia_log", "minecraft:block/acacia_log_top", "minecraft:block/stripped_acacia_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_CHERRY_LOG.get(), "minecraft:block/cherry_log", "minecraft:block/cherry_log_top", "minecraft:block/stripped_cherry_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_APPLE_LOG.get(), "starlighttreeexpansion:block/apple_log", "starlighttreeexpansion:block/apple_log_top", "starlighttreeexpansion:block/stripped_apple_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_ORANGE_LOG.get(), "starlighttreeexpansion:block/orange_log", "starlighttreeexpansion:block/orange_log_top", "starlighttreeexpansion:block/stripped_orange_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_DARK_OAK_LOG.get(), "minecraft:block/dark_oak_log", "minecraft:block/dark_oak_log_top", "minecraft:block/stripped_dark_oak_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_PALE_OAK_LOG.get(), "minecraft:block/pale_oak_log", "minecraft:block/pale_oak_log_top", "minecraft:block/stripped_pale_oak_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_MANGROVE_LOG.get(), "minecraft:block/mangrove_log", "minecraft:block/mangrove_log_top", "minecraft:block/stripped_mangrove_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.ROTTING_POPLAR_LOG.get(), "minecraft:block/poplar_log", "minecraft:block/poplar_log_top", "minecraft:block/stripped_poplar_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_APPLE_LOG.get(), "starlighttreeexpansion:block/stripped_apple_log", "starlighttreeexpansion:block/stripped_apple_log_top", "starlighttreeexpansion:block/stripped_apple_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_ORANGE_LOG.get(), "starlighttreeexpansion:block/stripped_orange_log", "starlighttreeexpansion:block/stripped_orange_log_top", "starlighttreeexpansion:block/stripped_orange_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_OAK_LOG.get(), "minecraft:block/stripped_oak_log", "minecraft:block/stripped_oak_log_top", "minecraft:block/stripped_oak_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_SPRUCE_LOG.get(), "minecraft:block/stripped_spruce_log", "minecraft:block/stripped_spruce_log_top", "minecraft:block/stripped_spruce_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_BIRCH_LOG.get(), "minecraft:block/stripped_birch_log", "minecraft:block/stripped_birch_log_top", "minecraft:block/stripped_birch_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_JUNGLE_LOG.get(), "minecraft:block/stripped_jungle_log", "minecraft:block/stripped_jungle_log_top", "minecraft:block/stripped_jungle_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_ACACIA_LOG.get(), "minecraft:block/stripped_acacia_log", "minecraft:block/stripped_acacia_log_top", "minecraft:block/stripped_acacia_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_CHERRY_LOG.get(), "minecraft:block/stripped_cherry_log", "minecraft:block/stripped_cherry_log_top", "minecraft:block/stripped_cherry_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_DARK_OAK_LOG.get(), "minecraft:block/stripped_dark_oak_log", "minecraft:block/stripped_dark_oak_log_top", "minecraft:block/stripped_dark_oak_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_PALE_OAK_LOG.get(), "minecraft:block/stripped_pale_oak_log", "minecraft:block/stripped_pale_oak_log_top", "minecraft:block/stripped_pale_oak_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_MANGROVE_LOG.get(), "minecraft:block/stripped_mangrove_log", "minecraft:block/stripped_mangrove_log_top", "minecraft:block/stripped_mangrove_log");
        createrottingLogBlockWithItem(blockModels,  ModBlocks.STRIPPED_ROTTING_POPLAR_LOG.get(), "minecraft:block/stripped_poplar_log", "minecraft:block/stripped_poplar_log_top", "minecraft:block/stripped_poplar_log");

        //block models
        blockModels.createTrivialCube(ModBlocks.APPLE_COBBLED_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.ORANGE_COBBLED_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.MANGROVE_COBBLED_BLOCK.get());

        blockModels.createTrivialCube(ModBlocks.OAK_COBBLED_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.SPRUCE_COBBLED_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.WARPED_STEM_COBBLED_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.ACACIA_COBBLED_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.BIRCH_COBBLED_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.CHERRY_COBBLED_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.CRIMSON_STEM_COBBLED_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.DARK_OAK_COBBLED_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.JUNGLE_COBBLED_BLOCK.get());


        blockModels.woodProvider(ModBlocks.STRIPPED_APPLE_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_APPLE_LOG.get()).wood(ModBlocks.STRIPPED_APPLE_WOOD.get());
        blockModels.woodProvider(ModBlocks.APPLE_LOG.get()).logWithHorizontal(ModBlocks.APPLE_LOG.get()).wood(ModBlocks.APPLE_WOOD.get());

        blockModels.woodProvider(ModBlocks.STRIPPED_ORANGE_LOG.get()).logWithHorizontal(ModBlocks.STRIPPED_ORANGE_LOG.get()).wood(ModBlocks.STRIPPED_ORANGE_WOOD.get());
        blockModels.woodProvider(ModBlocks.ORANGE_LOG.get()).logWithHorizontal(ModBlocks.ORANGE_LOG.get()).wood(ModBlocks.ORANGE_WOOD.get());

        blockModels.createTrivialCube(ModBlocks.ORANGE_PLANKS.get());
        blockModels.createTrivialCube(ModBlocks.APPLE_PLANKS.get());
        blockModels.createTintedLeaves(ModBlocks.ORANGE_LEAVES.get(), TexturedModel.LEAVES, -12012264);
        blockModels.createTintedLeaves(ModBlocks.APPLE_LEAVES.get(), TexturedModel.LEAVES, -12012264);

        blockModels.createCrossBlockWithDefaultItem(ModBlocks.ORANGE_SAPLING.get(), BlockModelGenerators.PlantType.TINTED);
        blockModels.createCrossBlockWithDefaultItem(ModBlocks.APPLE_SAPLING.get(), BlockModelGenerators.PlantType.TINTED);

        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.CHERRY_SEEDLING.get());
        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.JUNGLE_SEEDLING.get());
        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.ACACIA_SEEDLING.get());
        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.ORANGE_SEEDLING.get());
        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.SPRUCE_SEEDLING.get());
        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.BIRCH_SEEDLING.get());
        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.OAK_SEEDLING.get());
        this.createSeedlingBlockBlockNoItem(blockModels, ModBlocks.DARK_OAK_SEEDLING.get());

        //item models
        itemModels.generateFlatItem(ModItems.CHERRY_SEED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHERRY_FRUIT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ACORN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DARK_ACORN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BIRCH_SEED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BIRCH_CATKIN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.APPLE_SEED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ACACIA_SEED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ACACIA_SEED_POD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ORANGE_ITEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ORANGE_PEEL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ORANGE_SEED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.JUNGLE_SEED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.JUNGLE_SEED_POD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SPRUCE_PINECONE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SPRUCE_SEED.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.WOOD_HANDAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModels.generateFlatItem(ModItems.ACACIA_WOOD_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BIRCH_WOOD_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHERRY_WOOD_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DARK_OAK_WOOD_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.JUNGLE_WOOD_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MANGROVE_WOOD_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.OAK_WOOD_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SPRUCE_WOOD_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ORANGE_WOOD_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.APPLE_WOOD_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WARPED_STEM_CHUNK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CRIMSON_STEM_CHUNK.get(), ModelTemplates.FLAT_ITEM);

    }
    public void createSeedlingBlockBlockNoItem(BlockModelGenerators blockModels, Block block) {
        BlockModelGenerators.PlantType plantType = BlockModelGenerators.PlantType.TINTED;

       Property<Integer> ageProperty = SeedlingBlock.AGE;

        int[] stages = {0, 1, 2, 3, 4, 5, 6, 7};

            blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                    .with(PropertyDispatch.initial(ageProperty).generate((i) -> {
                        int var10000 = stages[i];
                        String suffix = "_stage_" + var10000;
                        TextureMapping texture = TextureMapping.cross(TextureMapping.getBlockTexture(block, suffix));
                        return plainVariant(plantType.getCross().createWithSuffix(block, suffix, texture, blockModels.modelOutput));
                    })));
    }

    public void createrottingLogBlockWithItem(BlockModelGenerators blockModels, Block block, String texSide, String texTop, String texInner) {

        TextureSlot tex0 = TextureSlot.create("0", TextureSlot.LAYER0);
        TextureSlot tex1 = TextureSlot.create("1", TextureSlot.LAYER1);
        TextureSlot tex2 = TextureSlot.create("2", TextureSlot.LAYER2);
        TextureSlot particle = TextureSlot.create("particle", TextureSlot.PARTICLE);

        Property<Integer> rotProperty = RottingLogBlock.ROT_PROGRESS;

        int[] stages = {0, 1, 2, 3, 4, 5, 6, 7};

            blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                    .with(PropertyDispatch.initial(rotProperty).generate((i) -> {
                        int var10000 = stages[i];

                        String suffix = "_stage_" + var10000;

                        TextureMapping texture = new TextureMapping();

                        texture.put(tex0, new Material(Identifier.parse(texSide)));
                        texture.put(tex1, new Material(Identifier.parse(texTop)));
                        texture.put(tex2, new Material(Identifier.parse(texInner)));
                        texture.put(particle, new Material(Identifier.parse(texInner)));

                        ModelTemplate texMod = new ModelTemplate(Optional.of(this.modLocation("block/rotting_log" + suffix)), Optional.empty(), tex0, tex1, tex2, particle);

                        return plainVariant(texMod.createWithSuffix(block, suffix,  texture, blockModels.modelOutput));
                    })));
    }


    public void createrottingLogBlockWithTextureSet(BlockModelGenerators blockModels, Block block, String texSide, String texTop, String texInner) {

        TextureSlot tex0 = TextureSlot.create("0", TextureSlot.LAYER0);
        TextureSlot tex1 = TextureSlot.create("1", TextureSlot.LAYER1);
        TextureSlot tex2 = TextureSlot.create("2", TextureSlot.LAYER2);
        TextureSlot particle = TextureSlot.create("particle", TextureSlot.PARTICLE);

        Property<Integer> rotProperty = RottingLogBlock.ROT_PROGRESS;
        Property<Direction.Axis> axisProperty = RottingLogBlock.AXIS;

        int[] stages = {0, 1, 2, 3, 4, 5, 6, 7};

        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(rotProperty, axisProperty).generate((i, axes) -> {
                    int var10000 = stages[i];

                    String suffix = "_stage_" + var10000;

                    TextureMapping texture = new TextureMapping();

                    texture.put(tex0, new Material(Identifier.fromNamespaceAndPath("starlighttreeexpansion","block/" + texSide + suffix)));
                    texture.put(tex1, new Material(Identifier.fromNamespaceAndPath("starlighttreeexpansion","block/" + texTop + suffix)));
                    texture.put(tex2, new Material(Identifier.fromNamespaceAndPath("starlighttreeexpansion","block/" + texInner + suffix)));
                    texture.put(particle, new Material(Identifier.fromNamespaceAndPath("starlighttreeexpansion","block/" + texInner + suffix)));

                    ModelTemplate logMod = new ModelTemplate(Optional.of(this.modLocation("block/rotting_log" + suffix)), Optional.empty(), tex0, tex1, tex2, particle);
                    ModelTemplate horizontalMod = new ModelTemplate(Optional.of(this.modLocation("block/rotting_log_horizontal" + suffix)), Optional.empty(), tex0, tex1, tex2, particle);

                    //Identifier model = ModelTemplates.CUBE_COLUMN.create(block, this.logMapping, BlockModelGenerators.this.modelOutput);

                    switch(axes)
                    {
                        case X -> {
                            return BlockModelGenerators.plainVariant(horizontalMod.createWithSuffix(block, suffix + "x",  texture, blockModels.modelOutput)).with(Y_ROT_90);
                        }
                        case Y -> {
                            return BlockModelGenerators.plainVariant(logMod.createWithSuffix(block, suffix + "y",  texture, blockModels.modelOutput));

                        }
                        default -> {
                            return BlockModelGenerators.plainVariant(horizontalMod.createWithSuffix(block, suffix + "z",  texture, blockModels.modelOutput));

                        }
                    }

                    // return plainVariant(texMod.createWithSuffix(block, suffix,  texture, blockModels.modelOutput));
                })));
    }
}
