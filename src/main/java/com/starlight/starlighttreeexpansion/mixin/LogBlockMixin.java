package com.starlight.starlighttreeexpansion.mixin;


import com.starlight.starlighttreeexpansion.block.custom.RottingLogBlock;
import com.starlight.starlighttreeexpansion.block.util.RottingLogUtils;
import com.starlight.starlighttreeexpansion.tags.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public class LogBlockMixin
{
        @Inject(method = "randomTick", at = @At("RETURN"))
        protected void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom, CallbackInfo callbackInfo) {

            if (pState.is(ModTags.Blocks.DEGRADABLE_BLOCKS)) {

                Block newBlock = RottingLogUtils.GET_BLOCK_FROM_MAP(pState.getBlock());

                if (RottingLogUtils.shouldRotProgress(pLevel, pPos, pRandom, true, pState.getValue(RotatedPillarBlock.AXIS))) {
                    pLevel.setBlockAndUpdate(pPos, newBlock.defaultBlockState().setValue(RottingLogBlock.AXIS, pState.getValue(RotatedPillarBlock.AXIS)));
                    pLevel.playSound(null, pPos, SoundEvents.COMPOSTER_FILL, SoundSource.BLOCKS);

                }
                //StarlightTreeExpansion.LOGGER.info("random tick: " + newBlock.getName());
            }
        }
        @Inject(method = "isRandomlyTicking", at = @At("RETURN"), cancellable = true)
        protected void isRandomlyTicking(BlockState state, CallbackInfoReturnable<Boolean> cir)
        {
            //if (state.is(ModTags.Blocks.DEGRADABLE_BLOCKS)) {
                cir.setReturnValue(true);
           // }
        }
}