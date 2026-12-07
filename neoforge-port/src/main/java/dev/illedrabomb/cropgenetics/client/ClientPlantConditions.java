package dev.illedrabomb.cropgenetics.client;

import dev.illedrabomb.cropgenetics.CropGeneticsMod;
import dev.illedrabomb.cropgenetics.data.PlantConditionsView;
import dev.illedrabomb.cropgenetics.data.PlantConditionsWire;
import java.util.Optional;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;

/** Physical-client-only cache; never uses server registries or player NBT. */
@EventBusSubscriber(modid = CropGeneticsMod.MOD_ID, value = Dist.CLIENT)
public final class ClientPlantConditions {
    private static volatile PlantConditionsView current;
    private ClientPlantConditions() {}

    public static Optional<PlantConditionsView> current() { return Optional.ofNullable(current); }

    /** Called by the main-thread payload handler. Empty means unavailable. */
    public static void receive(byte[] bytes) {
        if (bytes.length == 0) {
            current = null;
            refreshJeiIfPresent();
            return;
        }
        try {
            current = PlantConditionsWire.decode(bytes);
        } catch (IllegalArgumentException ex) {
            current = null;
        }
        refreshJeiIfPresent();
    }

    private static void refreshJeiIfPresent() {
        dev.illedrabomb.cropgenetics.content.SeedBrowserCatalog.update(current);
        SeedBrowserRefresh.creative();
        if (net.neoforged.fml.ModList.get().isLoaded("jei")) {
            dev.illedrabomb.cropgenetics.compat.jei.LiveSeedIngredientsJei.refresh();
            dev.illedrabomb.cropgenetics.compat.jei.LivePlantConditionsJei.refresh();
            dev.illedrabomb.cropgenetics.compat.jei.LiveMutationsJei.refresh();
        }
    }

    @SubscribeEvent
    public static void logout(ClientPlayerNetworkEvent.LoggingOut event) {
        current = null;
        refreshJeiIfPresent();
    }
}
