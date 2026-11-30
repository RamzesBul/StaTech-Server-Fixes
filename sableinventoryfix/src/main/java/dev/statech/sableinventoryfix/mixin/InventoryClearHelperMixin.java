package dev.statech.sableinventoryfix.mixin;

import net.minecraft.world.Clearable;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Sable Fix Mod clears every IItemHandler capability exposed at the source position.
 * Capabilities of double chests, Sophisticated Storage controllers / storage I/O and similar
 * blocks expose inventories of OTHER blocks, so those got wiped (also blocks outside the ship).
 * Clearable block entities (every vanilla Container, Sophisticated storages) are already
 * cleared by Sable's own Clearable.tryClear, so the capability pass is skipped for them.
 */
@Pseudo
@Mixin(targets = "com.finkkk.sable_fix.util.InventoryClearHelper", remap = false)
public abstract class InventoryClearHelperMixin {
    @Inject(method = "clearItemHandlerCapabilities", at = @At(value = "HEAD", remap = false), remap = false, cancellable = true, require = 0)
    private static void sableinventoryfix$skipForeignHandlers(BlockEntity blockEntity, CallbackInfoReturnable<Boolean> cir) {
        if (blockEntity instanceof Clearable || blockEntity.getClass().getName().startsWith("net.p3pp3rf1y.sophisticatedstorage.")) {
            cir.setReturnValue(false);
        }
    }
}
