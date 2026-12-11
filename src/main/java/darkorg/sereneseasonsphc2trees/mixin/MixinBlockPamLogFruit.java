package darkorg.sereneseasonsphc2trees.mixin;

import com.pam.pamhc2trees.blocks.BlockPamLogFruit;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sereneseasons.season.SeasonalCropGrowthHandler;

@Mixin(BlockPamLogFruit.class)
public abstract class MixinBlockPamLogFruit {
    /**
     * Log fruits grow in tick(), which Serene Seasons' randomTick hook never sees.
     */
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void sereneseasonsphc2trees$gateTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom, CallbackInfo pCallbackInfo) {
        SeasonalCropGrowthHandler.onCropGrowth(pLevel, pPos, pState, pCallbackInfo);
    }

    /**
     * Gate bone-meal growth for log fruits too.
     */
    @Inject(method = "performBonemeal", at = @At("HEAD"), cancellable = true)
    private void sereneseasonsphc2trees$gateBonemeal(ServerLevel pLevel, RandomSource pRandom, BlockPos pPos, BlockState pState, CallbackInfo pCallbackInfo) {
        cancelIfOutOfSeason(pLevel, pPos, pState, pCallbackInfo);
    }

    private static void cancelIfOutOfSeason(Level pLevel, BlockPos pPos, BlockState pState, CallbackInfo pCallbackInfo) {
        CallbackInfo gate = new CallbackInfo("sereneseasonsphc2trees$bonemeal", true);
        SeasonalCropGrowthHandler.onCropGrowth(pLevel, pPos, pState, gate);
        if (gate.isCancelled()) {
            pCallbackInfo.cancel();
        }
    }
}
