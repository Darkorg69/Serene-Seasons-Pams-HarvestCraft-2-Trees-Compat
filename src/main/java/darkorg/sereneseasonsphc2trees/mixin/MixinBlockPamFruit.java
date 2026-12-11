package darkorg.sereneseasonsphc2trees.mixin;

import com.pam.pamhc2trees.blocks.BlockPamFruit;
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

@Mixin(BlockPamFruit.class)
public abstract class MixinBlockPamFruit {
    /**
     * Runs Serene Seasons' own crop gate before Pam's natural random-tick growth.
     */
    @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
    private void sereneseasonsphc2trees$gateRandomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom, CallbackInfo pCallbackInfo) {
        SeasonalCropGrowthHandler.onCropGrowth(pLevel, pPos, pState, pCallbackInfo);
    }

    /**
     * Vanilla bone meal calls performBonemeal directly. Serene Seasons only gates the
     * player interaction event, so dispensers and automation would otherwise grow fruit
     * out of season. Gate the growth itself.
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
