package dev.travelto.mixin;

import com.mojang.blaze3d.platform.FramerateLimitTracker;
import dev.travelto.HomeScreen;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FramerateLimitTracker.class)
abstract class HomeFramerateMixin {
    @Shadow @Final private Minecraft minecraft;

    @Inject(method = "getThrottleReason", at = @At("RETURN"), cancellable = true)
    private void travelto$useConfiguredLimitOnHome(CallbackInfoReturnable<FramerateLimitTracker.FramerateThrottleReason> callback) {
        if (callback.getReturnValue() == FramerateLimitTracker.FramerateThrottleReason.OUT_OF_LEVEL_MENU
                && minecraft.gui.screen() instanceof HomeScreen && minecraft.gui.overlay() == null) {
            callback.setReturnValue(FramerateLimitTracker.FramerateThrottleReason.NONE);
        }
    }
}
