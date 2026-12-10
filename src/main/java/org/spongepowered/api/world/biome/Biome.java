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
package org.spongepowered.api.world.biome;

import org.spongepowered.api.Sponge;
import org.spongepowered.api.data.DataHolder;
import org.spongepowered.api.data.Key;
import org.spongepowered.api.data.Keys;
import org.spongepowered.api.data.value.Value;
import org.spongepowered.api.datapack.DataPackSerializable;
import org.spongepowered.api.entity.EntityCategory;
import org.spongepowered.api.entity.EntityType;
import org.spongepowered.api.registry.DefaultedRegistryValue;
import org.spongepowered.api.tag.Taggable;
import org.spongepowered.api.util.Color;
import org.spongepowered.api.util.CopyableBuilder;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Represents a biome.
 *
 * @contentKey temperature() BIOME_TEMPERATURE
 * @contentKey humidity() HUMIDITY
 * @contentKey precipitation() PRECIPITATION
 * @contentKey hasPrecipitation() HAS_PRECIPITATION
 * @contentKey temperatureModifier() TEMPERATURE_MODIFIER
 * @contentKey carvers() CARVERS
 * @contentKey features() FEATURES
 * @contentKey generationSpawnChance() SPAWN_CHANCE
 * @contentKey spawners() NATURAL_SPAWNERS
 * @contentKey cost() NATURAL_SPAWNER_COST
 * @contentKey fogColor() FOG_COLOR
 * @contentKey waterColor() WATER_COLOR
 * @contentKey waterFogColor() WATER_FOG_COLOR
 * @contentKey skyColor() SKY_COLOR
 * @contentKey foliageColor() FOLIAGE_COLOR
 * @contentKey grassColor() GRASS_COLOR
 * @contentKey grassColorModifier() GRASS_COLOR_MODIFIER
 * @contentKey ambientParticle() AMBIENT_PARTICLE
 * @contentKey ambientSound() AMBIENT_SOUND
 * @contentKey ambientMood() AMBIENT_MOOD
 * @contentKey additionalAmbientSound() AMBIENT_ADDITIONAL_SOUND
 * @contentKey backgroundMusic() BACKGROUND_MUSIC
 */
public interface Biome extends DefaultedRegistryValue<Biome>, DataHolder, Taggable<Biome>, DataPackSerializable {

    /**
     * Creates a new {@link Builder} to create a {@link Biome}.
     *
     * @return The new builder
     */
    static Builder builder() {
        return Sponge.game().builderProvider().provide(Builder.class);
    }

    // Biome Climate

    // Biome Generation

    // Natural Spawning

    // Effects

    /**
     * A builder to create {@link Biome}s.
     */
    interface Builder extends org.spongepowered.api.util.Builder<Biome, Builder>, CopyableBuilder<Biome, Builder> {

        /**
         * Adds the given {@link Key} with the given value.
         *
         * @param key The key to assign the value with
         * @param value The value to assign with the key
         * @param <V> The type of the value
         * @return This builder, for chaining
         */
        <V> Builder add(Key<? extends Value<V>> key, V value);
    }
}
