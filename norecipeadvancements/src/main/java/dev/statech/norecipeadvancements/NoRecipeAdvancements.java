package dev.statech.norecipeadvancements;

import com.google.gson.JsonElement;
import net.neoforged.fml.common.Mod;

@Mod("norecipeadvancements")
public final class NoRecipeAdvancements {
    public static final boolean DISABLED = Boolean.getBoolean("norecipeadvancements.disable");

    // Some mods use recipe/ or arbitrary paths instead of vanilla's recipes/.
    public static boolean isHiddenRecipeUnlock(Object value) {
        if (!(value instanceof JsonElement element) || !element.isJsonObject()) {
            return false;
        }
        var json = element.getAsJsonObject();
        var parent = json.get("parent");
        if (json.has("display") || parent == null || !parent.isJsonPrimitive()
                || !"minecraft:recipes/root".equals(parent.getAsString())) {
            return false;
        }
        var rewards = json.get("rewards");
        if (rewards == null || !rewards.isJsonObject() || rewards.getAsJsonObject().size() != 1) {
            return false;
        }
        var recipes = rewards.getAsJsonObject().get("recipes");
        return recipes != null && recipes.isJsonArray() && !recipes.getAsJsonArray().isEmpty();
    }
}
