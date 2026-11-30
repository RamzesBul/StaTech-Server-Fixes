package dev.statech.sableinventoryfix;

import net.neoforged.fml.common.Mod;

/**
 * Fix for item loss when assembling/disassembling Sable sub-levels (Create Aeronautics ships) together with
 * Sable Fix Mod's "inventoryDuplication" option.
 *
 * Sable's SubLevelAssemblyHelper.moveBlocks moves blocks one by one: save the block entity NBT, clear the source,
 * place the block at the destination, load the NBT. Sable Fix Mod replaces the clearing step with a broader one that
 * also empties the block's IItemHandler capability. For a double chest that capability is the combined inventory of
 * BOTH halves (and for multiblock storages like Create vaults it is the whole storage), so moving the first half
 * empties the second half before its NBT has been saved -> the second half arrives empty.
 *
 * Fix: snapshot the NBT of every block entity before any block is moved and hand that snapshot to moveBlocks instead
 * of re-reading a block that may already have been emptied. Duplication protection from Sable Fix Mod stays intact.
 */
@Mod("sableinventoryfix")
public class SableInventoryFix {
}
