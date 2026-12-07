package dev.illedrabomb.cropgenetics.content;

import dev.illedrabomb.cropgenetics.data.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;

/** Public rule table shared by journal and JEI. No private genomes or local defaults. */
public final class PlantConditionRows {
    private PlantConditionRows() {}
    public record Row(Component label, Component value, List<String> icons, boolean heading) {
        public Row { icons=List.copyOf(icons); }
    }
    public static Row row(String key, Component value) {
        return new Row(Component.translatable("conditions.cropgenetics."+key),value,List.of(),false);
    }
    public static Row heading(Component title) { return new Row(title,Component.empty(),List.of(),true); }
    private static Component any() { return Component.translatable("conditions.cropgenetics.any"); }
    public static List<Row> plant(PlantConditionsView.Entry plant) {
        var rows=new ArrayList<Row>(); var r=plant.requirements();
        var icons=new ArrayList<String>(); Component soil;
        if(r.soilBlock().isPresent()) {
            String id=r.soilBlock().get(); var key=ResourceLocation.tryParse(id);
            soil=key==null?Component.literal(id):BuiltInRegistries.BLOCK.getOptional(key)
                    .map(b->b.getName()).orElse(Component.literal(id));
            if(key!=null) BuiltInRegistries.BLOCK.getOptional(key).filter(b->b.asItem()!=Items.AIR)
                    .ifPresent(b->icons.add(BuiltInRegistries.ITEM.getKey(b.asItem()).toString()));
        } else {
            String id=r.soilTag().orElse("?");
            soil=Component.translatableWithFallback("tag.block."+id.replace(':','.'),"#"+id);
            var key=ResourceLocation.tryParse(id);
            if(key!=null) BuiltInRegistries.BLOCK.getTag(TagKey.create(Registries.BLOCK,key)).ifPresent(tag->
                    tag.stream().map(h->h.value().asItem()).filter(i->i!=Items.AIR).limit(16)
                            .forEach(i->icons.add(BuiltInRegistries.ITEM.getKey(i).toString())));
        }
        rows.add(new Row(Component.translatable("conditions.cropgenetics.soil"),soil,icons,false));
        rows.add(row("light",Component.literal(r.minLight()+" – "+r.maxLight())));
        if(r.lightTolerance()>0) rows.add(row("light_tolerance",Component.literal("±"+r.lightTolerance())));
        chemistry(rows,r.soilChemistry());
        if(r.soilTag().filter("cropgenetics:farmland_soils"::equals).isPresent()
                && r.soilChemistry().humidity().map(c->SoilChemistryRule.parse(SoilChemistryRule.Humidity.class,c.category()).ordinal()
                    >=SoilChemistryRule.Humidity.WATERY.ordinal()).orElse(false))
            rows.add(row("water",Component.translatable("conditions.cropgenetics.basin")));
        if(plant.siteRule()!=PlantConditionsView.SiteRule.NONE)
            rows.add(row("site",Component.translatable("conditions.cropgenetics.site."+plant.siteRule().name().toLowerCase(Locale.ROOT))));
        location(rows,r.allowedBiomes(),r.blockedBiomes(),r.allowedDimensions(),r.blockedDimensions(),r.environment(),r.seasonRule());
        return List.copyOf(rows);
    }
    public static List<Row> breeding(PlantConditionsView view, MutationDefinition m) {
        var rows=new ArrayList<Row>();
        rows.add(row("chance",Component.literal(String.format(Locale.ROOT,"%.1f %%",100*m.chance()))));
        String[] ids={m.parentA(),m.parentB(),m.childPlantId()};
        String[] roles={"parent_a","parent_b","child"};
        for(int i=0;i<ids.length;i++) {
            String id=ids[i];
            rows.add(heading(Component.translatable("conditions.cropgenetics."+roles[i],CropSpeciesNames.label(id))));
            view.plants().stream().filter(p->p.plantId().equals(id)).findFirst().ifPresent(p->rows.addAll(plant(p)));
        }
        rows.add(heading(Component.translatable("conditions.cropgenetics.mutation")));
        chemistry(rows,m.soilChemistry());
        location(rows,m.allowedBiomes(),m.blockedBiomes(),m.allowedDimensions(),m.blockedDimensions(),m.environment(),m.seasonRule());
        return List.copyOf(rows);
    }
    private static void chemistry(List<Row> rows, SoilChemistryRule c) {
        chemical(rows,"humidity",c.humidity()); chemical(rows,"acidity",c.acidity());chemical(rows,"nutrients",c.nutrients());
    }
    private static void chemical(List<Row> rows,String key,Optional<SoilChemistryRule.Condition> condition) {
        Component value=condition.<Component>map(c->Component.translatable("soil.cropgenetics.comparison."+c.comparison().name().toLowerCase(Locale.ROOT),
                SoilProbeText.value(key,c.category()))).orElseGet(PlantConditionRows::any);
        if(condition.isPresent() && condition.get().toleranceFactor()>0) value=value.copy().append(Component.translatable(
                "conditions.cropgenetics.tolerance",condition.get().toleranceFactor()));
        rows.add(row(key,value));
    }
    private static void location(List<Row> rows,List<String> biomes,List<String> noBiomes,List<String> dimensions,List<String> noDimensions,
                                 EnvironmentFilter env,SeasonRule seasons) {
        ids(rows,"biomes",biomes);ids(rows,"blocked_biomes",noBiomes);ids(rows,"dimensions",dimensions);ids(rows,"blocked_dimensions",noDimensions);
        ids(rows,"seasons",seasons.allowedSeasons());
        env.minY().ifPresent(v->rows.add(row("min_y",Component.literal(v.toString()))));
        env.maxY().ifPresent(v->rows.add(row("max_y",Component.literal(v.toString()))));
        env.fluidId().ifPresent(v->rows.add(row("fluid",Component.literal(v))));
    }
    private static void ids(List<Row> rows,String key,List<String> ids) {
        if(!ids.isEmpty())rows.add(row(key,Component.literal(String.join(", ",ids))));
    }
}
