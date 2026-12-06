package com.sonicether.soundphysics.config;

import com.sonicether.soundphysics.SoundPhysicsMod;
import com.sonicether.soundphysics.config.blocksound.BlockDefinition;
import com.sonicether.soundphysics.config.blocksound.BlockSoundConfigBase;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;

import java.nio.file.Path;
import java.util.Map;

public class OcclusionConfig extends BlockSoundConfigBase {

    public OcclusionConfig(Path path) {
        super(path);
    }

    @Override
    public void addDefaults(Map<BlockDefinition, Float> map) {
        for (ResourceKey<BlockSoundSet> type : getVanillaBlockSoundSets()) {
            putBlockSoundSet(map, type, SoundPhysicsMod.CONFIG.defaultBlockOcclusionFactor.get());
        }

        putBlockSoundSet(map, BlockSoundSets.WOOL, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.MOSS, 0.75F);
        putBlockSoundSet(map, BlockSoundSets.HONEY_BLOCK, 0.5F);
        putBlockSoundSet(map, BlockSoundSets.GLASS, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.SNOW, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.POWDER_SNOW, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.BAMBOO, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.BAMBOO_SAPLING, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.WET_GRASS, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.MOSS_CARPET, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.WEEPING_VINES, 0F);
        putBlockSoundSet(map, BlockSoundSets.VINE, 0F);
        putBlockSoundSet(map, BlockSoundSets.SWEET_BERRY_BUSH, 0F);
        putBlockSoundSet(map, BlockSoundSets.SPORE_BLOSSOM, 0F);
        putBlockSoundSet(map, BlockSoundSets.SMALL_DRIPLEAF, 0F);
        putBlockSoundSet(map, BlockSoundSets.ROOTS, 0F);
        putBlockSoundSet(map, BlockSoundSets.POINTED_DRIPSTONE, 0F);
        putBlockSoundSet(map, BlockSoundSets.SCAFFOLDING, 0F);
        putBlockSoundSet(map, BlockSoundSets.GLOW_LICHEN, 0F);
        putBlockSoundSet(map, BlockSoundSets.CROP, 0F);
        putBlockSoundSet(map, BlockSoundSets.FUNGUS, 0F);
        putBlockSoundSet(map, BlockSoundSets.LILY_PAD, 0F);
        putBlockSoundSet(map, BlockSoundSets.LARGE_AMETHYST_BUD, 0F);
        putBlockSoundSet(map, BlockSoundSets.MEDIUM_AMETHYST_BUD, 0F);
        putBlockSoundSet(map, BlockSoundSets.SMALL_AMETHYST_BUD, 0F);
        putBlockSoundSet(map, BlockSoundSets.LADDER, 0F);
        putBlockSoundSet(map, BlockSoundSets.CHAIN, 0F);
        putBlockSoundSet(map, BlockSoundSets.SPONGE, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.WET_SPONGE, 1.5F);
        putBlockSoundSet(map, BlockSoundSets.SCULK, 1.25F);
        putBlockSoundSet(map, BlockSoundSets.COPPER_GRATE, 0.1F);
        putBlockSoundSet(map, BlockSoundSets.AMETHYST_CLUSTER, 0F);
        putBlockSoundSet(map, BlockSoundSets.BIG_DRIPLEAF, 0F);
        putBlockSoundSet(map, BlockSoundSets.ICE_CRYSTAL, 0F);
        putBlockSoundSet(map, BlockSoundSets.ICICLE, 0F);
        putBlockSoundSet(map, BlockSoundSets.SULFUR_SPIKE, 0F);

        putBlock(map, Blocks.WATER, 0.25F);
        putBlock(map, Blocks.LAVA, 0.75F);
        putBlock(map, Blocks.JUKEBOX, 0F);
    }

    @Override
    public Float getDefaultValue() {
        return SoundPhysicsMod.CONFIG.defaultBlockOcclusionFactor.get();
    }
}
