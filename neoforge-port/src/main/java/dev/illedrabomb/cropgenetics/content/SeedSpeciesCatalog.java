package dev.illedrabomb.cropgenetics.content;

import java.util.List;

/**
 * Stable built-in species order shared by the creative tab, JEI and
 * the seed_species item-model predicate. The index is part of the visual
 * resource contract: changes must be reflected in genetic_seed.json.
 */
public final class SeedSpeciesCatalog {
    private SeedSpeciesCatalog() {}

    public static final List<String> DEFAULT_SPECIES = List.of(
            "minecraft:wheat_plant",
            "minecraft:carrot_plant",
            "minecraft:potato_plant",
            "minecraft:beet_root_plant",
            "minecraft:nether_wart_plant",
            "minecraft:melon_plant",
            "minecraft:pumpkin_plant",
            "minecraft:cornflower_plant",
            "minecraft:poppy_plant",
            "minecraft:dandelion_plant",
            "minecraft:cactus_plant",
            "minecraft:sugar_cane_plant",
            "minecraft:bamboo_plant",
            "minecraft:sweet_berry_plant",
            "minecraft:brown_mushroom_plant",
            "minecraft:red_mushroom_plant",
            "minecraft:allium_plant",
            "minecraft:bluet_plant",
            "minecraft:daisy_plant",
            "minecraft:lily_plant",
            "minecraft:orchid_plant",
            "minecraft:orange_tulip_plant",
            "minecraft:pink_tulip_plant",
            "minecraft:red_tulip_plant",
            "minecraft:white_tulip_plant",
            "minecraft:wither_rose_plant",
            "minecraft:crimson_fungus_plant",
            "minecraft:warped_fungus_plant",
            "minecraft:kelp_plant",
            "minecraft:sea_grass_plant",
            "minecraft:sea_pickle_plant",
            "minecraft:sunflower_plant",
            "minecraft:lilac_plant",
            "minecraft:rose_bush_plant",
            "minecraft:peony_plant",
            "minecraft:torchflower_plant",
            "minecraft:pitcher_plant",
            "minecraft:cocoa_plant",
            "minecraft:glow_berry_plant",
            "minecraft:pink_petals_plant",
            "minecraft:spore_blossom_plant",
            "minecraft:chorus_flower_plant");
    /** Known Vanilla entry items for JEI help and journal illustrations. */
    public static String vanillaSeedForSpecies(String id) {
        return switch (id) {
            case "minecraft:wheat_plant" -> "minecraft:wheat_seeds";
            case "minecraft:carrot_plant" -> "minecraft:carrot";
            case "minecraft:potato_plant" -> "minecraft:potato";
            case "minecraft:beet_root_plant" -> "minecraft:beetroot_seeds";
            case "minecraft:nether_wart_plant" -> "minecraft:nether_wart";
            case "minecraft:melon_plant" -> "minecraft:melon_seeds";
            case "minecraft:pumpkin_plant" -> "minecraft:pumpkin_seeds";
            case "minecraft:cornflower_plant" -> "minecraft:cornflower";
            case "minecraft:poppy_plant" -> "minecraft:poppy";
            case "minecraft:dandelion_plant" -> "minecraft:dandelion";
            case "minecraft:cactus_plant" -> "minecraft:cactus";
            case "minecraft:sugar_cane_plant" -> "minecraft:sugar_cane";
            case "minecraft:bamboo_plant" -> "minecraft:bamboo";
            case "minecraft:sweet_berry_plant" -> "minecraft:sweet_berries";
            case "minecraft:brown_mushroom_plant" -> "minecraft:brown_mushroom";
            case "minecraft:red_mushroom_plant" -> "minecraft:red_mushroom";
            case "minecraft:allium_plant" -> "minecraft:allium";
            case "minecraft:bluet_plant" -> "minecraft:azure_bluet";
            case "minecraft:daisy_plant" -> "minecraft:oxeye_daisy";
            case "minecraft:lily_plant" -> "minecraft:lily_of_the_valley";
            case "minecraft:orchid_plant" -> "minecraft:blue_orchid";
            case "minecraft:orange_tulip_plant" -> "minecraft:orange_tulip";
            case "minecraft:pink_tulip_plant" -> "minecraft:pink_tulip";
            case "minecraft:red_tulip_plant" -> "minecraft:red_tulip";
            case "minecraft:white_tulip_plant" -> "minecraft:white_tulip";
            case "minecraft:wither_rose_plant" -> "minecraft:wither_rose";
            case "minecraft:crimson_fungus_plant" -> "minecraft:crimson_fungus";
            case "minecraft:warped_fungus_plant" -> "minecraft:warped_fungus";
            case "minecraft:kelp_plant" -> "minecraft:kelp";
            case "minecraft:sea_grass_plant" -> "minecraft:seagrass";
            case "minecraft:sea_pickle_plant" -> "minecraft:sea_pickle";
            case "minecraft:sunflower_plant" -> "minecraft:sunflower";
            case "minecraft:lilac_plant" -> "minecraft:lilac";
            case "minecraft:rose_bush_plant" -> "minecraft:rose_bush";
            case "minecraft:peony_plant" -> "minecraft:peony";
            case "minecraft:torchflower_plant" -> "minecraft:torchflower_seeds";
            case "minecraft:pitcher_plant" -> "minecraft:pitcher_pod";
            case "minecraft:cocoa_plant" -> "minecraft:cocoa_beans";
            case "minecraft:glow_berry_plant" -> "minecraft:glow_berries";
            case "minecraft:pink_petals_plant" -> "minecraft:pink_petals";
            case "minecraft:spore_blossom_plant" -> "minecraft:spore_blossom";
            case "minecraft:chorus_flower_plant" -> "minecraft:chorus_flower";
            default -> null;
        };
    }

    public static String vanillaProduceForSpecies(String id) {
        if (id == null) return null;
        return switch (id) {
            case "minecraft:wheat_plant" -> "minecraft:wheat";
            case "minecraft:beet_root_plant" -> "minecraft:beetroot";
            case "minecraft:melon_plant" -> "minecraft:melon";
            case "minecraft:pumpkin_plant" -> "minecraft:pumpkin";
            case "minecraft:torchflower_plant" -> "minecraft:torchflower";
            case "minecraft:pitcher_plant" -> "minecraft:pitcher_plant";
            default -> vanillaSeedForSpecies(id);
        };
    }
}
