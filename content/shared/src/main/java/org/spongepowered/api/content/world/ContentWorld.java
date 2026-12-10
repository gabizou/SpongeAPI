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
package org.spongepowered.api.content.world;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.audience.ForwardingAudience;
import org.spongepowered.api.Server;
import org.spongepowered.api.entity.Entity;
import org.spongepowered.api.entity.living.player.Player;
import org.spongepowered.api.event.CauseStackManager;
import org.spongepowered.api.registry.RegistryHolder;
import org.spongepowered.api.scheduler.Scheduler;
import org.spongepowered.api.service.context.ContextSource;
import org.spongepowered.api.util.annotation.DoNotStore;
import org.spongepowered.api.world.Location;
import org.spongepowered.api.world.World;
import org.spongepowered.api.world.chunk.WorldChunk;
import org.spongepowered.api.world.storage.WorldProperties;
import org.spongepowered.api.world.volume.archetype.ArchetypeVolumeCreator;
import org.spongepowered.api.world.volume.block.PhysicsAwareMutableBlockVolume;
import org.spongepowered.math.vector.Vector3d;
import org.spongepowered.math.vector.Vector3i;
import org.spongepowered.api.content.world.weather.WeatherUniverse;
import org.spongepowered.api.content.effect.ForwardingViewer;
import org.spongepowered.api.content.effect.Viewer;

/**
 * The content-specific part of {@link World}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link World} of an
 * implementation is a {@link ContentWorld}; use {@link #of(World)} to reach it.
 */
public interface ContentWorld<W extends World<W, L>, L extends Location<W, L>> extends World<W, L>,
    WeatherUniverse, ForwardingViewer {

    // core World forwards to its players as plain audiences; every player of an implementation is a Viewer
    @Override
    @SuppressWarnings("unchecked")
    default Iterable<? extends Viewer> audiences() {
        return (Iterable<? extends Viewer>) (Iterable<?>) this.players();
    }


    /**
     * Gets the content-specific view of the given {@link World}.
     *
     * @param value The value
     * @return The value as a {@link ContentWorld}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    @SuppressWarnings("unchecked")
    static <W extends World<W, L>, L extends Location<W, L>> ContentWorld<W, L> of(final World<W, L> value) {
        if (value instanceof final ContentWorld<?, ?> content) {
            return (ContentWorld<W, L>) content;
        }
        throw new UnsupportedOperationException(value + " has no ContentWorld view in this implementation");
    }


}
