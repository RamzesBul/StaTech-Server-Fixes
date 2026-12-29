package dev.statech.norecipeadvancements.mixin;

import dev.statech.norecipeadvancements.NoRecipeAdvancements;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "net.minecraft.server.ServerAdvancementManager", remap = false)
public class ServerAdvancementManagerMixin {
    private static final Logger norecipeadvancements$LOG = LoggerFactory.getLogger("norecipeadvancements");

    @ModifyVariable(
        method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
        at = @At(value = "HEAD", remap = false),
        argsOnly = true,
        ordinal = 0,
        remap = false,
        require = 1
    )
    private Map<ResourceLocation, Object> norecipeadvancements$dropRecipeAdvancements(
        Map<ResourceLocation, Object> advancements
    ) {
        if (NoRecipeAdvancements.DISABLED || advancements == null) {
            return advancements;
        }

        Map<ResourceLocation, Object> retained = new HashMap<>(advancements.size());
        int skipped = 0;
        int additional = 0;
        for (var entry : advancements.entrySet()) {
            if (entry.getKey().getPath().startsWith("recipes/")) {
                skipped++;
            } else if (NoRecipeAdvancements.isHiddenRecipeUnlock(entry.getValue())) {
                additional++;
            } else {
                retained.put(entry.getKey(), entry.getValue());
            }
        }
        norecipeadvancements$LOG.info("Skipped {} standard and {} additional recipe advancements, kept {}",
                skipped, additional, retained.size());
        return retained;
    }
}
