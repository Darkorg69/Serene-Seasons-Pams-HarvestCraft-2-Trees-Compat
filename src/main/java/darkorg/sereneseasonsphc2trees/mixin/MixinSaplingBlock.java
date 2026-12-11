package darkorg.sereneseasonsphc2trees.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sereneseasons.season.SeasonalCropGrowthHandler;

@Mixin(SaplingBlock.class)
public abstract class MixinSaplingBlock {
    /**
     * Natural sapling growth is already gated by Serene Seasons' randomTick hook.
     * This covers bone meal, including dispensers and automation, on both sides.
     */
    @Inject(method = "performBonemeal", at = @At("HEAD"), cancellable = true)
    private void sereneseasonsphc2trees$gateBonemeal(ServerLevel pLevel, RandomSource pRandom, BlockPos pPos, BlockState pState, CallbackInfo pCallbackInfo) {
        SeasonalCropGrowthHandler.onCropGrowth(pLevel, pPos, pState, pCallbackInfo);
    }
}
