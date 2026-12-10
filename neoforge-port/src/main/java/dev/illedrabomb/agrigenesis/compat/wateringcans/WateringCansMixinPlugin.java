package dev.illedrabomb.agrigenesis.compat.wateringcans;

import java.util.List;
import java.util.Set;
import net.neoforged.fml.loading.FMLLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

/** Apply only to the verified foreign implementation and never alongside the legacy add-on. */
public final class WateringCansMixinPlugin implements IMixinConfigPlugin {
    private static final Logger LOGGER = LogUtils.getLogger();
    @Override public void onLoad(String mixinPackage) {}
    @Override public String getRefMapperConfig() { return null; }
    @Override public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        var mods = FMLLoader.getLoadingModList();
        if (mods == null) {
            LOGGER.warn("Watering Cans compatibility disabled: mod list is unavailable");
            return false;
        }
        if (mods.getModFileById("agrigenesis_wateringcans") != null) {
            LOGGER.warn("Legacy AgriGenesis Watering Cans add-on detected; built-in integration disabled to avoid applying it twice. Remove the old add-on.");
            return false;
        }
        var file = mods.getModFileById("watering_cans");
        if (file == null) return false;
        boolean supported = file.getMods().stream().anyMatch(mod -> mod.getModId().equals("watering_cans")
                && mod.getVersion().toString().equals("1.0.6"));
        if (!supported) LOGGER.warn("Watering Cans version is not verified; built-in compatibility disabled");
        return supported;
    }
    @Override public void acceptTargets(Set<String> mine, Set<String> others) {}
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String target, ClassNode node, String mixin, IMixinInfo info) {}
    @Override public void postApply(String target, ClassNode node, String mixin, IMixinInfo info) {}
}
