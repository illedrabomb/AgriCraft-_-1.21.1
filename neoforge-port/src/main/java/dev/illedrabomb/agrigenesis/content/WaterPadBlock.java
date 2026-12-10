package dev.illedrabomb.agrigenesis.content;

import com.mojang.serialization.MapCodec;
import dev.illedrabomb.agrigenesis.CropGeneticsMod;
import dev.illedrabomb.agrigenesis.data.SoilOverrideSavedData;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Empty/full contained basins. No flowing source and no block entity needed. */
public final class WaterPadBlock extends Block {
    private static final MapCodec<WaterPadBlock> EMPTY_CODEC = simpleCodec(p -> new WaterPadBlock(p, false));
    private static final MapCodec<WaterPadBlock> FULL_CODEC = simpleCodec(p -> new WaterPadBlock(p, true));
    private static final VoxelShape OUTLINE = box(0,0,0,16,15,16);
    private static final VoxelShape COLLISION = Shapes.or(box(0,0,0,16,8,16),
            box(0,8,0,1,15,16),box(15,8,0,16,15,16),box(1,8,0,15,15,1),box(1,8,15,15,15,16));
    private static final MapCodec<WaterPadBlock> STRAW_CODEC = simpleCodec(p -> new WaterPadBlock(p, false, true));
    private static final VoxelShape STRAW_COLLISION = Shapes.or(COLLISION, box(1,8,1,15,12,15));
    private final boolean filled;
    private final boolean straw;
    public WaterPadBlock(Properties properties, boolean filled) { this(properties, filled, false); }
    public WaterPadBlock(Properties properties, boolean filled, boolean straw) {
        super(properties); this.filled = filled; this.straw = straw;
    }
    @Override protected MapCodec<? extends Block> codec() { return straw ? STRAW_CODEC : filled ? FULL_CODEC : EMPTY_CODEC; }
    public static boolean isStraw(BlockState state) { return state.getBlock() instanceof WaterPadBlock pad && pad.straw; }
    public static boolean isPad(BlockState state) { return state.getBlock() instanceof WaterPadBlock; }
    public static boolean isFilled(BlockState state) { return state.getBlock() instanceof WaterPadBlock pad && pad.filled; }
    @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean moved) {
        super.onPlace(state, level, pos, oldState, moved);
        if (filled && level instanceof ServerLevel server) {
            WaterPadWaterTickets.ensure(server, pos);
            WaterPadIrrigation.hydrateFarmland(server, pos);
            server.scheduleTick(pos, this, 20);
        }
    }

    @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, net.minecraft.util.RandomSource random) {
        if (!filled) return;
        WaterPadWaterTickets.ensure(level, pos);
        WaterPadIrrigation.hydrateFarmland(level, pos);
        level.scheduleTick(pos, this, 20);
    }

    // Existing pads in older saves may not yet have a scheduled tick.
    @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, net.minecraft.util.RandomSource random) {
        if (filled) {
            WaterPadIrrigation.hydrateFarmland(level, pos);
            level.scheduleTick(pos, this, 20);
        }
    }

    @Override protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moved) {
        if (filled && !replacement.is(this) && level instanceof ServerLevel server)
            WaterPadWaterTickets.remove(server, pos);
        super.onRemove(state, level, pos, replacement, moved);
    }

    @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return OUTLINE; }
    @Override protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return straw ? STRAW_COLLISION : COLLISION; }
    @Override public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) { return new ItemStack(Blocks.DIRT); }

    @Override protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level,
            BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return useBucket(stack,state,level,pos,player,hand);
    }

    @Override protected net.minecraft.world.InteractionResult useWithoutItem(BlockState state, Level level,
            BlockPos pos, Player player, BlockHitResult hit) {
        if (!isStraw(state) || !player.isShiftKeyDown() || !player.getMainHandItem().isEmpty())
            return net.minecraft.world.InteractionResult.PASS;
        changeStraw(ItemStack.EMPTY, state, level, pos, player, InteractionHand.MAIN_HAND, false);
        return net.minecraft.world.InteractionResult.SUCCESS;
    }

    private static ItemInteractionResult changeStraw(ItemStack stack, BlockState state, Level level,
            BlockPos pos, Player player, InteractionHand hand, boolean insert) {
        if (!(level instanceof ServerLevel server)) return ItemInteractionResult.SUCCESS;
        if (!server.hasChunkAt(pos) || !server.mayInteract(player,pos)
                || !player.mayUseItemAt(pos,net.minecraft.core.Direction.UP,stack)
                || (insert && (!stack.is(Items.WHEAT) || !stack.getComponentsPatch().isEmpty())))
            return ItemInteractionResult.SUCCESS;
        var target = (insert ? CropBlocks.STRAW_PAD.get() : CropBlocks.WATER_PAD.get()).defaultBlockState();
        if (server.getBlockEntity(pos.above()) instanceof CropSticksBlockEntity crop && crop.genome() != null) {
            // Until full prospective chemistry validation exists, require an empty crop position for straw changes.
            player.displayClientMessage(Component.translatable("message.agrigenesis.water_pad.occupied"),true);
            return ItemInteractionResult.SUCCESS;
        }
        var before = SoilChemistryAccess.sample(server,pos);
        var profile = CropGeneticsMod.soilProfiles().sample(target);
        var saved = SoilOverrideSavedData.get(server);
        if (before.isEmpty() || profile.isEmpty() || !saved.canStore(pos)) return ItemInteractionResult.SUCCESS;
        WaterPadRules.commitTransfer(
                () -> server.getBlockState(pos).equals(state) && server.setBlock(pos,target,3),
                () -> server.getBlockState(pos).equals(target),
                () -> saved.put(pos,target,WaterPadRules.afterTransfer(before.get(),profile.get())),
                () -> {
                    if (player.isCreative()) return;
                    if (insert) stack.shrink(1);
                    else {
                        ItemStack wheat = new ItemStack(Items.WHEAT);
                        if (!player.getInventory().add(wheat)) player.drop(wheat,false);
                    }
                }, () -> restorePad(server,pos,state,target,before.get(),saved));
        return ItemInteractionResult.SUCCESS;
    }

    private static boolean restorePad(ServerLevel server, BlockPos pos, BlockState original,
                                      BlockState target, SoilChemistryAccess.Sample before,
                                      SoilOverrideSavedData saved) {
        if (!server.getBlockState(pos).equals(target)) return false;
        return server.setBlock(pos,original,3)
                && server.getBlockState(pos).equals(original)
                && saved.put(pos,original,before);
    }

    /** Also used when the player targets the Crop Sticks above the basin. */
    static ItemInteractionResult useBucket(ItemStack stack, BlockState state, Level level,
                                           BlockPos pos, Player player, InteractionHand hand) {
        if (isPad(state) && stack.is(Items.WHEAT) && !isFilled(state) && !isStraw(state)) {
            return changeStraw(stack, state, level, pos, player, hand, true);
        }
        if (isStraw(state) && stack.isEmpty() && player.isShiftKeyDown()) {
            return changeStraw(stack, state, level, pos, player, hand, false);
        }
        if (!isPad(state) || (!stack.is(Items.WATER_BUCKET) && !stack.is(Items.BUCKET)))
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (isStraw(state)) return ItemInteractionResult.SUCCESS;
        // Consume failed/no-op bucket clicks too: never fall through to native
        // bucket placement, which could wash out sticks or create free water.
        var action = WaterPadRules.bucketAction(isFilled(state),stack.is(Items.WATER_BUCKET),stack.is(Items.BUCKET));
        if (action == WaterPadRules.Action.NONE || level.isClientSide) return ItemInteractionResult.SUCCESS;
        if (!(level instanceof ServerLevel server) || !server.hasChunkAt(pos)
                || !stack.getComponentsPatch().isEmpty()) return ItemInteractionResult.SUCCESS;
        if (!server.mayInteract(player,pos)
                || !player.mayUseItemAt(pos,net.minecraft.core.Direction.UP,stack)) return ItemInteractionResult.SUCCESS;
        var target = action == WaterPadRules.Action.FILL ? CropBlocks.FILLED_WATER_PAD.get().defaultBlockState()
                : CropBlocks.WATER_PAD.get().defaultBlockState();
        if (server.getBlockEntity(pos.above()) instanceof CropSticksBlockEntity crop && crop.genome() != null) {
            var plant = CropGeneticsMod.plants().plants().get(crop.genome().plantId());
            if (plant == null || !CropConditions.matchesDeclaredSoil(target,plant.requirements())
                    || !WaterPadRules.allowsHumidity(WaterPadRules.basinHumidity(target),
                            plant.requirements().soilChemistry().humidity(), crop.genome().strength())) {
                player.displayClientMessage(Component.translatable("message.agrigenesis.water_pad.occupied"),true);
                return ItemInteractionResult.SUCCESS;
            }
        }
        var before = SoilChemistryAccess.sample(server,pos);
        var targetProfile = CropGeneticsMod.soilProfiles().sample(target);
        var saved = SoilOverrideSavedData.get(server);
        if (before.isEmpty() || targetProfile.isEmpty() || !saved.canStore(pos)) {
            player.displayClientMessage(Component.translatable("message.agrigenesis.water_pad.no_profile"),true);
            return ItemInteractionResult.SUCCESS;
        }
        ItemStack result = new ItemStack(action == WaterPadRules.Action.FILL ? Items.BUCKET : Items.WATER_BUCKET);
        boolean transferred = WaterPadRules.commitTransfer(
                () -> server.getBlockState(pos).equals(state) && server.setBlock(pos,target,3),
                () -> server.getBlockState(pos).equals(target),
                () -> saved.put(pos,target,WaterPadRules.afterTransfer(before.get(),targetProfile.get())),
                () -> player.setItemInHand(hand,ItemUtils.createFilledResult(stack,player,result)),
                () -> restorePad(server,pos,state,target,before.get(),saved));
        if (!transferred) return ItemInteractionResult.SUCCESS;
        server.playSound(null,pos,action == WaterPadRules.Action.FILL ? SoundEvents.BUCKET_EMPTY : SoundEvents.BUCKET_FILL,
                SoundSource.BLOCKS,1.0F,1.0F);
        return ItemInteractionResult.SUCCESS;
    }
}
