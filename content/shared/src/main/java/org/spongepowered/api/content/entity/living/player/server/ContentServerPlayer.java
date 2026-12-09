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
package org.spongepowered.api.content.entity.living.player.server;

import java.time.Instant;
import java.util.Collection;
import java.util.Optional;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.text.Component;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.spongepowered.api.Server;
import org.spongepowered.api.content.advancement.Advancement;
import org.spongepowered.api.content.advancement.AdvancementProgress;
import org.spongepowered.api.content.advancement.AdvancementTree;
import org.spongepowered.api.content.data.ContentKeys;
import org.spongepowered.api.content.scoreboard.Scoreboard;
import org.spongepowered.api.content.statistic.Statistic;
import org.spongepowered.api.content.world.border.WorldBorder;
import org.spongepowered.api.data.Keys;
import org.spongepowered.api.data.type.SkinPart;
import org.spongepowered.api.data.value.MapValue;
import org.spongepowered.api.data.value.SetValue;
import org.spongepowered.api.data.value.Value;
import org.spongepowered.api.entity.Entity;
import org.spongepowered.api.entity.living.player.CooldownTracker;
import org.spongepowered.api.entity.living.player.Player;
import org.spongepowered.api.entity.living.player.User;
import org.spongepowered.api.entity.living.player.gamemode.GameMode;
import org.spongepowered.api.entity.living.player.server.ServerPlayer;
import org.spongepowered.api.entity.living.player.tab.TabList;
import org.spongepowered.api.event.Cause;
import org.spongepowered.api.item.inventory.Container;
import org.spongepowered.api.item.inventory.Inventory;
import org.spongepowered.api.network.ServerConnectionState;
import org.spongepowered.api.network.ServerSideConnection;
import org.spongepowered.api.service.permission.Subject;
import org.spongepowered.api.world.server.ServerWorld;
import org.spongepowered.plugin.PluginContainer;

/**
 * The content-specific part of {@link ServerPlayer}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link ServerPlayer} of an
 * implementation is a {@link ContentServerPlayer}; use {@link #of(ServerPlayer)} to reach it.
 */
public interface ContentServerPlayer extends ServerPlayer {

    /**
     * Gets the content-specific view of the given {@link ServerPlayer}.
     *
     * @param value The value
     * @return The value as a {@link ContentServerPlayer}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    static ContentServerPlayer of(final ServerPlayer value) {
        if (value instanceof final ContentServerPlayer content) {
            return content;
        }
        throw new UnsupportedOperationException(value + " has no ContentServerPlayer view in this implementation");
    }

    /**
     * Gets the {@code Scoreboard} displayed to the player.
     *
     * @return The scoreboard displayed to the player
     */
    Scoreboard scoreboard();

    /**
     * Sets the {@code Scoreboard} displayed to the player.
     *
     * @param scoreboard The scoreboard to display
     */
    void setScoreboard(Scoreboard scoreboard);

    /**
     * {@code ContentKeys#STATISTICS}
     *
     * @return The statistics of the player
     */
    default MapValue.Mutable<Statistic, Long> statistics() {
        return this.requireValue(ContentKeys.STATISTICS).asMutable();
    }

    /**
     * Gets the {@code WorldBorder} for this player, if present. If no border is
     * set, an empty {@code Optional} is returned.
     *
     * @return The {@code WorldBorder} of this player as an {@code Optional}, if
     *     present
     */
    Optional<WorldBorder> worldBorder();

    /**
     * Sets the {@code WorldBorder} that this player sees. If {@code null}, the
     * border is unset, reverting to the border of the world the player is
     * currently in.
     *
     * <p>The values that are set may be altered by events, so users should
     * check the returned value if they need to know if an event altered the
     * values in some way. If no alterations were made, the supplied object
     * and the returned object (within the optional) will be the same.</p>
     *
     * @param border The world border to be used, may be {@code null}
     * @return the values that were actually set, which may be different
     *         from those requested. If the result is an empty optional,
     *         then the player does not have a personal border, and uses
     *         that of the world they are in instead.
     */
    Optional<WorldBorder> setWorldBorder(@Nullable WorldBorder border);

    /**
     * Gets the {@code AdvancementProgress} for the
     * specified {@code Advancement}.
     *
     * @param advancement The advancement
     * @return The advancement progress
     */
    AdvancementProgress progress(Advancement advancement);

    /**
     * Gets all the {@code AdvancementTree}s that this
     * {@link Player} already unlocked.
     *
     * @return The advancement trees
     */
    Collection<AdvancementTree> unlockedAdvancementTrees();


}
