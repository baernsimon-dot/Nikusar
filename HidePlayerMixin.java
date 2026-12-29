package hide.mixin;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public class HidePlayerMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void hidePlayer(Entity entity, Frustum frustum, double x, double y, double z,
                            CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof Player && entity.getScoreboardName().equalsIgnoreCase("Nikusar")) {
            cir.setReturnValue(false);
        }
    }
}
