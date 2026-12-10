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
package org.spongepowered.api.content.entity.living;

import java.util.Optional;
import org.spongepowered.api.content.entity.ai.goal.GoalExecutor;
import org.spongepowered.api.content.entity.ai.goal.GoalExecutorType;
import org.spongepowered.api.content.entity.ai.goal.GoalType;
import org.spongepowered.api.data.Keys;
import org.spongepowered.api.data.type.HandPreference;
import org.spongepowered.api.data.value.Value;
import org.spongepowered.api.entity.Leashable;
import org.spongepowered.api.entity.Targeting;
import org.spongepowered.api.entity.living.Agent;
import org.spongepowered.api.item.inventory.ArmorEquipable;

/**
 * The content-specific part of {@link Agent}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link Agent} of an
 * implementation is a {@link ContentAgent}; use {@link #of(Agent)} to reach it.
 */
public interface ContentAgent extends Agent {

    /**
     * Gets the content-specific view of the given {@link Agent}.
     *
     * @param value The value
     * @return The value as a {@link ContentAgent}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    static ContentAgent of(final Agent value) {
        if (value instanceof final ContentAgent content) {
            return content;
        }
        throw new UnsupportedOperationException(value + " has no ContentAgent view in this implementation");
    }

    /**
     * Gets a {@code GoalExecutor} based on the {@code GoalExecutorType}.
     *
     * @param type GoalType to lookup
     * @param <T> Inferred agent type
     * @return The goal or {@link Optional#empty()} if not found.
     */
    <T extends Agent> Optional<GoalExecutor<T>> goal(GoalExecutorType type);


}
