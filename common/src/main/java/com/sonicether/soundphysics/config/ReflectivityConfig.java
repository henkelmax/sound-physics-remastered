package com.sonicether.soundphysics.config;

import com.sonicether.soundphysics.SoundPhysicsMod;
import com.sonicether.soundphysics.config.blocksound.BlockDefinition;
import com.sonicether.soundphysics.config.blocksound.BlockSoundConfigBase;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;

import java.nio.file.Path;
import java.util.Map;

public class ReflectivityConfig extends BlockSoundConfigBase {

    public ReflectivityConfig(Path path) {
        super(path);
    }

    @Override
    public void addDefaults(Map<BlockDefinition, Float> map) {
        for (ResourceKey<BlockSoundSet> type : getVanillaBlockSoundSets()) {
            putBlockSoundSet(map, type, SoundPhysicsMod.CONFIG.defaultBlockReflectivity.get());
        }

        putBlockSoundSet(map, BlockSoundSets.STONE, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.NETHERITE_BLOCK, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.TUFF, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.AMETHYST_BLOCK, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.BASALT, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.CALCITE, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.BONE_BLOCK, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.COPPER, 1.25F);
        putBlockSoundSet(map, BlockSoundSets.DEEPSLATE, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.DEEPSLATE_BRICKS, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.DEEPSLATE_TILES, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.POLISHED_DEEPSLATE, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.NETHER_BRICKS, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.NETHERRACK, 1.1F);
        putBlockSoundSet(map, BlockSoundSets.NETHER_GOLD_ORE, 1.1F);
        putBlockSoundSet(map, BlockSoundSets.NETHER_ORE, 1.1F);
        putBlockSoundSet(map, BlockSoundSets.NYLIUM, 1.1F);
        putBlockSoundSet(map, BlockSoundSets.STEM, 0.4F);
        putBlockSoundSet(map, BlockSoundSets.WOOL, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.HONEY_BLOCK, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.MOSS, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.MOSS_CARPET, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.SOUL_SAND, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.SOUL_SOIL, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.CORAL_BLOCK, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.METAL, 1.25F);
        putBlockSoundSet(map, BlockSoundSets.WOOD, 0.4F);
        putBlockSoundSet(map, BlockSoundSets.GRAVEL, 0.3F);
        putBlockSoundSet(map, BlockSoundSets.ROOTED_DIRT, 0.3F);
        putBlockSoundSet(map, BlockSoundSets.GRASS, 0.3F);
        putBlockSoundSet(map, BlockSoundSets.GLASS, 0.75F);
        putBlockSoundSet(map, BlockSoundSets.SAND, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.SNOW, 0.15F);
        putBlockSoundSet(map, BlockSoundSets.TUFF_BRICKS, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.POLISHED_TUFF, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.DRIPSTONE_BLOCK, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.GILDED_BLACKSTONE, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.LODESTONE, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.ANCIENT_DEBRIS, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.CHISELED_SOULSHALE, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.CINNABAR, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.SULFUR, 1.25F);
        putBlockSoundSet(map, BlockSoundSets.POTENT_SULFUR, 1.25F);
        putBlockSoundSet(map, BlockSoundSets.MUD_BRICKS, 1.1F);
        putBlockSoundSet(map, BlockSoundSets.PACKED_MUD, 0.75F);
        putBlockSoundSet(map, BlockSoundSets.RESIN, 0.25F);
        putBlockSoundSet(map, BlockSoundSets.RESIN_BRICKS, 1.1F);
        putBlockSoundSet(map, BlockSoundSets.IRON, 1.25F);
        putBlockSoundSet(map, BlockSoundSets.CHAIN, 0.25F);
        putBlockSoundSet(map, BlockSoundSets.TRIAL_SPAWNER, 0.25F);
        putBlockSoundSet(map, BlockSoundSets.SPAWNER, 0.25F);
        putBlockSoundSet(map, BlockSoundSets.VAULT, 0.25F);
        putBlockSoundSet(map, BlockSoundSets.COPPER_BULB, 1F);
        putBlockSoundSet(map, BlockSoundSets.COPPER_GRATE, 0.25F);
        putBlockSoundSet(map, BlockSoundSets.PACKED_ICE, 1F);
        putBlockSoundSet(map, BlockSoundSets.BLUE_ICE, 1F);
        putBlockSoundSet(map, BlockSoundSets.ICE, 0.75F);
        putBlockSoundSet(map, BlockSoundSets.FROSTED_ICE, 0.75F);
        putBlockSoundSet(map, BlockSoundSets.BRITTLE_ICE, 0.75F);
        putBlockSoundSet(map, BlockSoundSets.ICE_CRYSTAL, 0F);
        putBlockSoundSet(map, BlockSoundSets.ICICLE, 0F);
        putBlockSoundSet(map, BlockSoundSets.BAMBOO_WOOD, 0.4F);
        putBlockSoundSet(map, BlockSoundSets.NETHER_WOOD, 0.4F);
        putBlockSoundSet(map, BlockSoundSets.CHERRY_WOOD, 0.4F);
        putBlockSoundSet(map, BlockSoundSets.SHELF, 0.3F);
        putBlockSoundSet(map, BlockSoundSets.CREAKING_HEART, 0.3F);
        putBlockSoundSet(map, BlockSoundSets.CHISELED_BOOKSHELF, 0.3F);
        putBlockSoundSet(map, BlockSoundSets.AZALEA, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.FLOWERING_AZALEA, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.BIG_DRIPLEAF, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.SHROOMLIGHT, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.SUSPICIOUS_GRAVEL, 0.3F);
        putBlockSoundSet(map, BlockSoundSets.SUSPICIOUS_SAND, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.MUD, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.MANGROVE_ROOTS, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.MUDDY_MANGROVE_ROOTS, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.WART_BLOCK, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.SLIME_BLOCK, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.STRAW_BED, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.SCULK_CATALYST, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.SCULK_SENSOR, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.SCULK_SHRIEKER, 0.2F);
        putBlockSoundSet(map, BlockSoundSets.POWDER_SNOW, 0F);
        putBlockSoundSet(map, BlockSoundSets.SCULK, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.SPONGE, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.WET_SPONGE, 0.1F);

        putTag(map, BlockTags.LEAVES, 0.1F);
    }

    @Override
    public Float getDefaultValue() {
        return SoundPhysicsMod.CONFIG.defaultBlockReflectivity.get();
    }
}
