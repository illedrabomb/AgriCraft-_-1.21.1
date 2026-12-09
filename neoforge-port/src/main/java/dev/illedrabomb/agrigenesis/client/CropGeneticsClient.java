package dev.illedrabomb.agrigenesis.client;

import dev.illedrabomb.agrigenesis.CropGeneticsMod;
import dev.illedrabomb.agrigenesis.content.CropBlocks;
import dev.illedrabomb.agrigenesis.content.SeedSpeciesCatalog;
import dev.illedrabomb.agrigenesis.content.CropItems;
import dev.illedrabomb.agrigenesis.content.CropMenus;
import dev.illedrabomb.agrigenesis.content.SeedAnalyzerStandaloneMenu;
import dev.illedrabomb.agrigenesis.content.SeedAnalyzerCombinedMenu;
import dev.illedrabomb.agrigenesis.content.CropComponents;
import dev.illedrabomb.agrigenesis.genetics.Genome;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.minecraft.client.resources.model.ModelResourceLocation;

/** Physical client only: no renderer classes loaded by a dedicated server. */
@EventBusSubscriber(modid = CropGeneticsMod.MOD_ID,
        bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CropGeneticsClient {
    public static final KeyMapping TOGGLE_CROP_OVERLAY = new KeyMapping(
            "key.agrigenesis.toggle_overlay", InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F10, "key.categories.misc");

    private CropGeneticsClient() {}

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE_CROP_OVERLAY);
    }

    @SubscribeEvent
    public static void registerSeedItemVariants(FMLClientSetupEvent event) {
        event.enqueueWork(() -> ItemProperties.register(
                CropItems.GENETIC_SEED.get(),
                ResourceLocation.fromNamespaceAndPath(CropGeneticsMod.MOD_ID, "seed_species"),
                (stack, level, entity, seed) -> {
                    Genome genome = stack.get(CropComponents.GENOME.get());
                    if (genome == null) return 0.0F;
                    int index = SeedSpeciesCatalog.DEFAULT_SPECIES.indexOf(genome.plantId());
                    return index < 0 ? 0.0F
                            : (float) index / SeedSpeciesCatalog.DEFAULT_SPECIES.size();
                }));
    }

    @SubscribeEvent
    public static void wrapGeneticSeedModel(ModelEvent.ModifyBakingResult event) {
        var key = ModelResourceLocation.inventory(CropItems.GENETIC_SEED.getId());
        var original = event.getModels().get(key);
        if (original != null) event.getModels().put(key, new GeneticSeedSourceModel(original));
    }

    @SubscribeEvent
    public static void markGeneticSeeds(net.neoforged.neoforge.client.event.RegisterItemDecorationsEvent event) {
        event.register(CropItems.GENETIC_SEED.get(),(graphics,font,stack,x,y)->{
            graphics.pose().pushPose();graphics.pose().translate(x,y,210);graphics.pose().scale(.6F,.6F,1);
            graphics.fill(0,0,8,10,0xDD20351C);graphics.drawString(font,"G",1,1,0xFFF0E8AD,false);
            graphics.pose().popPose();return false;
        });
    }

    @SubscribeEvent
    public static void registerMenuScreens(RegisterMenuScreensEvent event) {
        event.register(CropMenus.EXPERIMENTAL_ANALYZER.get(), ExperimentalAnalyzerScreen::new);
        event.<SeedAnalyzerStandaloneMenu, ClassicSeedAnalyzerScreen<SeedAnalyzerStandaloneMenu>>register(CropMenus.ANALYZER.get(),
                (menu, inventory, title) -> new ClassicSeedAnalyzerScreen<>(menu, inventory, title, false));
        event.<SeedAnalyzerCombinedMenu, ClassicSeedAnalyzerScreen<SeedAnalyzerCombinedMenu>>register(CropMenus.ANALYZER_CHEST.get(),
                (menu, inventory, title) -> new ClassicSeedAnalyzerScreen<>(menu, inventory, title, true));
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(CropBlocks.CROP_STICKS_ENTITY.get(), CropSticksRenderer::new);
        event.registerBlockEntityRenderer(CropBlocks.SEED_ANALYZER_ENTITY.get(), SeedAnalyzerRenderer::new);
    }

    @SubscribeEvent
    public static void registerCropColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, tintIndex) -> tintIndex < 0 ? -1
                : level == null || pos == null ? 0x3F76E4
                : net.minecraft.client.renderer.BiomeColors.getAverageWaterColor(level,pos), CropBlocks.FILLED_WATER_PAD.get());
        // Our attached-stem models inherit Vanilla tintindex=0 but do not
        // inherit Vanilla's BlockColors registration automatically.
        event.register((state, level, pos, tintIndex) -> {
            if (tintIndex < 0 || !state.getValue(
                    dev.illedrabomb.agrigenesis.content.CropSticksBlock.FRUIT)) return -1;
            // Reuse Minecraft's own attached-stem tint value, including any
            // available Vanilla customization of the color handler.
            return net.minecraft.client.Minecraft.getInstance().getBlockColors()
                    .getColor(Blocks.ATTACHED_MELON_STEM.defaultBlockState(),
                            level, pos, tintIndex);
        }, CropBlocks.CROP_STICKS.get());
    }

    @SubscribeEvent
    public static void registerResources(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener(PlantVisuals.INSTANCE);
    }
}
