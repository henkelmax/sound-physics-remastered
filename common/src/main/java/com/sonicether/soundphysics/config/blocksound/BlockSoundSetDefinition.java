package com.sonicether.soundphysics.config.blocksound;

import com.sonicether.soundphysics.config.SoundTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

import javax.annotation.Nullable;
import java.util.Objects;

public class BlockSoundSetDefinition extends BlockDefinition {

    private final ResourceKey<BlockSoundSet> blockSoundSet;

    public BlockSoundSetDefinition(ResourceKey<BlockSoundSet> blockSoundSet) {
        this.blockSoundSet = blockSoundSet;
    }

    @Override
    public String getConfigString() {
        return "@%s".formatted(blockSoundSet.identifier());
    }

    @Override
    @Nullable
    public String getConfigComment() {
        return getName().getString();
    }

    @Override
    public Component getName() {
        return Component.literal(blockSoundSet.identifier().toString()).append(Component.literal(" (Block Sound Set)"));
    }

    public ResourceKey<BlockSoundSet> getBlockSoundSet() {
        return blockSoundSet;
    }

    @Nullable
    public static BlockSoundSetDefinition fromConfigString(String configString) {
        // Legacy migration
        ResourceKey<BlockSoundSet> key = SoundTypes.fromLegacyName(configString);
        if (key != null) {
            return new BlockSoundSetDefinition(key);
        }

        if (!configString.startsWith("@")) {
            return null;
        }
        Identifier id = Identifier.tryParse(configString.substring(1).trim());
        if (id == null) {
            return null;
        }
        return new BlockSoundSetDefinition(ResourceKey.create(Registries.BLOCK_SOUND_SET, id));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BlockSoundSetDefinition that = (BlockSoundSetDefinition) o;
        return Objects.equals(blockSoundSet, that.blockSoundSet);
    }

    @Override
    public int hashCode() {
        return blockSoundSet != null ? blockSoundSet.hashCode() : 0;
    }
}
