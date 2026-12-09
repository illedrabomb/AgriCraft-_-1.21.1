package dev.illedrabomb.agrigenesis.content;

import com.mojang.serialization.MapCodec;
import dev.illedrabomb.agrigenesis.config.CropBalanceConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.BlockHitResult;
import javax.annotation.Nullable;

/** Separate placed experimental analyzer. */
public final class ExperimentalAnalyzerBlock extends BaseEntityBlock {
    public static final MapCodec<ExperimentalAnalyzerBlock> CODEC = simpleCodec(ExperimentalAnalyzerBlock::new);
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    private static final VoxelShape SHAPE = box(1, 0, 1, 15, 5, 15);

    public ExperimentalAnalyzerBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<net.minecraft.world.level.block.Block, BlockState> builder) {
        builder.add(FACING);
    }
    @Override @Nullable public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }
    @Override protected VoxelShape getShape(BlockState state, BlockGetter level,
                                            BlockPos pos, CollisionContext context) { return SHAPE; }
    @Override protected MapCodec<? extends ExperimentalAnalyzerBlock> codec() { return CODEC; }
    @Override protected RenderShape getRenderShape(BlockState state) { return RenderShape.MODEL; }
    @Override @Nullable public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ExperimentalAnalyzerBlockEntity(pos, state);
    }

    /**
     * Recheck a retained journal after server datapack/world reloads, even
     * when no player moves items through the analyzer. This refreshes hints
     * and repairs a missing discovery for an already analyzed stored seed.
     * Every analyzer is staggered over five seconds to spread the work.
     */
    @Override
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide) return null;
        return createTickerHelper(type, CropBlocks.EXPERIMENTAL_ANALYZER_ENTITY.get(),
                (world, pos, blockState, analyzer) -> {
                    if ((world.getGameTime() + pos.asLong()) % 100 != 0) return;
                    analyzer.reconcileBooks();
                });
    }

    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                                          Player player, BlockHitResult hit) {
        if (!(level.getBlockEntity(pos) instanceof ExperimentalAnalyzerBlockEntity analyzer)) {
            if (!level.isClientSide) player.displayClientMessage(Component.translatable("message.agrigenesis.experimental_analyzer.missing_inventory"), true);
            return InteractionResult.FAIL;
        }
        if (!player.getAbilities().instabuild) {
            if (!level.isClientSide) player.displayClientMessage(Component.translatable("message.agrigenesis.experimental_analyzer.creative_required"), true);
            return InteractionResult.FAIL;
        }
        if (!level.isClientSide) {
            if (!CropBalanceConfig.ENABLE_EXPERIMENTAL_ANALYZER.get()) {
                player.displayClientMessage(Component.translatable("message.agrigenesis.experimental_analyzer.disabled"), true);
                return InteractionResult.FAIL;
            }
            analyzer.reconcileBooks();
            var opened = player.openMenu(new SimpleMenuProvider((id, inventory, viewer) ->
                    new ExperimentalAnalyzerMenu(id, inventory, analyzer),
                    Component.translatable("container.agrigenesis.experimental_analyzer")));
            if (opened.isEmpty()) {
                player.displayClientMessage(Component.translatable("message.agrigenesis.experimental_analyzer.open_failed"), true);
                return InteractionResult.FAIL;
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override protected void onRemove(BlockState state, Level level, BlockPos pos,
                                      BlockState replacement, boolean movedByPiston) {
        if (!state.is(replacement.getBlock()) && !level.isClientSide
                && level.getBlockEntity(pos) instanceof ExperimentalAnalyzerBlockEntity analyzer)
            Containers.dropContents(level, pos, analyzer);
        super.onRemove(state, level, pos, replacement, movedByPiston);
    }
}
