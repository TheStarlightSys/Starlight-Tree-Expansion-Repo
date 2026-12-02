package com.starlight.starlighttreeexpansion.mixin;


import com.starlight.starlighttreeexpansion.block.custom.RottingLogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public class LogBlockMixin {

        @Inject(method = "randomTick", at = @At("RETURN"))
        protected void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom, CallbackInfo callbackInfo) {

            if(RottingLogUtils.ROTTED_LOG_MAP.containsKey(pState.getBlock()))

                if(RottingLogUtils.shouldRotProgress(pLevel, pPos, pRandom, true, pState.getValue(RotatedPillarBlock.AXIS))) {
                    pLevel.setBlockAndUpdate(pPos, RottingLogUtils.ROTTED_LOG_MAP.get(pState.getBlock()).defaultBlockState());
                }
        }

    @Inject(method = "isRandomlyTicking", at = @At("RETURN"), cancellable = true)
    protected void isRandomlyTicking(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if(RottingLogUtils.ROTTED_LOG_MAP.containsKey(state.getBlock()))
            cir.setReturnValue(true);
    }

}