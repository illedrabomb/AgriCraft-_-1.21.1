package dev.illedrabomb.agrigenesis.content;

import dev.illedrabomb.agrigenesis.CropGeneticsMod;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.FarmlandWaterManager;
import net.neoforged.neoforge.common.ticket.AABBTicket;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.level.LevelEvent;

/** Runtime-only Vanilla hydration tickets. No chunk loads or saved data. */
@EventBusSubscriber(modid = CropGeneticsMod.MOD_ID)
public final class WaterPadWaterTickets {
    private static final Map<ServerLevel, Map<ChunkPos, Map<Long,AABBTicket>>> LEVELS = new WeakHashMap<>();
    private WaterPadWaterTickets() {}

    static void ensure(ServerLevel level, BlockPos pos) {
        ChunkPos master = new ChunkPos(pos);
        var tickets = LEVELS.computeIfAbsent(level, key -> new HashMap<>())
                .computeIfAbsent(master, key -> new HashMap<>());
        var existing = tickets.get(pos.asLong());
        if (existing != null && existing.isValid()) return;
        // Explicit integer chunk positions avoid AABB rounding at negative coordinates.
        var additional = new HashSet<ChunkPos>();
        for (int dx=-1; dx<=1; dx++)
            for (int dz=-1; dz<=1; dz++)
                additional.add(new ChunkPos(pos.offset(dx,0,dz)));
        additional.remove(master);
        var box = new AABB(pos.getX()-1, pos.getY(), pos.getZ()-1,
                pos.getX()+2, pos.getY()+1, pos.getZ()+2);
        tickets.put(pos.asLong(), FarmlandWaterManager.addCustomTicket(level,
                new AABBTicket(box), master, additional.toArray(ChunkPos[]::new)));
    }

    static void remove(ServerLevel level, BlockPos pos) {
        var chunks = LEVELS.get(level);
        if (chunks == null) return;
        var tickets = chunks.get(new ChunkPos(pos));
        if (tickets == null) return;
        var ticket = tickets.remove(pos.asLong());
        if (ticket != null) ticket.invalidate();
        if (tickets.isEmpty()) chunks.remove(new ChunkPos(pos));
    }

    @SubscribeEvent
    public static void load(ChunkEvent.Load event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        // ChunkEvent.Load may precede FULL status. Only inspect the supplied
        // chunk and register tickets; never query or modify world blocks here.
        event.getChunk().findBlocks(WaterPadBlock::isFilled, (pos, state) -> ensure(level, pos));
    }

    @SubscribeEvent
    public static void unload(ChunkEvent.Unload event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        var chunks = LEVELS.get(level);
        if (chunks == null) return;
        var tickets = chunks.remove(event.getChunk().getPos());
        if (tickets != null) tickets.values().forEach(AABBTicket::invalidate);
    }

    @SubscribeEvent
    public static void unloadLevel(LevelEvent.Unload event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        var chunks = LEVELS.remove(level);
        if (chunks != null) chunks.values().forEach(tickets -> tickets.values().forEach(AABBTicket::invalidate));
    }
}
