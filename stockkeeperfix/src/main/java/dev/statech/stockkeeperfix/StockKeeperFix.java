package dev.statech.stockkeeperfix;

import net.neoforged.fml.common.Mod;

/**
 * Server-side fix for Create 6.0.x: StockKeeperRequestMenu.create() builds a StockKeeperCategoryMenu
 * (1 filter slot + 36 player slots) under the stock_keeper_request menu type, while the client builds a
 * StockKeeperRequestMenu (36 player slots). Any change in hotbar slot 9 while the window is open makes the
 * server send slot index 36 and the client gets kicked with IndexOutOfBoundsException.
 */
@Mod("stockkeeperfix")
public class StockKeeperFix {
}
