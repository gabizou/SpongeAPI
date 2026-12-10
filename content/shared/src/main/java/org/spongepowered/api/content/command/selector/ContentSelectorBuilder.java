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
package org.spongepowered.api.content.command.selector;

import java.util.Collection;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.spongepowered.api.ResourceKey;
import org.spongepowered.api.Sponge;
import org.spongepowered.api.command.CommandCause;
import org.spongepowered.api.command.selector.Selector;
import org.spongepowered.api.content.advancement.Advancement;
import org.spongepowered.api.content.advancement.criteria.AdvancementCriterion;
import org.spongepowered.api.content.entity.living.player.gamemode.GameMode;
import org.spongepowered.api.content.scoreboard.Team;
import org.spongepowered.api.content.scoreboard.objective.Objective;
import org.spongepowered.api.data.persistence.DataView;
import org.spongepowered.api.entity.Entity;
import org.spongepowered.api.entity.EntityType;
import org.spongepowered.api.entity.living.player.Player;
import org.spongepowered.api.util.Range;
import org.spongepowered.api.world.server.ServerLocation;
import org.spongepowered.math.vector.Vector3d;

/**
 * The content-specific part of {@link Selector.Builder}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link Selector.Builder} of an
 * implementation is a {@link ContentSelectorBuilder}; use {@link #of(Selector.Builder)} to reach it.
 */
public interface ContentSelectorBuilder extends Selector.Builder {

    /**
     * Gets the content-specific view of the given {@link Selector.Builder}.
     *
     * @param value The value
     * @return The value as a {@link ContentSelectorBuilder}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    static ContentSelectorBuilder of(final Selector.Builder value) {
        if (value instanceof final ContentSelectorBuilder content) {
            return content;
        }
        throw new UnsupportedOperationException(value + " has no ContentSelectorBuilder view in this implementation");
    }

    /**
     * Adds a {@code Team} constraint to the selector, requiring that
     * players are in a specific team
     *
     * <p>Cannot be used with {@link #addNotTeam(Team)}</p>
     *
     * @param team The specific team
     * @return This builder, for chaining
     */
    Selector.Builder addTeam(Team team);

    /**
     * Adds a {@code Team} constraint to the selector, requiring that
     * players are not in a specific team
     *
     * <p>Cannot be used with {@link #addTeam(Team)}</p>
     *
     * @param team The specific team
     * @return This builder, for chaining
     */
    Selector.Builder addNotTeam(Team team);

    /**
     * Adds an {@code Objective} constraint to the selector, requiring that
     * players have a given score in an objective in a given range
     * (inclusive).
     *
     * @param objective The objective to check against
     * @param range The range
     * @return This builder, for chaining
     */
    Selector.Builder addObjective(Objective objective, Range<Integer> range);

    /**
     * Adds an {@code AdvancementCriterion} constraint to this selector,
     * requiring that the criterion on the given {@code Advancement} must
     * be granted to be selected.
     *
     * @param advancement The key of the advancement
     * @param criterion The criterion the player must have
     * @return This builder, for chaining
     */
    Selector.Builder addAdvancementCriterion(ResourceKey advancement, AdvancementCriterion criterion);

    /**
     * Adds an {@code AdvancementCriterion} constraint to this selector,
     * requiring that the criterion on the given {@code Advancement} must
     * not be granted to be selected.
     *
     * @param advancement The key of the advancement
     * @param criterion The criterion the player must not have
     * @return This builder, for chaining
     */
    Selector.Builder addNotAdvancementCriterion(ResourceKey advancement, AdvancementCriterion criterion);

    /**
     * Adds a {@code GameMode} constraint to the selector, requiring players
     * be in the given game mode.
     *
     * <p>Cannot be used with {@link #addNotGameMode(GameMode)}.</p>
     *
     * @param mode The gamemode
     * @return This builder, for chaining
     */
    Selector.Builder addGameMode(Supplier<? extends GameMode> mode);

    /**
     * Adds a {@code GameMode} constraint to the selector, requiring players
     * be in the given game mode
     *
     * <p>Cannot be used with {@link #addNotGameMode(GameMode)}.</p>
     *
     * @param mode The gamemode
     * @return This builder, for chaining
     */
    Selector.Builder addGameMode(GameMode mode);

    /**
     * Adds a {@code GameMode} constraint to the selector, requiring that
     * players are not in the given game mode
     *
     * <p>Cannot be used with {@link #addGameMode(GameMode)}.</p>
     *
     * @param mode The gamemode
     * @return This builder, for chaining
     */
    Selector.Builder addNotGameMode(Supplier<? extends GameMode> mode);

    /**
     * Adds a {@code GameMode} constraint to the selector, requiring that
     * players are not in the given game mode
     *
     * <p>Cannot be used with {@link #addGameMode(GameMode)}.</p>
     *
     * @param mode The gamemode
     * @return This builder, for chaining
     */
    Selector.Builder addNotGameMode(GameMode mode);


}
