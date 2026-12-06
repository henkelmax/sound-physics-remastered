package com.sonicether.soundphysics.config.blocksound;

import java.io.IOException;
import java.nio.file.Path;
import java.util.*;
import javax.annotation.Nullable;

import com.sonicether.soundphysics.Loggers;
import com.sonicether.soundphysics.config.ConfigUtils;
import de.maxhenkel.configbuilder.CommentedProperties;
import de.maxhenkel.configbuilder.CommentedPropertyConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockState;

public abstract class BlockSoundConfigBase extends CommentedPropertyConfig {

    @Nullable
    private static List<ResourceKey<BlockSoundSet>> vanillaBlockSoundSets;

    private Map<BlockDefinition, Float> configMap;

    @Nullable
    private Map<TagKey<Block>, Float> blockTagCache;
    @Nullable
    private Map<Block, Float> blockCache;
    @Nullable
    private Map<ResourceKey<BlockSoundSet>, Float> blockSoundSetCache;

    public BlockSoundConfigBase(Path path) {
        super(new CommentedProperties(false));
        this.path = path;
        reload();
    }

    @Override
    public void load() throws IOException {
        Map<BlockDefinition, Float> map = new HashMap<>();
        addDefaults(map);

        super.load();

        for (String key : properties.keySet()) {
            String valueString = properties.get(key);
            if (valueString == null) {
                continue;
            }
            float value;
            try {
                value = Float.parseFloat(valueString);
            } catch (NumberFormatException e) {
                Loggers.warn("Failed to parse value of {}", key);
                continue;
            }
            BlockDefinition blockDefinition = loadBlockDefinition(key);
            if (blockDefinition == null) {
                Loggers.warn("Block definition {} not found", key);
                continue;
            }

            map.put(blockDefinition, value);
        }
        configMap = ConfigUtils.sortMap(map);
        invalidateCaches();
        saveSync();
    }

    public static BlockDefinition loadBlockDefinition(String configString) {
        BlockDefinition blockDefinition = BlockTagDefinition.fromConfigString(configString);
        if (blockDefinition != null) {
            return blockDefinition;
        }
        blockDefinition = BlockIdDefinition.fromConfigString(configString);
        if (blockDefinition != null) {
            return blockDefinition;
        }
        blockDefinition = BlockSoundSetDefinition.fromConfigString(configString);
        return blockDefinition;
    }

    @Override
    public void saveSync() {
        properties.clear();

        properties.setHeaderComments(List.of(
                "Values for blocks can be defined as follows:",
                "",
                "By block sound set:",
                "@minecraft\\:wood=1.0",
                "",
                "By block tag:",
                "\\#minecraft\\:logs=1.0",
                "",
                "By block ID:",
                "minecraft\\:oak_log=1.0"
        ));

        for (Map.Entry<BlockDefinition, Float> entry : configMap.entrySet()) {
            String configKey = entry.getKey().getConfigString();
            properties.set(configKey, String.valueOf(entry.getValue()));
            String configComment = entry.getKey().getConfigComment();
            if (configComment != null) {
                properties.setComments(configKey, Collections.singletonList(configComment));
            } else {
                properties.setComments(configKey, Collections.emptyList());
            }
        }

        super.saveSync();
    }

    public Map<BlockDefinition, Float> getBlockDefinitions() {
        return Collections.unmodifiableMap(configMap);
    }

    public float getBlockDefinitionValue(BlockState blockState) {
        Float value = getBlocks().get(blockState.getBlock());
        if (value != null) {
            return value;
        }
        for (Map.Entry<TagKey<Block>, Float> entry : getBlockTags().entrySet()) {
            if (blockState.is(entry.getKey())) {
                return entry.getValue();
            }
        }
        value = blockState.getSounds().map(key -> getBlockSoundSet().get(key)).orElse(null);
        if (value != null) {
            return value;
        }
        return getDefaultValue();
    }

    private void invalidateCaches() {
        blockTagCache = null;
        blockCache = null;
        blockSoundSetCache = null;
    }

    private Map<TagKey<Block>, Float> getBlockTags() {
        if (blockTagCache == null) {
            blockTagCache = new LinkedHashMap<>();
            for (Map.Entry<BlockDefinition, Float> entry : configMap.entrySet()) {
                if (entry.getKey() instanceof BlockTagDefinition def) {
                    blockTagCache.put(def.getBlockTag(), entry.getValue());
                }
            }
        }
        return blockTagCache;
    }

    private Map<Block, Float> getBlocks() {
        if (blockCache == null) {
            blockCache = new LinkedHashMap<>();
            for (Map.Entry<BlockDefinition, Float> entry : configMap.entrySet()) {
                if (entry.getKey() instanceof BlockIdDefinition def) {
                    blockCache.put(def.getBlock(), entry.getValue());
                }
            }
        }
        return blockCache;
    }

    private Map<ResourceKey<BlockSoundSet>, Float> getBlockSoundSet() {
        if (blockSoundSetCache == null) {
            blockSoundSetCache = new LinkedHashMap<>();
            for (Map.Entry<BlockDefinition, Float> entry : configMap.entrySet()) {
                if (entry.getKey() instanceof BlockSoundSetDefinition def) {
                    blockSoundSetCache.put(def.getBlockSoundSet(), entry.getValue());
                }
            }
        }
        return blockSoundSetCache;
    }

    public BlockSoundConfigBase setBlockDefinitionValue(BlockDefinition blockDefinition, float value) {
        configMap.put(blockDefinition, value);
        invalidateCaches();
        return this;
    }

    public abstract void addDefaults(Map<BlockDefinition, Float> map);

    public abstract Float getDefaultValue();

    protected static List<ResourceKey<BlockSoundSet>> getVanillaBlockSoundSets() {
        if (vanillaBlockSoundSets == null) {
            vanillaBlockSoundSets = VanillaRegistries.createWorldLookup().lookupOrThrow(Registries.BLOCK_SOUND_SET).listElementIds().toList();
        }
        return vanillaBlockSoundSets;
    }

    protected static void putBlockSoundSet(Map<BlockDefinition, Float> map, ResourceKey<BlockSoundSet> blockSoundSet, float value) {
        map.put(new BlockSoundSetDefinition(blockSoundSet), value);
    }

    protected static void putTag(Map<BlockDefinition, Float> map, TagKey<Block> tag, float value) {
        map.put(new BlockTagDefinition(tag), value);
    }

    protected static void putBlock(Map<BlockDefinition, Float> map, Block block, float value) {
        map.put(new BlockIdDefinition(block), value);
    }

}
