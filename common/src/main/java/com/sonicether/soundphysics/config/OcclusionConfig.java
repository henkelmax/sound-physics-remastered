package com.sonicether.soundphysics.config;

import com.sonicether.soundphysics.SoundPhysicsMod;
import com.sonicether.soundphysics.config.blocksound.BlockDefinition;
import com.sonicether.soundphysics.config.blocksound.BlockIdDefinition;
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
            putSoundType(map, type, SoundPhysicsMod.CONFIG.defaultBlockOcclusionFactor.get());
        }

        putSoundType(map, BlockSoundSets.WOOL, 1.5F);
        putSoundType(map, BlockSoundSets.MOSS, 0.75F);
        putSoundType(map, BlockSoundSets.HONEY_BLOCK, 0.5F);
        putSoundType(map, BlockSoundSets.GLASS, 0.1F);
        putSoundType(map, BlockSoundSets.SNOW, 0.1F);
        putSoundType(map, BlockSoundSets.POWDER_SNOW, 0.1F);
        putSoundType(map, BlockSoundSets.BAMBOO, 0.1F);
        putSoundType(map, BlockSoundSets.BAMBOO_SAPLING, 0.1F);
        putSoundType(map, BlockSoundSets.WET_GRASS, 0.1F);
        putSoundType(map, BlockSoundSets.MOSS_CARPET, 0.1F);
        putSoundType(map, BlockSoundSets.WEEPING_VINES, 0F);
        putSoundType(map, BlockSoundSets.VINE, 0F);
        putSoundType(map, BlockSoundSets.SWEET_BERRY_BUSH, 0F);
        putSoundType(map, BlockSoundSets.SPORE_BLOSSOM, 0F);
        putSoundType(map, BlockSoundSets.SMALL_DRIPLEAF, 0F);
        putSoundType(map, BlockSoundSets.ROOTS, 0F);
        putSoundType(map, BlockSoundSets.POINTED_DRIPSTONE, 0F);
        putSoundType(map, BlockSoundSets.SCAFFOLDING, 0F);
        putSoundType(map, BlockSoundSets.GLOW_LICHEN, 0F);
        putSoundType(map, BlockSoundSets.CROP, 0F);
        putSoundType(map, BlockSoundSets.FUNGUS, 0F);
        putSoundType(map, BlockSoundSets.LILY_PAD, 0F);
        putSoundType(map, BlockSoundSets.LARGE_AMETHYST_BUD, 0F);
        putSoundType(map, BlockSoundSets.MEDIUM_AMETHYST_BUD, 0F);
        putSoundType(map, BlockSoundSets.SMALL_AMETHYST_BUD, 0F);
        putSoundType(map, BlockSoundSets.LADDER, 0F);
        putSoundType(map, BlockSoundSets.CHAIN, 0F);

        map.put(new BlockIdDefinition(Blocks.WATER), 0.25F);
        map.put(new BlockIdDefinition(Blocks.LAVA), 0.75F);
        map.put(new BlockIdDefinition(Blocks.JUKEBOX), 0F);
    }

    @Override
    public Float getDefaultValue() {
        return SoundPhysicsMod.CONFIG.defaultBlockOcclusionFactor.get();
    }
}
