/*
 * This file is part of SpongeAPI, licensed under the MIT License (MIT).
 *
 * Copyright (c) SpongePowered <https://www.spongepowered.org>
 * Copyright (c) contributors
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package org.spongepowered.api.content.world.biome;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.spongepowered.api.Sponge;
import org.spongepowered.api.content.data.ContentKeys;
import org.spongepowered.api.content.world.generation.carver.Carver;
import org.spongepowered.api.content.world.generation.feature.DecorationStep;
import org.spongepowered.api.content.world.generation.feature.PlacedFeature;
import org.spongepowered.api.data.DataHolder;
import org.spongepowered.api.data.Key;
import org.spongepowered.api.data.Keys;
import org.spongepowered.api.data.value.Value;
import org.spongepowered.api.datapack.DataPackSerializable;
import org.spongepowered.api.effect.sound.SoundType;
import org.spongepowered.api.entity.EntityCategory;
import org.spongepowered.api.entity.EntityType;
import org.spongepowered.api.registry.DefaultedRegistryValue;
import org.spongepowered.api.tag.Taggable;
import org.spongepowered.api.util.Color;
import org.spongepowered.api.util.CopyableBuilder;
import org.spongepowered.api.world.biome.Biome;
import org.spongepowered.api.world.biome.ambient.ParticleConfig;
import org.spongepowered.api.world.biome.ambient.SoundConfig;
import org.spongepowered.api.world.biome.climate.GrassColorModifier;
import org.spongepowered.api.world.biome.climate.Precipitation;
import org.spongepowered.api.world.biome.climate.TemperatureModifier;
import org.spongepowered.api.world.biome.spawner.NaturalSpawnCost;
import org.spongepowered.api.world.biome.spawner.NaturalSpawner;

/**
 * The content-specific part of {@link Biome}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link Biome} of an
 * implementation is a {@link ContentBiome}; use {@link #of(Biome)} to reach it.
 */
public interface ContentBiome extends Biome {

    /**
     * Gets the content-specific view of the given {@link Biome}.
     *
     * @param value The value
     * @return The value as a {@link ContentBiome}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    static ContentBiome of(final Biome value) {
        if (value instanceof final ContentBiome content) {
            return content;
        }
        throw new UnsupportedOperationException(value + " has no ContentBiome view in this implementation");
    }

    /**
     * Gets the carvers used in world generation.
     * <p>For more details see {@code Carver}</p>
     *
     * @return The carvers
     */
    default List<Carver> carvers() {
        return this.require(ContentKeys.CARVERS);
    }

    /**
     * Gets the features used in world generation.
     * <p>For more details see {@code PlacedFeature}</p>
     *
     * @return The features
     */
    default Map<DecorationStep, List<PlacedFeature>> features() {
        return this.require(ContentKeys.FEATURES);
    }


}
