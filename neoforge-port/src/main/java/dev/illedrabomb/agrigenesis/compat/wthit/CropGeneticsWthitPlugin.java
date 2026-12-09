package dev.illedrabomb.agrigenesis.compat.wthit;

import dev.illedrabomb.agrigenesis.client.CropDisplaySeed;
import dev.illedrabomb.agrigenesis.content.CropDisplayLines;
import mcp.mobius.waila.api.component.ItemComponent;
import dev.illedrabomb.agrigenesis.content.CropSticksBlock;
import dev.illedrabomb.agrigenesis.content.CropSticksBlockEntity;
import mcp.mobius.waila.api.IBlockAccessor;
import mcp.mobius.waila.api.IBlockComponentProvider;
import mcp.mobius.waila.api.IClientRegistrar;
import mcp.mobius.waila.api.IPluginConfig;
import mcp.mobius.waila.api.ITooltip;
import mcp.mobius.waila.api.IWailaClientPlugin;

/** Optional WTHIT API plugin; read only client-synchronized crop display data. */
public final class CropGeneticsWthitPlugin implements IWailaClientPlugin {
    @Override
    public void register(IClientRegistrar registrar) {
        registrar.body(CropInfoProvider.INSTANCE, CropSticksBlock.class);
    }

    private enum CropInfoProvider implements IBlockComponentProvider {
        INSTANCE;

        @Override
        public void appendBody(ITooltip tooltip, IBlockAccessor accessor, IPluginConfig config) {
            if (!(accessor.getBlockEntity() instanceof CropSticksBlockEntity crop)) return;
            var lines = CropDisplayLines.lines(crop);
            if (lines.isEmpty()) return;
            var icon = CropDisplaySeed.icon(crop);
            if (icon.isEmpty()) tooltip.addLine(lines.getFirst());
            else tooltip.addLine().with(new ItemComponent(icon)).with(lines.getFirst());
            for (int i = 1; i < lines.size(); i++) tooltip.addLine(lines.get(i));
        }
    }
}
