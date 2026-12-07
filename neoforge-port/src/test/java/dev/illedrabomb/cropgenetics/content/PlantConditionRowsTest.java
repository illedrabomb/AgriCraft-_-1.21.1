package dev.illedrabomb.cropgenetics.content;
import dev.illedrabomb.cropgenetics.data.*;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PlantConditionRowsTest {
    @Test void breedingTableIncludesBothParentsAndChildSoilLightAndChemistry(){
        var chem=new SoilChemistryRule(Optional.of(new SoilChemistryRule.Condition("watery",SoilChemistryRule.Comparison.EQUAL_OR_HIGHER,.1)),Optional.empty(),Optional.empty());
        var req=new PlantRequirements(10,15,Optional.empty(),Optional.of("cropgenetics:farmland_soils"),0,
                List.of(),List.of(),List.of(),List.of(),EnvironmentFilter.UNRESTRICTED,new SeasonRule(List.of("summer")),chem);
        var plants=List.of("minecraft:wheat_plant","minecraft:potato_plant","minecraft:carrot_plant").stream()
                .map(id->new PlantConditionsView.Entry(id,List.of(),req,PlantConditionsView.SiteRule.NONE)).toList();
        var mutation=new MutationDefinition(plants.get(2).plantId(),plants.get(0).plantId(),plants.get(1).plantId(),.25);
        var rows=PlantConditionRows.breeding(new PlantConditionsView(plants,List.of(mutation)),mutation);
        assertEquals(4,rows.stream().filter(PlantConditionRows.Row::heading).count());
        assertEquals(3,rows.stream().filter(r->r.label().getContents() instanceof net.minecraft.network.chat.contents.TranslatableContents c&&c.getKey().equals("conditions.cropgenetics.soil")).count());
        assertEquals(3,rows.stream().filter(r->r.label().getContents() instanceof net.minecraft.network.chat.contents.TranslatableContents c&&c.getKey().equals("conditions.cropgenetics.water")).count());
        String text=rows.toString();assertTrue(text.contains("watery"));assertTrue(text.contains("summer"));assertTrue(text.contains("25.0"));assertTrue(text.contains("10 – 15"));
    }
    @Test void anUnrestrictedPlantDisplaysNoInventedWaterRequirement(){
        var rows=PlantConditionRows.plant(new PlantConditionsView.Entry("minecraft:wheat_plant",List.of(),PlantRequirements.defaultFarmland(),PlantConditionsView.SiteRule.NONE));
        assertEquals(5,rows.size());
        assertFalse(rows.toString().contains("watery"));
    }
}
