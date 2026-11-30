package dev.statech.sableinventoryfix.mixin;

import dev.ryanhcode.sable.api.SubLevelAssemblyHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

@Mixin(targets = "dev.ryanhcode.sable.api.SubLevelAssemblyHelper", remap = false)
public abstract class SubLevelAssemblyHelperMixin {

	private static final ThreadLocal<Deque<Map<Long, CompoundTag>>> sableinventoryfix$SNAPSHOTS = ThreadLocal.withInitial(ArrayDeque::new);

	/** Before anything is moved or cleared: save every block entity once, in its untouched state. */
	@Inject(method = "moveBlocks", at = @At(value = "HEAD", remap = false), remap = false, require = 1)
	private static void sableinventoryfix$snapshot(ServerLevel level, SubLevelAssemblyHelper.AssemblyTransform transform,
			Iterable<BlockPos> blocks, CallbackInfo ci) {
		Map<Long, CompoundTag> snapshot = new HashMap<>();
		for (BlockPos pos : blocks) {
			try {
				BlockEntity be = level.getBlockEntity(pos);
				if (be != null) {
					snapshot.put(pos.asLong(), be.saveWithFullMetadata(level.registryAccess()));
				}
			} catch (Exception ignored) {
				// fall back to Sable's own per-block save for this position
			}
		}
		sableinventoryfix$SNAPSHOTS.get().push(snapshot);
	}

	/** Sable's per-block save: use the pre-move snapshot instead of a block that may already have been emptied. */
	@Redirect(method = "moveBlocks", remap = false, require = 1,
			at = @At(value = "INVOKE", remap = false,
					target = "Lnet/minecraft/world/level/block/entity/BlockEntity;saveWithFullMetadata(Lnet/minecraft/core/HolderLookup$Provider;)Lnet/minecraft/nbt/CompoundTag;"))
	private static CompoundTag sableinventoryfix$useSnapshot(BlockEntity blockEntity, HolderLookup.Provider registries) {
		Deque<Map<Long, CompoundTag>> stack = sableinventoryfix$SNAPSHOTS.get();
		Map<Long, CompoundTag> snapshot = stack.peek();
		if (snapshot != null) {
			CompoundTag saved = snapshot.get(blockEntity.getBlockPos().asLong());
			if (saved != null) {
				return saved.copy();
			}
		}
		return blockEntity.saveWithFullMetadata(registries);
	}

	@Inject(method = "moveBlocks", at = @At(value = "RETURN", remap = false), remap = false, require = 1)
	private static void sableinventoryfix$release(ServerLevel level, SubLevelAssemblyHelper.AssemblyTransform transform,
			Iterable<BlockPos> blocks, CallbackInfo ci) {
		Deque<Map<Long, CompoundTag>> stack = sableinventoryfix$SNAPSHOTS.get();
		if (!stack.isEmpty()) {
			stack.pop();
		}
		if (stack.isEmpty()) {
			sableinventoryfix$SNAPSHOTS.remove();
		}
	}
}
