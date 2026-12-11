package com.starlight.starlighttreeexpansion.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SeedlingBlock extends BushBlock implements BonemealableBlock {

    public static final IntegerProperty AGE = BlockStateProperties.AGE_7;
    public static final BooleanProperty IS_ALIVE = BooleanProperty.create("is_alive");
    public static final int MAX_AGE = 7;

    private static final VoxelShape[] SHAPES = {

            Block.box(7,0,7,9,4,9),
            Block.box(7,0,7,9,6,9),
            Block.box(7,0,7,9,8,9),
            Block.box(6,0,6,10,10,10),
            Block.box(5,0,5,11,12,11),
            Block.box(4,0,4,12,12,12),
            Block.box(3,0,3,13,12,13),
            Block.box(2,0,2,14,12,14)
    };

    public SeedlingBlock(Properties pProperties)
    {
        super(pProperties);

        this.registerDefaultState(
                this.stateDefinition
                        .any()
                        .setValue(AGE, 0)
                        .setValue(IS_ALIVE, Boolean.TRUE));
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(AGE, IS_ALIVE);
    }


    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {

        return SHAPES[state.getValue(AGE)];
    }

    protected VoxelShape getInteractionShape(BlockState state, BlockGetter level, BlockPos pos) {

        return SHAPES[state.getValue(AGE)];
    }


    @Override
    protected void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom)
    {
        super.randomTick(pState, pLevel, pPos, pRandom);

        attemptGrow(pLevel, pRandom, pPos, pState);
    }
    public int getMinLightLevel()
    {
        return 9;
    }
    public float getMinTemperature()
    {
        return 0.5f;
    }
    public Block getSapling()
    {
        return null;
    }
    @Override
    protected boolean isRandomlyTicking(BlockState pState) {
        return true;
    }

    private float getHeightAdjustedTemperature(BlockPos pPos, Biome pBiome)
    {
        float f = pBiome.getModifiedClimateSettings().temperatureModifier().modifyTemperature(pPos, pBiome.getBaseTemperature());

        if (pPos.getY() > 80)
        {
            return f - (1f + (float) pPos.getY() - 80.0F) * 0.05F / 40.0F;
        }
        else
        {
            return f;
        }
    }

    @Override
    protected boolean mayPlaceOn(BlockState pState, BlockGetter pLevel, BlockPos pPos) {
        return pState.is(Blocks.DIRT) || pState.is(Blocks.FARMLAND) || pState.is(Blocks.GRASS_BLOCK);
    }

    public void attemptGrow(ServerLevel pLevel, RandomSource pRandom, BlockPos pPos, BlockState pState)
    {

        int age = pState.getValue(AGE);

        if(!mayPlaceOn(pLevel.getBlockState(pPos.below()), pLevel, pPos.below()))
        {
            if(age < 4) {
                pLevel.setBlockAndUpdate(pPos, Blocks.AIR.defaultBlockState());
                pLevel.playSound(null, pPos, SoundEvents.CROP_BREAK, SoundSource.BLOCKS);
            }
            else
            {
                pLevel.setBlockAndUpdate(pPos, pState.setValue(IS_ALIVE, false));
                pLevel.playSound(null, pPos, SoundEvents.COMPOSTER_READY, SoundSource.BLOCKS);
            }
            return;
        }
        Biome biome = pLevel.getBiome(pPos).value();


        BlockState bState;

        if(pState.getValue(IS_ALIVE)) {
            //increase age based on temperature and light levels
            if (pLevel.getRawBrightness(pPos, 0) >= getMinLightLevel()
                    && pLevel.isBrightOutside()
                    && pState.getValue(IS_ALIVE)) {
                if (getHeightAdjustedTemperature(pPos, biome) >= this.getMinTemperature()) {


                    if (age < MAX_AGE) {
                        bState = pState.setValue(AGE, Math.min(MAX_AGE, age + 1));

                        pLevel.setBlockAndUpdate(pPos, bState);
                        pLevel.gameEvent(GameEvent.BLOCK_CHANGE, pPos, GameEvent.Context.of(null, bState));
                    } else {
                        bState = getSapling().defaultBlockState();
                        pLevel.setBlockAndUpdate(pPos, bState);
                        pLevel.gameEvent(GameEvent.BLOCK_CHANGE, pPos, GameEvent.Context.of(null, bState));
                    }
                } else {
                    //temperature too low, kill seedling
                    if (age > 3) {
                        bState = pState.setValue(IS_ALIVE, false);

                        pLevel.setBlockAndUpdate(pPos, bState);
                        pLevel.gameEvent(GameEvent.BLOCK_CHANGE, pPos, GameEvent.Context.of(null, bState));
                    } else {
                        bState = Blocks.AIR.defaultBlockState();
                        pLevel.setBlockAndUpdate(pPos, bState);
                        pLevel.gameEvent(GameEvent.BLOCK_CHANGE, pPos, GameEvent.Context.of(null, bState));

                    }
                }
            }
        }
    }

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
        return 60;

    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, BonemealSource source) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {

        if(random.nextInt(16) == 0)
            attemptGrow(level, random, pos, state);
    }
}
