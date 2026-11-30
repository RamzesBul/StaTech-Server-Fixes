package dev.statech.stockkeeperfix.mixin;

import com.simibubi.create.content.logistics.stockTicker.StockKeeperRequestMenu;
import com.simibubi.create.content.logistics.stockTicker.StockTickerBlockEntity;
import com.simibubi.create.foundation.gui.menu.MenuBase;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = StockKeeperRequestMenu.class, remap = false)
public abstract class StockKeeperRequestMenuMixin extends MenuBase<StockTickerBlockEntity> {

	private StockKeeperRequestMenuMixin(MenuType<?> type, int id, Inventory inv, StockTickerBlockEntity be) {
		super(type, id, inv, be);
	}

	/** Server: build the menu class the client expects, so slot indices match on both sides. */
	@Inject(method = "create", at = @At("RETURN"), cancellable = true, remap = false)
	private static void stockkeeperfix$createMatchingMenu(int containerId, Inventory playerInventory, StockTickerBlockEntity be,
			CallbackInfoReturnable<AbstractContainerMenu> cir) {
		AbstractContainerMenu original = cir.getReturnValue();
		if (original == null || original instanceof StockKeeperRequestMenu) {
			return; // already fixed upstream
		}
		cir.setReturnValue(new StockKeeperRequestMenu(original.getType(), containerId, playerInventory, be));
	}

	/** Keep the distance check the server-side StockKeeperCategoryMenu used to provide. */
	@Override
	public boolean stillValid(Player player) {
		StockTickerBlockEntity be = this.contentHolder;
		return be != null && !be.isRemoved() && player.canInteractWithBlock(be.getBlockPos(), 4);
	}
}
