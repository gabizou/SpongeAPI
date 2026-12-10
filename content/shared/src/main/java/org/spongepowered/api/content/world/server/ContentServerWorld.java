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
package org.spongepowered.api.content.world.server;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;
import net.kyori.adventure.bossbar.BossBar;
import org.spongepowered.api.ResourceKey;
import org.spongepowered.api.Server;
import org.spongepowered.api.block.BlockSnapshot;
import org.spongepowered.api.block.BlockType;
import org.spongepowered.api.content.raid.Raid;
import org.spongepowered.api.content.world.explosion.Explosion;
import org.spongepowered.api.entity.living.player.server.ServerPlayer;
import org.spongepowered.api.util.Identifiable;
import org.spongepowered.api.world.BlockChangeFlag;
import org.spongepowered.api.world.SerializationBehavior;
import org.spongepowered.api.world.World;
import org.spongepowered.api.world.WorldType;
import org.spongepowered.api.world.chunk.OfflineChunk;
import org.spongepowered.api.world.chunk.WorldChunk;
import org.spongepowered.api.world.generation.ChunkGenerator;
import org.spongepowered.api.world.server.ServerWorld;
import org.spongepowered.api.world.server.storage.ServerWorldProperties;
import org.spongepowered.api.world.volume.game.InteractableVolume;
import org.spongepowered.math.vector.Vector3i;
import org.spongepowered.api.content.world.ContentWorld;
import org.spongepowered.api.world.server.ServerLocation;
import org.spongepowered.api.content.world.weather.WeatherUniverse;

/**
 * The content-specific part of {@link ServerWorld}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link ServerWorld} of an
 * implementation is a {@link ContentServerWorld}; use {@link #of(ServerWorld)} to reach it.
 */
public interface ContentServerWorld extends ServerWorld, ContentWorld<ServerWorld, ServerLocation>,
    WeatherUniverse.Mutable {

    /**
     * Gets the content-specific view of the given {@link ServerWorld}.
     *
     * @param value The value
     * @return The value as a {@link ContentServerWorld}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    static ContentServerWorld of(final ServerWorld value) {
        if (value instanceof final ContentServerWorld content) {
            return content;
        }
        throw new UnsupportedOperationException(value + " has no ContentServerWorld view in this implementation");
    }

    /**
     * Gets all {@code Raid}s occuring in this {@link ServerWorld}.
     *
     * <p>Please note by default, some {@link WorldType}s such as {@code WorldTypes#THE_NETHER}
     * will not contain any Raids because the game prevents Raids from starting in the nether.</p>
     *
     * @return All the raids in this world.
     */
    Collection<Raid> raids();

    /**
     * Gets the {@code Raid} occurring at a position in the world.
     *
     * @param blockPosition The location of the Raid.
     * @return The raid at that location, if present
     */
    Optional<Raid> raidAt(Vector3i blockPosition);

    /**
     * Causes an {@code Explosion} in a world.
     *
     * @param explosion The explosion to cause
     */
    void triggerExplosion(Explosion explosion);


}
