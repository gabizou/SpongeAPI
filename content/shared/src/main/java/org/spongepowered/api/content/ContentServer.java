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
package org.spongepowered.api.content;

import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.audience.ForwardingAudience;
import net.kyori.adventure.resource.ResourcePackRequest;
import net.kyori.adventure.text.Component;
import org.spongepowered.api.Server;
import org.spongepowered.api.command.manager.CommandManager;
import org.spongepowered.api.content.entity.living.player.gamemode.GameMode;
import org.spongepowered.api.content.item.recipe.RecipeManager;
import org.spongepowered.api.content.map.MapStorage;
import org.spongepowered.api.content.scoreboard.Scoreboard;
import org.spongepowered.api.content.world.difficulty.Difficulty;
import org.spongepowered.api.entity.living.player.server.ServerPlayer;
import org.spongepowered.api.event.lifecycle.RegisterCommandEvent;
import org.spongepowered.api.network.ServerSideConnection;
import org.spongepowered.api.profile.GameProfileManager;
import org.spongepowered.api.service.ServiceProvider;
import org.spongepowered.api.user.UserManager;
import org.spongepowered.api.util.Ticks;
import org.spongepowered.api.util.locale.LocaleSource;
import org.spongepowered.api.world.generation.config.WorldGenerationConfig;
import org.spongepowered.api.world.server.DataPackManager;
import org.spongepowered.api.world.server.ServerLocation;
import org.spongepowered.api.world.server.ServerWorld;
import org.spongepowered.api.world.server.WorldManager;
import org.spongepowered.api.world.storage.ChunkLayout;
import org.spongepowered.api.world.teleport.TeleportHelper;

/**
 * The content-specific part of {@link Server}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link Server} of an
 * implementation is a {@link ContentServer}; use {@link #of(Server)} to reach it.
 */
public interface ContentServer extends Server {

    /**
     * Gets the content-specific view of the given {@link Server}.
     *
     * @param value The value
     * @return The value as a {@link ContentServer}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    static ContentServer of(final Server value) {
        if (value instanceof final ContentServer content) {
            return content;
        }
        throw new UnsupportedOperationException(value + " has no ContentServer view in this implementation");
    }

    /**
     * Gets the 'server' scoreboard. In Vanilla, this is the scoreboard of
     * dimension 0 (the overworld).
     * <p>
     * The server scoreboard is used with the Vanilla /scoreboard command,
     * automatic score updating through criteria, and other things.
     *
     * @implNote The server scoreboard may not be available if dimension 0
     * is not yet loaded. In Vanilla, this will only occur when the
     * server is first starting, as dimension 0 is normally always loaded.
     * @return the server scoreboard, if available.
     */
    Optional<? extends Scoreboard> serverScoreboard();

    /**
     * Gets the map storage for this server
     * <p>
     * This allows for control over the server's maps,
     * including obtaining and creating them
     *
     * @return MapStorage
     */
    MapStorage mapStorage();

    /**
     * Retrieves the {@code RecipeManager}.
     *
     * @return The recipe manager
     */
    RecipeManager recipeManager();

    /**
     * Gets the {@code Difficulty}.
     *
     * @return The difficulty
     */
    Difficulty difficulty();

    /**
     * Gets the {@code GameMode}.
     *
     * @return The gamemode
     */
    GameMode gameMode();


}
