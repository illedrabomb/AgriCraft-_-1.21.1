package dev.illedrabomb.cropgenetics.client;

import dev.illedrabomb.cropgenetics.content.CropCreativeTabs;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.client.CreativeModeTabSearchRegistry;

/** Rebuild display/search data without closing a screen or touching the cursor. */
final class SeedBrowserRefresh {
    private SeedBrowserRefresh() {}
    static void creative() {
        Minecraft client = Minecraft.getInstance();
        if (client.level == null || client.player == null || client.getConnection() == null) return;
        var holders = client.level.registryAccess();
        var parameters = new CreativeModeTab.ItemDisplayParameters(client.player.connection.enabledFeatures(),
                client.player.canUseGameMasterBlocks() && client.options.operatorItemsTab().get(), holders);
        var cropTab = CropCreativeTabs.CROP_GENETICS.get();
        cropTab.buildContents(parameters);
        // The global search tab collects each category's search-visible entries.
        var searchTab = CreativeModeTabs.searchTab();
        searchTab.buildContents(parameters);
        for (CreativeModeTab tab : List.of(cropTab, searchTab)) {
            if (!tab.hasSearchBar()) continue;
            var stacks = List.copyOf(tab.getDisplayItems());
            client.getConnection().searchTrees().updateCreativeTooltips(
                    holders, stacks, CreativeModeTabSearchRegistry.getNameSearchKey(tab));
            client.getConnection().searchTrees().updateCreativeTags(
                    stacks, CreativeModeTabSearchRegistry.getTagSearchKey(tab));
        }
    }
}
