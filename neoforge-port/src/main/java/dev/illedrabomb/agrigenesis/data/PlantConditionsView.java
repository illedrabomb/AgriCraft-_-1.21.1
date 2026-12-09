package dev.illedrabomb.agrigenesis.data;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/**
 * Public, immutable projection of one authoritative server catalogue for a
 * future client information view. Never contains genomes, player discoveries,
 * inventory data or the reload diagnostics. Includes public breeding recipes.
 *
 * <p>This is deliberately not a network payload: a separate, versioned and
 * size-checked wire codec must be reviewed before exposing it to clients.
 */
public record PlantConditionsView(List<Entry> plants, List<MutationDefinition> mutations) {
    public static final int MAX_PLANTS = 512;
    public static final int MAX_MUTATIONS = 1024;

    public PlantConditionsView(List<Entry> plants) { this(plants, List.of()); }

    public enum SiteRule {
        NONE, SUGAR_CANE_ADJACENT_WATER, CACTUS_CLEAR_SIDES,
        MUSHROOM_DARKNESS_EXEMPTION
    }

    public record Entry(String plantId, List<String> seedItems,
                        PlantRequirements requirements, SiteRule siteRule,
                        List<Integer> stages, List<PlantDefinition.HarvestProduct> harvestProducts) {
        public Entry(String plantId, List<String> seedItems, PlantRequirements requirements, SiteRule siteRule) {
            this(plantId, seedItems, requirements, siteRule, List.of(), List.of());
        }
        public Entry {
            stages = List.copyOf(stages);
            harvestProducts = List.copyOf(harvestProducts);
            if (stages.size() > 64 || stages.stream().anyMatch(stage -> stage < 0 || stage > 4096)
                    || harvestProducts.size() > 64)
                throw new IllegalArgumentException("Invalid public harvest or stage list");
            harvestProducts.forEach(product -> validateId(product.itemId()));
            validateId(plantId);
            seedItems = List.copyOf(seedItems);
            if (seedItems.size() > 64 || seedItems.stream().distinct().count() != seedItems.size())
                throw new IllegalArgumentException("Invalid public seed list");
            seedItems.forEach(PlantConditionsView::validateId);
            Objects.requireNonNull(requirements);
            Objects.requireNonNull(siteRule);
        }
    }

    private static void validateId(String id) {
        if (id == null || id.length() > 128
                || !id.matches("[a-z0-9_.-]+:[a-z0-9_./-]+"))
            throw new IllegalArgumentException("Invalid public plant/seed identifier");
    }

    public PlantConditionsView {
        plants = List.copyOf(plants);
        mutations = List.copyOf(mutations);
        if (mutations.size() > MAX_MUTATIONS || mutations.stream().distinct().count() != mutations.size())
            throw new IllegalArgumentException("Invalid public mutation list");
        if (plants.size() > MAX_PLANTS)
            throw new IllegalArgumentException("Too many plant conditions for public view");
        // Wire payloads must not claim two contradictory rule sets for one
        // species. Real registry snapshots are unique by ID; reject malformed
        // packets before any JEI cache can consume an ambiguous catalogue.
        var seen = new HashSet<String>();
        for (Entry plant : plants) {
            if (!seen.add(plant.plantId()))
                throw new IllegalArgumentException("Duplicate plant conditions: " + plant.plantId());
        }
        for (MutationDefinition mutation : mutations) {
            if (!seen.contains(mutation.parentA()) || !seen.contains(mutation.parentB())
                    || !seen.contains(mutation.childPlantId()))
                throw new IllegalArgumentException("Mutation references unavailable species");
        }
    }

    /** Capture a single published snapshot, never mix two reload generations. */
    public static PlantConditionsView from(AgriPlantsRegistry.Snapshot snapshot) {
        Objects.requireNonNull(snapshot);
        if (snapshot.plants().size() > MAX_PLANTS)
            throw new IllegalArgumentException("Server has more than " + MAX_PLANTS
                    + " plants; refusing incomplete client conditions");

        List<Entry> entries = new ArrayList<>();
        snapshot.plants().values().stream()
                .sorted(Comparator.comparing(PlantDefinition::id))
                .forEach(plant -> {
                    // Only unambiguous reverse mappings are advertised as
                    // plantable ordinary items. Generic genetic seeds have
                    // their species in their own data component instead.
                    List<String> validSeeds = plant.seedItems().stream()
                            .filter(seed -> plant.id().equals(snapshot.seedToPlant().get(seed)))
                            .distinct().sorted().toList();
                    entries.add(new Entry(plant.id(), validSeeds,
                            plant.requirements(), siteRule(plant.id()), plant.stages(), plant.harvestProducts()));
                });
        var mutations = snapshot.mutations().values().stream()
                .filter(m -> snapshot.plants().containsKey(m.parentA())
                        && snapshot.plants().containsKey(m.parentB())
                        && snapshot.plants().containsKey(m.childPlantId()))
                .distinct()
                .sorted(Comparator.comparing(MutationDefinition::childPlantId)
                        .thenComparing(MutationDefinition::parentA)
                        .thenComparing(MutationDefinition::parentB))
                .toList();
        return new PlantConditionsView(entries, mutations);
    }

    private static SiteRule siteRule(String id) {
        return switch (id) {
            case "minecraft:sugar_cane_plant" -> SiteRule.SUGAR_CANE_ADJACENT_WATER;
            // Cultivated cactus has no vanilla clear-side requirement.
            // Keep the legacy enum value in the wire format for compatibility.
            case "minecraft:brown_mushroom_plant", "minecraft:red_mushroom_plant" ->
                    SiteRule.MUSHROOM_DARKNESS_EXEMPTION;
            default -> SiteRule.NONE;
        };
    }
}
