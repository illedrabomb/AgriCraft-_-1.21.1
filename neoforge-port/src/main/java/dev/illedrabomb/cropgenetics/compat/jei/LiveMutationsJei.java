package dev.illedrabomb.cropgenetics.compat.jei;

import dev.illedrabomb.cropgenetics.CropGeneticsMod;
import dev.illedrabomb.cropgenetics.client.ClientPlantConditions;
import dev.illedrabomb.cropgenetics.content.CropItems;
import dev.illedrabomb.cropgenetics.data.MutationDefinition;
import dev.illedrabomb.cropgenetics.data.PlantConditionsView;
import dev.illedrabomb.cropgenetics.genetics.Genome;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.ingredients.ITypedIngredient;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Public server recipes only. No journal, genomes or local datapack guesses. */
public final class LiveMutationsJei {
    private static final RecipeType<Info> TYPE = RecipeType.create(
            CropGeneticsMod.MOD_ID, "breeding", Info.class);
    private static final int MAX_CACHE = PlantConditionsView.MAX_MUTATIONS * 8;
    private static final Map<Key, Info> CACHE = new HashMap<>();
    private static List<Info> visible = List.of();
    private static IJeiRuntime runtime;
    private static boolean cacheFull;
    private LiveMutationsJei() {}

    private record Key(MutationDefinition mutation, List<String> seedsA,
                       List<String> seedsB, List<String> seedsChild) {}
    private record Info(Key key, List<ITypedIngredient<?>> a,
                        List<ITypedIngredient<?>> b, List<ITypedIngredient<?>> child) {}

    public static void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new Category(registration.getJeiHelpers().getGuiHelper()
                .createDrawableItemStack(CropItems.GENETIC_SEED.get().getDefaultInstance())));
    }

    public static void available(IJeiRuntime jei) {
        unavailable();
        runtime = jei;
        // A persistent status page remains reachable even before rules arrive.
        var generic = typed(List.of(CropItems.GENETIC_SEED.get().getDefaultInstance()));
        jei.getRecipeManager().addRecipes(TYPE, List.of(new Info(null, generic, List.of(), List.of())));
        refresh();
    }

    public static void unavailable() {
        runtime = null;
        CACHE.clear();
        visible = List.of();
        cacheFull = false;
    }

    public static void refresh() {
        if (runtime == null) return;
        var manager = runtime.getRecipeManager();
        if (!visible.isEmpty()) manager.hideRecipes(TYPE, visible);
        var next = new ArrayList<Info>();
        var added = new ArrayList<Info>();
        cacheFull = false;
        ClientPlantConditions.current().ifPresent(view -> {
            for (var mutation : view.mutations()) {
                Key key = key(view, mutation);
                Info info = CACHE.get(key);
                if (info == null) {
                    if (CACHE.size() >= MAX_CACHE) { cacheFull = true; continue; }
                    info = new Info(key, ingredients(mutation.parentA(), key.seedsA()),
                            ingredients(mutation.parentB(), key.seedsB()),
                            ingredients(mutation.childPlantId(), key.seedsChild()));
                    CACHE.put(key, info);
                    added.add(info);
                }
                next.add(info);
            }
        });
        if (!added.isEmpty()) manager.addRecipes(TYPE, added);
        if (!next.isEmpty()) manager.unhideRecipes(TYPE, next);
        visible = List.copyOf(next);
    }

    private static List<String> seeds(PlantConditionsView view, String id) {
        return view.plants().stream().filter(p -> p.plantId().equals(id))
                .findFirst().orElseThrow().seedItems();
    }

    private static Key key(PlantConditionsView view, MutationDefinition m) {
        return new Key(m, seeds(view, m.parentA()), seeds(view, m.parentB()),
                seeds(view, m.childPlantId()));
    }

    private static List<ITypedIngredient<?>> ingredients(String plant, List<String> seeds) {
        var stacks = new ArrayList<ItemStack>();
        // Baseline genes are display placeholders, never actual player genes.
        stacks.add(CropItems.seedWithGenome(Genome.basic(plant)));
        for (String id : seeds) {
            BuiltInRegistries.ITEM.getOptional(ResourceLocation.parse(id))
                    .filter(item -> item != Items.AIR).ifPresent(item -> stacks.add(new ItemStack(item)));
        }
        return typed(stacks);
    }

    private static List<ITypedIngredient<?>> typed(List<ItemStack> stacks) {
        return stacks.stream().map(stack -> runtime.getIngredientManager()
                        .createTypedIngredient(VanillaTypes.ITEM_STACK, stack, false))
                .flatMap(Optional::stream).<ITypedIngredient<?>>map(i -> i).toList();
    }

    private static List<FormattedText> description(Info info) {
        var current = ClientPlantConditions.current();
        if (info.key() == null)
            return List.of(Component.translatable(cacheFull
                    ? "jei.cropgenetics.conditions.cache_limit"
                    : current.isEmpty() ? "jei.cropgenetics.conditions.pending"
                    : "jei.cropgenetics.breeding.ready"));
        var m = info.key().mutation();
        // Open JEI pages can outlive a logout, reload or seed mapping change.
        if (current.isEmpty() || !current.get().mutations().contains(m)
                || !info.key().equals(key(current.get(), m)))
            return List.of(Component.translatable("jei.cropgenetics.conditions.stale"));
        var lines = new ArrayList<FormattedText>();
        lines.add(Component.translatable("jei.cropgenetics.breeding.setup"));
        lines.add(Component.translatable("jei.cropgenetics.breeding.wait"));
        lines.add(Component.translatable("jei.cropgenetics.breeding.chance",
                String.format(java.util.Locale.ROOT, "%.1f", m.chance() * 100)));
        lines.add(Component.translatable("jei.cropgenetics.breeding.cap"));
        lines.add(Component.translatable("jei.cropgenetics.breeding.site"));
        // Reuse the reviewed rules renderer for every additional mutation constraint.
        lines.addAll(PlantConditionsText.extraLines(m));
        return List.copyOf(lines);
    }

    private static List<dev.illedrabomb.cropgenetics.content.PlantConditionRows.Row> tableRows(Info recipe) {
        var current=ClientPlantConditions.current();
        if(recipe.key()==null || current.isEmpty() || !current.get().mutations().contains(recipe.key().mutation())
                || !recipe.key().equals(key(current.get(),recipe.key().mutation())))
            return description(recipe).stream().map(t->dev.illedrabomb.cropgenetics.content.PlantConditionRows.row(
                    "status",Component.literal(t.getString()))).toList();
        var rows=new ArrayList<dev.illedrabomb.cropgenetics.content.PlantConditionRows.Row>();
        rows.add(dev.illedrabomb.cropgenetics.content.PlantConditionRows.row("setup",Component.translatable("conditions.cropgenetics.cross_sticks")));
        rows.addAll(dev.illedrabomb.cropgenetics.content.PlantConditionRows.breeding(current.get(),recipe.key().mutation()));
        return List.copyOf(rows);
    }

    private record Category(IDrawable icon) implements IRecipeCategory<Info> {
        @Override public RecipeType<Info> getRecipeType() { return TYPE; }
        @Override public Component getTitle() {
            return Component.translatable("jei.cropgenetics.breeding.title");
        }
        @Override public int getWidth() { return 170; }
        @Override public int getHeight() { return 150; }
        @Override public IDrawable getIcon() { return icon; }
        @Override public void setRecipe(IRecipeLayoutBuilder builder, Info recipe, IFocusGroup focuses) {
            var a = builder.addInputSlot(8, 3).setStandardSlotBackground();
            recipe.a().forEach(a::addTypedIngredient);
            if (recipe.key() == null) return;
            var b = builder.addInputSlot(56, 3).setStandardSlotBackground();
            var child = builder.addOutputSlot(130, 3).setStandardSlotBackground();
            recipe.b().forEach(b::addTypedIngredient);
            recipe.child().forEach(child::addTypedIngredient);
        }
        @Override public void createRecipeExtras(IRecipeExtrasBuilder builder, Info recipe, IFocusGroup focuses) {
            if(recipe.key()!=null)builder.addRecipeArrow(90,3);
            var widget=new ConditionsTableWidget(0,27,170,123,()->tableRows(recipe));
            builder.addWidget(widget);builder.addGuiEventListener(widget);
        }
        @Override public void draw(Info recipe, mezz.jei.api.gui.ingredient.IRecipeSlotsView slots,
                                   net.minecraft.client.gui.GuiGraphics graphics, double mouseX, double mouseY) {
            if (recipe.key() == null) return;
            var font = net.minecraft.client.Minecraft.getInstance().font;
            graphics.drawString(font, "+", 36, 7, 0x404040, false);

        }
    }
}
