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
package org.spongepowered.api.content.world.volume.game;

import java.util.Objects;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.spongepowered.api.Sponge;
import org.spongepowered.api.content.world.border.WorldBorder;
import org.spongepowered.api.entity.Entity;
import org.spongepowered.api.util.AABB;
import org.spongepowered.api.util.RandomProvider;
import org.spongepowered.api.world.WorldType;
import org.spongepowered.api.world.volume.biome.BiomeVolume;
import org.spongepowered.api.world.volume.block.BlockVolume;
import org.spongepowered.api.world.volume.block.entity.BlockEntityVolume;
import org.spongepowered.api.world.volume.game.Region;
import org.spongepowered.math.vector.Vector3i;

/**
 * The content-specific part of {@link Region}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link Region} of an
 * implementation is a {@link ContentRegion}; use {@link #of(Region)} to reach it.
 */
public interface ContentRegion<R extends Region<R>> extends Region<R> {

    /**
     * Gets the content-specific view of the given {@link Region}.
     *
     * @param value The value
     * @return The value as a {@link ContentRegion}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    @SuppressWarnings("unchecked")
    static <R extends Region<R>> ContentRegion<R> of(final Region<R> value) {
        if (value instanceof final ContentRegion<?> content) {
            return (ContentRegion<R>) content;
        }
        throw new UnsupportedOperationException(value + " has no ContentRegion view in this implementation");
    }

    /**
     * Gets the {@code WorldBorder} for this {@link Region}.
     *
     * @return The border.
     */
    WorldBorder border();

    /**
     * Sets ths {@code WorldBorder} for this {@link Region}.
     *
     * <p>As events may alter the final border set to the </p>
     *
     * @param worldBorder The border to set.
     * @return The {@code WorldBorder} that was set, which may not be the border
     *         that was provided.
     */
    WorldBorder setBorder(WorldBorder worldBorder);


}
