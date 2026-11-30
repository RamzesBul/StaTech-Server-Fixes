package dev.statech.voidportalsablefix.mixin;

import com.unrealdinnerbone.javd.util.TelerportUtils;
import dev.ryanhcode.sable.Sable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TelerportUtils.class, remap = false)
public abstract class TelerportUtilsMixin {

	/**
	 * The portal block is in the player's current level. If it sits on a Sable sub-level, re-run the teleport
	 * with the block's real world position. The projected position is outside the plot grid, so the second
	 * call goes through untouched.
	 */
	@Inject(method = "teleport", at = @At(value = "HEAD", remap = false), cancellable = true, remap = false, require = 1)
	private static void voidportalsablefix$projectOutOfSubLevel(Player player, ResourceKey<Level> toWorld, BlockPos pos, boolean spawnPlatform,
			CallbackInfo ci) {
		Level from = player.level();
		if (from == null || pos == null) {
			return;
		}
		Vec3 world = Sable.HELPER.projectOutOfSubLevel(from, Vec3.atCenterOf(pos));
		if (world == null) {
			return;
		}
		BlockPos projected = BlockPos.containing(world.x, world.y, world.z);
		if (!projected.equals(pos)) {
			ci.cancel();
			TelerportUtils.teleport(player, toWorld, projected, spawnPlatform);
		}
	}
}
