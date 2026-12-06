package com.sonicether.soundphysics.config;

import com.sonicether.soundphysics.SoundPhysicsMod;
import com.sonicether.soundphysics.config.blocksound.BlockDefinition;
import com.sonicether.soundphysics.config.blocksound.BlockSoundConfigBase;
import net.minecraft.resources.ResourceKey;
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
            putSoundType(map, type, SoundPhysicsMod.CONFIG.defaultBlockReflectivity.get());
        }

        putSoundType(map, BlockSoundSets.STONE, 1.5F);
        putSoundType(map, BlockSoundSets.NETHERITE_BLOCK, 1.5F);
        putSoundType(map, BlockSoundSets.TUFF, 1.5F);
        putSoundType(map, BlockSoundSets.AMETHYST_BLOCK, 1.5F);
        putSoundType(map, BlockSoundSets.BASALT, 1.5F);
        putSoundType(map, BlockSoundSets.CALCITE, 1.5F);
        putSoundType(map, BlockSoundSets.BONE_BLOCK, 1.5F);
        putSoundType(map, BlockSoundSets.COPPER, 1.25F);
        putSoundType(map, BlockSoundSets.DEEPSLATE, 1.5F);
        putSoundType(map, BlockSoundSets.DEEPSLATE_BRICKS, 1.5F);
        putSoundType(map, BlockSoundSets.DEEPSLATE_TILES, 1.5F);
        putSoundType(map, BlockSoundSets.POLISHED_DEEPSLATE, 1.5F);
        putSoundType(map, BlockSoundSets.NETHER_BRICKS, 1.5F);
        putSoundType(map, BlockSoundSets.NETHERRACK, 1.1F);
        putSoundType(map, BlockSoundSets.NETHER_GOLD_ORE, 1.1F);
        putSoundType(map, BlockSoundSets.NETHER_ORE, 1.1F);
        putSoundType(map, BlockSoundSets.STEM, 0.4F);
        putSoundType(map, BlockSoundSets.WOOL, 0.1F);
        putSoundType(map, BlockSoundSets.HONEY_BLOCK, 0.1F);
        putSoundType(map, BlockSoundSets.MOSS, 0.1F);
        putSoundType(map, BlockSoundSets.SOUL_SAND, 0.2F);
        putSoundType(map, BlockSoundSets.SOUL_SOIL, 0.2F);
        putSoundType(map, BlockSoundSets.CORAL_BLOCK, 0.2F);
        putSoundType(map, BlockSoundSets.METAL, 1.25F);
        putSoundType(map, BlockSoundSets.WOOD, 0.4F);
        putSoundType(map, BlockSoundSets.GRAVEL, 0.3F);
        putSoundType(map, BlockSoundSets.GRASS, 0.3F);
        putSoundType(map, BlockSoundSets.GLASS, 0.75F);
        putSoundType(map, BlockSoundSets.SAND, 0.2F);
        putSoundType(map, BlockSoundSets.SNOW, 0.15F);
    }

    @Override
    public Float getDefaultValue() {
        return SoundPhysicsMod.CONFIG.defaultBlockReflectivity.get();
    }
}
