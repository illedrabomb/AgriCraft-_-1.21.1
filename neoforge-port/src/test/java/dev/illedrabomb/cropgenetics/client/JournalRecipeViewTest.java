package dev.illedrabomb.cropgenetics.client;

import dev.illedrabomb.cropgenetics.content.SeedJournalItem;
import dev.illedrabomb.cropgenetics.data.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JournalRecipeViewTest {
    private static final String A="minecraft:wheat_plant", B="minecraft:potato_plant", C="minecraft:carrot_plant";
    private PlantConditionsView rules(List<MutationDefinition> mutations) {
        return new PlantConditionsView(List.of(A,B,C).stream().map(id -> new PlantConditionsView.Entry(
                id,List.of(),PlantRequirements.defaultFarmland(),PlantConditionsView.SiteRule.NONE)).toList(), mutations);
    }
    @Test void childDiscoveryRevealsIllustratedRecipeWithoutMutatingBookDiscoveries() {
        var discoveries = new java.util.ArrayList<>(List.of(C));
        var hints=JournalRecipeView.forBook(discoveries,rules(List.of(new MutationDefinition(C,A,B,.75))));
        assertEquals(List.of(new SeedJournalItem.MutationHint(A,B,C)),hints);
        assertEquals(List.of(C),discoveries);
        assertTrue(JournalRecipeView.forBook(List.of(A,B),rules(List.of(new MutationDefinition(C,A,B,.75)))).isEmpty());
    }
    @Test void reloadOrWorldLossRemovesStaleRecipesWithoutReinsertingBook() {
        assertFalse(JournalRecipeView.forBook(List.of(C),rules(List.of(new MutationDefinition(C,A,B,.75)))).isEmpty());
        assertTrue(JournalRecipeView.forBook(List.of(C),rules(List.of())).isEmpty());
        assertTrue(JournalRecipeView.forBook(List.of(C),null).isEmpty());
    }
    @Test void layoutFitsMinimumAndCommonScaledWindows() {
        for(var size:List.of(new int[]{320,240},new int[]{426,240},new int[]{960,540})) {
            var l=JournalLayout.fit(size[0],size[1]);
            assertTrue(l.left()>=0 && l.top()>=0);
            assertTrue(l.left()+l.width()<=size[0] && l.top()+l.height()<=size[1]);
            assertTrue(l.pageWidth()>=160);
            assertTrue(l.navigationY()+20<=l.top()+l.height());
        }
        assertFalse(JournalLayout.fit(320,240).spread());
        assertTrue(JournalLayout.fit(426,240).spread());
    }
}
