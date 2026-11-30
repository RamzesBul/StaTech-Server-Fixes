package dev.statech.voidportalsablefix;

import net.neoforged.fml.common.Mod;

/**
 * Server-side fix for Just Another Void Dimension (javd:portal) on Sable sub-levels (Create Aeronautics ships).
 *
 * The portal teleports to the clicked block's BlockPos. A block on a sub-level lives in Sable's plot grid
 * (~20,000,000 blocks away), so the player was sent into the void at plot coordinates and fell forever.
 * The fix projects the position out of the sub-level into real world coordinates before teleporting.
 */
@Mod("voidportalsablefix")
public class VoidPortalSableFix {
}
