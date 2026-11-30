package dev.statech.deepseaswakefix.mixin;

import dev.ryanhcode.sable.api.physics.PhysicsPipeline;
import dev.ryanhcode.sable.api.physics.PhysicsPipelineBody;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "com.maxenonyme.createsubmarine.submarine.system.PhysicsWakeSystem", remap = false)
public abstract class PhysicsWakeSystemMixin {

	@Redirect(method = "onServerTick", remap = false, require = 1,
			at = @At(value = "INVOKE", remap = false,
					target = "Ldev/ryanhcode/sable/api/physics/PhysicsPipeline;wakeUp(Ldev/ryanhcode/sable/api/physics/PhysicsPipelineBody;)V"))
	private static void deepseaswakefix$safeWakeUp(PhysicsPipeline pipeline, PhysicsPipelineBody body) {
		if (body == null || body.isRemoved()) {
			return; // ship was just disassembled/removed; Sable drops it from the list on its next tick
		}
		try {
			pipeline.wakeUp(body);
		} catch (RuntimeException e) {
			LoggerFactory.getLogger("deepseaswakefix").warn("Skipped waking up sub-level physics body (Deep Seas PhysicsWakeSystem)", e);
		}
	}
}
