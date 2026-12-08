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
            assertTrue(l.recipeRows()>=2);
            assertTrue(l.navigationY()+20<=l.top()+l.height());
        }
        assertFalse(JournalLayout.fit(320,240).spread());
        assertTrue(JournalLayout.fit(426,240).spread());
        assertTrue(JournalLayout.fit(960,540).recipeRows()>3);
    }

    @Test void knownParentSeesCountButNeitherOtherParentNorChildEvenWhenOtherParentIsKnown() {
        var view = rules(List.of(new MutationDefinition(C,A,B,.75)));
        var hints = JournalRecipeView.forParent(A,List.of(A,B),view);
        assertEquals(1,hints.size());
        assertEquals(A,hints.getFirst().parent());
        assertNull(hints.getFirst().otherParent());
        assertNull(hints.getFirst().child());
        assertFalse(hints.toString().contains(B));
        assertFalse(hints.toString().contains(C));
        assertTrue(JournalRecipeView.forParent(B,List.of(B),view).getFirst().otherParent()==null);
    }

    @Test void childDiscoveryRevealsAllFieldsForBothParentDirectionsAndDoesNotChangeBook() {
        var discoveries = new java.util.ArrayList<>(List.of(A,B,C));
        var view = rules(List.of(new MutationDefinition(C,A,B,.75)));
        assertEquals(List.of(new JournalRecipeView.OffspringRecipe(A,B,C)),JournalRecipeView.forParent(A,discoveries,view));
        assertEquals(List.of(new JournalRecipeView.OffspringRecipe(B,A,C)),JournalRecipeView.forParent(B,discoveries,view));
        assertEquals(List.of(A,B,C),discoveries);
        assertTrue(JournalRecipeView.forParent(C,discoveries,view).isEmpty(),"Incoming recipe is not an offspring recipe");
    }

    @Test void uniqueCombinationsCountOnceButDifferentMaskedCombinationsRemainSeparate() {
        var view = rules(List.of(new MutationDefinition(C,A,B,.75),new MutationDefinition(C,B,A,.5),
                new MutationDefinition(B,A,A,.25)));
        var hints = JournalRecipeView.forParent(A,List.of(A),view);
        assertEquals(2,hints.size());
        assertTrue(hints.stream().allMatch(h -> h.otherParent()==null && h.child()==null));
        assertEquals(List.of(new JournalRecipeView.OffspringRecipe(A,B,C),
                new JournalRecipeView.OffspringRecipe(A,A,B)),JournalRecipeView.forParent(A,List.of(A,B,C),view));
    }

    @Test void reloadWorldLossAndUnknownSelectedParentDoNotInventCounts() {
        var view = rules(List.of(new MutationDefinition(C,A,B,.75)));
        assertEquals(1,JournalRecipeView.forParent(A,List.of(A),view).size());
        assertTrue(JournalRecipeView.forParent(A,List.of(A),rules(List.of())).isEmpty());
        assertTrue(JournalRecipeView.forParent(A,List.of(A),null).isEmpty());
        assertTrue(JournalRecipeView.forParent(A,List.of(C),view).isEmpty());
        assertTrue(JournalRecipeView.forParent(null,List.of(A),view).isEmpty());
    }

    @Test void crossModRecipesUseExactlyTheSameMaskingAndUnlockRules() {
        String bean="pamhc2crops:bean_plant", agave="pamhc2crops:agave_plant";
        var view = new PlantConditionsView(List.of(A,B,bean,agave).stream().map(id -> new PlantConditionsView.Entry(
                id,List.of(),PlantRequirements.defaultFarmland(),PlantConditionsView.SiteRule.NONE)).toList(),
                List.of(new MutationDefinition(bean,A,B,.5)));
        assertEquals(List.of(new JournalRecipeView.OffspringRecipe(A,null,null)),JournalRecipeView.forParent(A,List.of(A),view));
        assertEquals(List.of(new JournalRecipeView.OffspringRecipe(A,B,bean)),JournalRecipeView.forParent(A,List.of(A,bean),view));
        assertTrue(JournalRecipeView.forParent(agave,List.of(agave),view).isEmpty(),"No recipes fabricated for auto crops");
    }
    @Test void generalPageCountsUnknownCombinationsEvenInANewBookWithoutLeakingAnyIds(){
        var view=rules(List.of(new MutationDefinition(C,A,B,.75),new MutationDefinition(C,B,A,.5)));
        assertEquals(List.of(new JournalRecipeView.OffspringRecipe(null,null,null)),JournalRecipeView.forOverview(List.of(),view));
        assertEquals(List.of(new JournalRecipeView.OffspringRecipe(A,null,null)),JournalRecipeView.forOverview(List.of(A),view));
        assertEquals(List.of(new JournalRecipeView.OffspringRecipe(B,A,C)),JournalRecipeView.forOverview(List.of(C),view));
        assertTrue(JournalRecipeView.forOverview(List.of(A),null).isEmpty());
        assertTrue(JournalRecipeView.forOverview(List.of(A),rules(List.of())).isEmpty());
    }
    @Test void searchOnlyMatchesVisibleIdentitiesAndProgressUsesDeduplicatedRecipes(){
        var view=rules(List.of(new MutationDefinition(C,A,B,.75),new MutationDefinition(C,B,A,.5),
                new MutationDefinition(B,A,A,.25)));
        var masked=JournalRecipeView.forOverview(List.of(A),view);
        assertEquals(2,masked.size());
        assertEquals(0,JournalRecipeView.discoveredCount(masked));
        assertEquals(2,JournalRecipeView.matching(masked,"wheat",id->id.equals(A)?"Wheat":id).size());
        assertTrue(JournalRecipeView.matching(masked,"carrot",id->id.equals(C)?"Carrot":id).isEmpty());
        var known=JournalRecipeView.forOverview(List.of(A,B,C),view);
        assertEquals(2,JournalRecipeView.discoveredCount(known));
        assertEquals(1,JournalRecipeView.matching(known,"carrot",id->id.equals(C)?"Carrot":id).size());
        assertEquals(2,JournalRecipeView.matching(known,"potato",id->id.equals(B)?"Potato":id).size());
        assertEquals(known,JournalRecipeView.matching(known,"   ",id->id));
    }
}
