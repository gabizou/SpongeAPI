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
package org.spongepowered.api.content.world.server.storage;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.key.KeyedValue;
import net.kyori.adventure.text.Component;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.spongepowered.api.ResourceKeyed;
import org.spongepowered.api.Sponge;
import org.spongepowered.api.content.data.ContentKeys;
import org.spongepowered.api.content.entity.living.player.gamemode.GameMode;
import org.spongepowered.api.content.entity.living.trader.WanderingTrader;
import org.spongepowered.api.content.world.border.WorldBorder;
import org.spongepowered.api.content.world.difficulty.Difficulty;
import org.spongepowered.api.content.world.weather.Weather;
import org.spongepowered.api.data.Keys;
import org.spongepowered.api.util.Identifiable;
import org.spongepowered.api.util.MinecraftDayTime;
import org.spongepowered.api.util.Nameable;
import org.spongepowered.api.util.Ticks;
import org.spongepowered.api.world.SerializationBehavior;
import org.spongepowered.api.world.WorldType;
import org.spongepowered.api.world.generation.config.WorldGenerationConfig;
import org.spongepowered.api.world.server.ServerWorld;
import org.spongepowered.api.world.server.WorldArchetype;
import org.spongepowered.api.world.server.WorldArchetypeType;
import org.spongepowered.api.world.server.storage.ServerWorldProperties;
import org.spongepowered.api.world.storage.WorldProperties;
import org.spongepowered.api.content.world.storage.ContentWorldProperties;
import org.spongepowered.api.content.world.weather.WeatherUniverse;
import org.spongepowered.api.content.world.gamerule.GameRuleHolder;

/**
 * The content-specific part of {@link ServerWorldProperties}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link ServerWorldProperties} of an
 * implementation is a {@link ContentServerWorldProperties}; use {@link #of(ServerWorldProperties)} to reach it.
 */
public interface ContentServerWorldProperties extends ServerWorldProperties, ContentWorldProperties,
    WeatherUniverse.Mutable, GameRuleHolder {

    /**
     * Gets the content-specific view of the given {@link ServerWorldProperties}.
     *
     * @param value The value
     * @return The value as a {@link ContentServerWorldProperties}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    static ContentServerWorldProperties of(final ServerWorldProperties value) {
        if (value instanceof final ContentServerWorldProperties content) {
            return content;
        }
        throw new UnsupportedOperationException(value + " has no ContentServerWorldProperties view in this implementation");
    }

    /**
     * Gets the saved {@code WorldBorder} for this world.
     *
     * @return The world border
     */
    default WorldBorder worldBorder() {
        return this.require(ContentKeys.WORLD_BORDER);
    }

    /**
     * Gets whether logic surrounding a {@link org.spongepowered.math.vector.Vector3i spawn position} is performed.
     *
     * <p>It is up to the implementation on how this setting is handled. For Vanilla Minecraft, the following occurs:</p>
     *     <ul>
     *         <li>If the world is new, a spawn point is calculated</li>
     *         <li>The chunks around the spawn point within a radius are kept loaded in memory</li>
     *     </ul>
     *
     * @return performs spawn logic
     */
    default boolean performsSpawnLogic() {
        return this.require(ContentKeys.PERFORM_SPAWN_LOGIC);
    }

    /**
     * Sets whether logic surrounding a {@link org.spongepowered.math.vector.Vector3i spawn position} is performed.
     *
     * <p>It is up to the implementation on how this setting is handled. For Vanilla Minecraft, the following occurs:</p>
     *     <ul>
     *         <li>If the world is new, a spawn point is calculated</li>
     *         <li>The chunks around the spawn point within a radius are kept loaded in memory</li>
     *     </ul>
     *
     * @param performsSpawnLogic Performs spawn logic
     */
    default void setPerformsSpawnLogic(boolean performsSpawnLogic) {
        this.offer(ContentKeys.PERFORM_SPAWN_LOGIC, performsSpawnLogic);
    }

    /**
     * Sets the in-game time of day.
     *
     * @param time The time of day
     */
    void setDayTime(MinecraftDayTime time);

    /**
     * Gets whether PVP combat is enabled.
     *
     * @return pvp
     */
    default boolean pvp() {
        return this.require(ContentKeys.PVP);
    }

    /**
     * Sets whether PVP combat is enabled.
     *
     * @param pvp pvp
     */
    default void setPvp(boolean pvp) {
        this.offer(ContentKeys.PVP, pvp);
    }

    /**
     * Gets the default {@code GameMode}.
     *
     * @return The game mode
     */
    default GameMode gameMode() {
        return this.require(ContentKeys.GAME_MODE);
    }

    /**
     * Sets the {@code GameMode}.
     *
     * @param gameMode game mode
     */
    default void setGameMode(GameMode gameMode) {
        this.offer(ContentKeys.GAME_MODE, gameMode);
    }

    /**
     * Sets if this is in hardcore mode.
     *
     * @param hardcore hardcore
     */
    default void setHardcore(boolean hardcore) {
        this.offer(ContentKeys.HARDCORE, hardcore);
    }

    /**
     * Gets whether commands are enabled.
     *
     * <p>It is up to the implementation to determine how this is respected.</p>
     *
     * @return Commands
     */
    default boolean commands() {
        return this.require(ContentKeys.COMMANDS);
    }

    /**
     * Sets whether commands are enabled.
     *
     * <p>It is up to the implementation to determine how this is respected.</p>
     *
     * @param commands commands
     */
    default void setCommands(boolean commands) {
        this.offer(ContentKeys.COMMANDS, commands);
    }

    /**
     * Sets the {@code Difficulty}.
     *
     * @param difficulty The difficulty
     */
    default void setDifficulty(Difficulty difficulty) {
        this.offer(ContentKeys.WORLD_DIFFICULTY, difficulty);
    }

    /**
     * Gets the delay before a {@code WanderingTrader} will be spawned, in ticks.
     *
     * <p>
     *     In vanilla minecraft, 24,000 ticks is the default delay.
     * </p>
     *
     * @return The delay, in ticks
     */
    @Deprecated(forRemoval = true, since = "19.0")
    Ticks wanderingTraderSpawnDelay();

    /**
     * Sets the delay before a {@code WanderingTrader} will be spawned.
     *
     * @param delay The delay, in ticks
     */
    @Deprecated(forRemoval = true, since = "19.0")
    void setWanderingTraderSpawnDelay(Ticks delay);

    /**
     * Gets the chance that a {@code WanderingTrader} will be spawned, as a percentage
     *
     * <p>
     *     In vanilla Minecraft, 25% is the default chance
     * </p>
     *
     * @return The delay, as a percentage
     */
    @Deprecated(forRemoval = true, since = "19.0")
    int wanderingTraderSpawnChance();

    /**
     * Sets the chance that a {@code WanderingTrader} will be spawned.
     *
     * @param chance The chance, as a percentage
     */
    @Deprecated(forRemoval = true, since = "19.0")
    void setWanderingTraderSpawnChance(int chance);

    /**
     * Gets the custom {@link BossBar bars}.
     *
     * @return The boss bars
     */
    List<KeyedValue<BossBar>> customBossBars();

    /**
     * Sets the custom {@link BossBar bars}.
     *
     * @param bars The boss bars
     */
    void setCustomBossBars(@Nullable List<KeyedValue<BossBar>> bars);

    /**
     * Gets the view distance.
     *
     * <p>In Vanilla Minecraft, this is in units of chunks and is considered the radius. Consult your specific
     * implementation vendor for further details.</p>
     *
     * @return View distance
     */
    default int viewDistance() {
        return this.require(Keys.VIEW_DISTANCE);
    }

    /**
     * Sets the view distance (in chunks).
     *
     * <p>In Vanilla Minecraft, this is in units of chunks and is considered the radius. Additionally it must be greater
     * than 3 and less than or equal to 32.</p>
     *
     * <p>Consult your specific implementation vendor for further details.</p>
     *
     * @param viewDistance The view distance
     */
    default void setViewDistance(@Nullable Integer viewDistance) {
        this.offer(Keys.VIEW_DISTANCE, viewDistance);
    }

    @Override
    @Deprecated(forRemoval = true, since = "19.0")
    default Weather weather() {
        return this.require(ContentKeys.WEATHER);
    }


}
