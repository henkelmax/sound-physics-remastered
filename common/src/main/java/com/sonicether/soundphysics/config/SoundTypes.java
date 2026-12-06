package com.sonicether.soundphysics.config;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class SoundTypes {

    private static final Map<String, ResourceKey<BlockSoundSet>> LEGACY_NAMES;

    static {
        Map<String, ResourceKey<BlockSoundSet>> names = new HashMap<>();

        names.put("WOOD", BlockSoundSets.WOOD);
        names.put("GRAVEL", BlockSoundSets.GRAVEL);
        names.put("GRASS", BlockSoundSets.GRASS);
        names.put("LILY_PAD", BlockSoundSets.LILY_PAD);
        names.put("STONE", BlockSoundSets.STONE);
        names.put("METAL", BlockSoundSets.METAL);
        names.put("GLASS", BlockSoundSets.GLASS);
        names.put("WOOL", BlockSoundSets.WOOL);
        names.put("SAND", BlockSoundSets.SAND);
        names.put("SNOW", BlockSoundSets.SNOW);
        names.put("POWDER_SNOW", BlockSoundSets.POWDER_SNOW);
        names.put("LADDER", BlockSoundSets.LADDER);
        names.put("ANVIL", BlockSoundSets.ANVIL);
        names.put("SLIME_BLOCK", BlockSoundSets.SLIME_BLOCK);
        names.put("HONEY_BLOCK", BlockSoundSets.HONEY_BLOCK);
        names.put("WET_GRASS", BlockSoundSets.WET_GRASS);
        names.put("CORAL_BLOCK", BlockSoundSets.CORAL_BLOCK);
        names.put("BAMBOO", BlockSoundSets.BAMBOO);
        names.put("BAMBOO_SAPLING", BlockSoundSets.BAMBOO_SAPLING);
        names.put("SCAFFOLDING", BlockSoundSets.SCAFFOLDING);
        names.put("SWEET_BERRY_BUSH", BlockSoundSets.SWEET_BERRY_BUSH);
        names.put("CROP", BlockSoundSets.CROP);
        names.put("HARD_CROP", BlockSoundSets.HARD_CROP);
        names.put("VINE", BlockSoundSets.VINE);
        names.put("NETHER_WART", BlockSoundSets.NETHER_WART);
        names.put("LANTERN", BlockSoundSets.LANTERN);
        names.put("STEM", BlockSoundSets.STEM);
        names.put("NYLIUM", BlockSoundSets.NYLIUM);
        names.put("FUNGUS", BlockSoundSets.FUNGUS);
        names.put("ROOTS", BlockSoundSets.ROOTS);
        names.put("SHROOMLIGHT", BlockSoundSets.SHROOMLIGHT);
        names.put("WEEPING_VINES", BlockSoundSets.WEEPING_VINES);
        names.put("TWISTING_VINES", BlockSoundSets.WEEPING_VINES);
        names.put("SOUL_SAND", BlockSoundSets.SOUL_SAND);
        names.put("SOUL_SOIL", BlockSoundSets.SOUL_SOIL);
        names.put("BASALT", BlockSoundSets.BASALT);
        names.put("WART_BLOCK", BlockSoundSets.WART_BLOCK);
        names.put("NETHERRACK", BlockSoundSets.NETHERRACK);
        names.put("NETHER_BRICKS", BlockSoundSets.NETHER_BRICKS);
        names.put("NETHER_SPROUTS", BlockSoundSets.NETHER_SPROUTS);
        names.put("NETHER_ORE", BlockSoundSets.NETHER_ORE);
        names.put("BONE_BLOCK", BlockSoundSets.BONE_BLOCK);
        names.put("NETHERITE_BLOCK", BlockSoundSets.NETHERITE_BLOCK);
        names.put("ANCIENT_DEBRIS", BlockSoundSets.ANCIENT_DEBRIS);
        names.put("LODESTONE", BlockSoundSets.LODESTONE);
        names.put("CHAIN", BlockSoundSets.CHAIN);
        names.put("NETHER_GOLD_ORE", BlockSoundSets.NETHER_GOLD_ORE);
        names.put("GILDED_BLACKSTONE", BlockSoundSets.GILDED_BLACKSTONE);
        names.put("CANDLE", BlockSoundSets.CANDLE);
        names.put("AMETHYST", BlockSoundSets.AMETHYST_BLOCK);
        names.put("AMETHYST_CLUSTER", BlockSoundSets.AMETHYST_CLUSTER);
        names.put("SMALL_AMETHYST_BUD", BlockSoundSets.SMALL_AMETHYST_BUD);
        names.put("MEDIUM_AMETHYST_BUD", BlockSoundSets.MEDIUM_AMETHYST_BUD);
        names.put("LARGE_AMETHYST_BUD", BlockSoundSets.LARGE_AMETHYST_BUD);
        names.put("TUFF", BlockSoundSets.TUFF);
        names.put("TUFF_BRICKS", BlockSoundSets.TUFF_BRICKS);
        names.put("POLISHED_TUFF", BlockSoundSets.POLISHED_TUFF);
        names.put("CALCITE", BlockSoundSets.CALCITE);
        names.put("DRIPSTONE_BLOCK", BlockSoundSets.DRIPSTONE_BLOCK);
        names.put("POINTED_DRIPSTONE", BlockSoundSets.POINTED_DRIPSTONE);
        names.put("COPPER", BlockSoundSets.COPPER);
        names.put("COPPER_BULB", BlockSoundSets.COPPER_BULB);
        names.put("COPPER_GRATE", BlockSoundSets.COPPER_GRATE);
        names.put("COPPER_GOLEM_STATUE", BlockSoundSets.COPPER_GOLEM_STATUE);
        names.put("CAVE_VINES", BlockSoundSets.CAVE_VINES);
        names.put("SPORE_BLOSSOM", BlockSoundSets.SPORE_BLOSSOM);
        names.put("CACTUS_FLOWER", BlockSoundSets.CACTUS_FLOWER);
        names.put("AZALEA", BlockSoundSets.AZALEA);
        names.put("FLOWERING_AZALEA", BlockSoundSets.FLOWERING_AZALEA);
        names.put("MOSS_CARPET", BlockSoundSets.MOSS_CARPET);
        names.put("PINK_PETALS", BlockSoundSets.PINK_PETALS);
        names.put("LEAF_LITTER", BlockSoundSets.LEAF_LITTER);
        names.put("MOSS", BlockSoundSets.MOSS);
        names.put("BIG_DRIPLEAF", BlockSoundSets.BIG_DRIPLEAF);
        names.put("SMALL_DRIPLEAF", BlockSoundSets.SMALL_DRIPLEAF);
        names.put("ROOTED_DIRT", BlockSoundSets.ROOTED_DIRT);
        names.put("HANGING_ROOTS", BlockSoundSets.HANGING_ROOTS);
        names.put("AZALEA_LEAVES", BlockSoundSets.AZALEA_LEAVES);
        names.put("SCULK_SENSOR", BlockSoundSets.SCULK_SENSOR);
        names.put("SCULK_CATALYST", BlockSoundSets.SCULK_CATALYST);
        names.put("SCULK", BlockSoundSets.SCULK);
        names.put("SCULK_VEIN", BlockSoundSets.SCULK_VEIN);
        names.put("SCULK_SHRIEKER", BlockSoundSets.SCULK_SHRIEKER);
        names.put("GLOW_LICHEN", BlockSoundSets.GLOW_LICHEN);
        names.put("DEEPSLATE", BlockSoundSets.DEEPSLATE);
        names.put("DEEPSLATE_BRICKS", BlockSoundSets.DEEPSLATE_BRICKS);
        names.put("DEEPSLATE_TILES", BlockSoundSets.DEEPSLATE_TILES);
        names.put("POLISHED_DEEPSLATE", BlockSoundSets.POLISHED_DEEPSLATE);
        names.put("FROGLIGHT", BlockSoundSets.FROGLIGHT);
        names.put("FROGSPAWN", BlockSoundSets.FROGSPAWN);
        names.put("MANGROVE_ROOTS", BlockSoundSets.MANGROVE_ROOTS);
        names.put("MUDDY_MANGROVE_ROOTS", BlockSoundSets.MUDDY_MANGROVE_ROOTS);
        names.put("MUD", BlockSoundSets.MUD);
        names.put("MUD_BRICKS", BlockSoundSets.MUD_BRICKS);
        names.put("PACKED_MUD", BlockSoundSets.PACKED_MUD);
        names.put("HANGING_SIGN", BlockSoundSets.HANGING_SIGN);
        names.put("NETHER_WOOD_HANGING_SIGN", BlockSoundSets.NETHER_WOOD_HANGING_SIGN);
        names.put("BAMBOO_WOOD_HANGING_SIGN", BlockSoundSets.BAMBOO_WOOD_HANGING_SIGN);
        names.put("BAMBOO_WOOD", BlockSoundSets.BAMBOO_WOOD);
        names.put("NETHER_WOOD", BlockSoundSets.NETHER_WOOD);
        names.put("CHERRY_WOOD", BlockSoundSets.CHERRY_WOOD);
        names.put("CHERRY_SAPLING", BlockSoundSets.CHERRY_SAPLING);
        names.put("CHERRY_LEAVES", BlockSoundSets.CHERRY_LEAVES);
        names.put("CHERRY_WOOD_HANGING_SIGN", BlockSoundSets.CHERRY_WOOD_HANGING_SIGN);
        names.put("CHISELED_BOOKSHELF", BlockSoundSets.CHISELED_BOOKSHELF);
        names.put("SHELF", BlockSoundSets.SHELF);
        names.put("SUSPICIOUS_SAND", BlockSoundSets.SUSPICIOUS_SAND);
        names.put("SUSPICIOUS_GRAVEL", BlockSoundSets.SUSPICIOUS_GRAVEL);
        names.put("DECORATED_POT", BlockSoundSets.DECORATED_POT);
        names.put("DECORATED_POT_CRACKED", BlockSoundSets.DECORATED_POT_CRACKED);
        names.put("TRIAL_SPAWNER", BlockSoundSets.TRIAL_SPAWNER);
        names.put("SPONGE", BlockSoundSets.SPONGE);
        names.put("WET_SPONGE", BlockSoundSets.WET_SPONGE);
        names.put("VAULT", BlockSoundSets.VAULT);
        names.put("CREAKING_HEART", BlockSoundSets.CREAKING_HEART);
        names.put("HEAVY_CORE", BlockSoundSets.HEAVY_CORE);
        names.put("COBWEB", BlockSoundSets.COBWEB);
        names.put("SPAWNER", BlockSoundSets.SPAWNER);
        names.put("RESIN", BlockSoundSets.RESIN);
        names.put("RESIN_BRICKS", BlockSoundSets.RESIN_BRICKS);
        names.put("IRON", BlockSoundSets.IRON);
        names.put("DRIED_GHAST", BlockSoundSets.DRIED_GHAST);
        names.put("SULFUR", BlockSoundSets.SULFUR);
        names.put("POTENT_SULFUR", BlockSoundSets.POTENT_SULFUR);
        names.put("SULFUR_SPIKE", BlockSoundSets.SULFUR_SPIKE);
        names.put("CINNABAR", BlockSoundSets.CINNABAR);
        names.put("SHELF_MUSHROOM", BlockSoundSets.SHELF_MUSHROOM);
        names.put("POPLAR_LEAVES", BlockSoundSets.POPLAR_LEAVES);
        names.put("STRAW_BED", BlockSoundSets.STRAW_BED);
        names.put("RED_SHRUB", BlockSoundSets.RED_SHRUB);

        LEGACY_NAMES = Collections.unmodifiableMap(names);
    }

    @Nullable
    public static ResourceKey<BlockSoundSet> fromLegacyName(String name) {
        return LEGACY_NAMES.get(name);
    }

}
