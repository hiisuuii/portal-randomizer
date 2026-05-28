package live.hisui.portalrandomizer.mixin;

import live.hisui.portalrandomizer.PortalRandomizer;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Display.class)
public abstract class ItemDisplaySpinMixin extends Entity {

    public ItemDisplaySpinMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(at = @At("HEAD"), method = "tick")
    private void spin(CallbackInfo ci) {
        if (!this.level().isClientSide) {
            if(this.getTags().contains(PortalRandomizer.PORTALLOCK_TAG)) {
                var rot = this.getYRot();
                this.setYRot(rot + 1);
            }
        }
    }
}
