package com.sonicether.soundphysics.config;

import com.sonicether.soundphysics.Loggers;
import com.sonicether.soundphysics.integration.voicechat.AudioChannel;
import de.maxhenkel.configbuilder.CommentedProperties;
import de.maxhenkel.configbuilder.CommentedPropertyConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class SoundRateConfig extends CommentedPropertyConfig {

    private Map<Identifier, Integer> soundRateConfig;

    public SoundRateConfig(Path path) {
        super(new CommentedProperties(false));
        this.path = path;
        reload();
    }

    @Override
    public void load() throws IOException {
        super.load();

        Map<Identifier, Integer> map = createDefaultMap();

        for (String key : properties.keySet()) {
            String valueString = properties.get(key);
            if (valueString == null) {
                continue;
            }
            int value;
            try {
                value = Integer.parseInt(valueString);
            } catch (NumberFormatException ignored) {
                try {
                    boolean enabled = Boolean.parseBoolean(valueString); // Convert allowedSounds to sound rate
                    value = enabled ? -1 : 0;
                } catch (Exception e) {
                    Loggers.warn("Failed to set sound rate entry {}", key);
                    continue;
                }
            }
            Identifier resourceLocation = Identifier.tryParse(key);
            if (resourceLocation == null) {
                Loggers.warn("Failed to set sound rate entry {}", key);
                continue;
            }

            if (!AudioChannel.isVoicechatSound(resourceLocation)) {
                logIfUnknownSound(resourceLocation);
            }

            map.put(resourceLocation, value);
        }
        soundRateConfig = ConfigUtils.sortMap(map);

        saveSync();
    }

    private void logIfUnknownSound(Identifier resourceLocation) {
        try {
            SoundEvent soundEvent = BuiltInRegistries.SOUND_EVENT.get(resourceLocation).map(Holder.Reference::value).orElse(null);
            if (soundEvent == null) {
                Loggers.log("Unknown sound in sound rate config: {}", resourceLocation);
            }
        } catch (Exception e) {
            Loggers.warn("Failed to parse sound rate entry {}", resourceLocation, e);
        }
    }

    @Override
    public void saveSync() {
        properties.clear();

        properties.addHeaderComment("Max sounds per tick.");
        properties.addHeaderComment("Set to '-1' for an unlimited number of sounds per tick processed.");
        properties.addHeaderComment("Set to '0' to disable sound physics for that sound.");
        properties.addHeaderComment("Set to '>=1' to configure the maximum number of sounds per tick processed.");
        properties.addHeaderComment("This can help prevent lag when some mod or mechanism produces hundreds of sounds per tick.");

        for (Map.Entry<Identifier, Integer> entry : soundRateConfig.entrySet()) {
            properties.set(entry.getKey().toString(), String.valueOf(entry.getValue()));
        }

        super.saveSync();
    }

    public Map<Identifier, Integer> getSoundRateConfig() {
        return soundRateConfig;
    }

    public Integer getMaxCount(Identifier soundEvent) {
        int count = soundRateConfig.getOrDefault(soundEvent, -1);
        return count <= -1 ? Integer.MAX_VALUE : count;
    }

    public Map<Identifier, Integer> createDefaultMap() {
        Map<Identifier, Integer> map = new HashMap<>();
        for (SoundEvent event : BuiltInRegistries.SOUND_EVENT) {
            map.put(event.location(), -1);
        }

        map.put(SoundEvents.WEATHER_RAIN.location(), 0);
        map.put(SoundEvents.WEATHER_RAIN_ABOVE.location(), 0);
        map.put(SoundEvents.LIGHTNING_BOLT_THUNDER.location(), 0);
        SoundEvents.GOAT_HORN_SOUND_VARIANTS.forEach(r -> map.put(r.unwrap().map(ResourceKey::identifier, SoundEvent::location), 0));

        return map;
    }

}