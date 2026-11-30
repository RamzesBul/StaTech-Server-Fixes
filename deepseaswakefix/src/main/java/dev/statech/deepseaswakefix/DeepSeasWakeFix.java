package dev.statech.deepseaswakefix;

import net.neoforged.fml.common.Mod;

/**
 * Server-side fix for Create: Deep Seas 3.4.x + Sable.
 *
 * PhysicsWakeSystem wakes up every sub-level with sails/rudder/queued forces every 100 ticks. When a ship is
 * disassembled, Sable marks the sub-level removed and drops it from the container only on its next tick. If
 * Deep Seas runs in between, RapierPhysicsPipeline.wakeUp throws "Body has been removed" and the whole server
 * crashes (and then fails to save, because the half-removed sub-level is still listed).
 *
 * Fix: skip removed bodies, and never let a failed wake-up kill the server tick.
 */
@Mod("deepseaswakefix")
public class DeepSeasWakeFix {
}
