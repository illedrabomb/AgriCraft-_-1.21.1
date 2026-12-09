package dev.illedrabomb.agrigenesis.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;

/** Flat botanical illustrations from the same stitched sprites as Crop Sticks. */
final class ResearchPlantPictures {
    private ResearchPlantPictures() {}

    static void draw(GuiGraphics g, String species, int stage, int total, int x, int y, int size) {
        var visual = PlantVisuals.INSTANCE.configuredVisual(species);
        if (visual.isPresent()) {
            var layers = visual.get().at(stage, total);
            var sprite = Minecraft.getInstance().getTextureAtlas(TextureAtlas.LOCATION_BLOCKS).apply(layers.getFirst());
            if (!sprite.contents().name().equals(MissingTextureAtlasSprite.getLocation())) {
                g.blit(x, y, 0, size, size, sprite);
                return;
            }
        }
        g.pose().pushPose();
        g.pose().translate(x, y, 0);
        g.pose().scale(size / 16F, size / 16F, 1);
        g.renderItem(ResearchBookIcons.produce(species), 0, 0);
        g.pose().popPose();
    }
}
