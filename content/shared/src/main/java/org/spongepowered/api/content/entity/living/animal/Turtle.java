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
package org.spongepowered.api.content.entity.living.animal;

import org.spongepowered.api.data.Keys;
import org.spongepowered.api.data.value.Value;
import org.spongepowered.math.vector.Vector3i;
import org.spongepowered.api.content.data.ContentKeys;

/**
 * Represents a Turtle
 */
public interface Turtle extends Animal {

    /**
     * {@link ContentKeys#HOME_POSITION}
     *
     * @return The position that is considered "home"
     */
    default Value.Mutable<Vector3i> homePosition() {
        return this.requireValue(ContentKeys.HOME_POSITION).asMutable();
    }

    /**
     * {@link ContentKeys#HAS_EGG}
     *
     * @return Whether this turtle has an egg laid
     */
    default Value.Mutable<Boolean> hasEgg() {
        return this.requireValue(ContentKeys.HAS_EGG).asMutable();
    }

    /**
     * {@link ContentKeys#IS_LAYING_EGG}
     *
     * @return Whether this turtle is laying an egg
     */
    default Value.Mutable<Boolean> layingEgg() {
        return this.requireValue(ContentKeys.IS_LAYING_EGG).asMutable();
    }

    /**
     * {@link ContentKeys#TARGET_POSITION}
     *
     * @return The position that this turtle is traveling to
     */
    default Value.Mutable<Vector3i> travelingPosition() {
        return this.requireValue(ContentKeys.TARGET_POSITION).asMutable();
    }

    /**
     * {@link ContentKeys#IS_GOING_HOME}
     *
     * @return Whether this turtle is heading home
     */
    default Value.Mutable<Boolean> goingHome() {
        return this.requireValue(ContentKeys.IS_GOING_HOME).asMutable();
    }

    /**
     * {@link ContentKeys#IS_TRAVELING}
     *
     * @return Whether this turtle is traveling
     */
    default Value.Mutable<Boolean> traveling() {
        return this.requireValue(ContentKeys.IS_TRAVELING).asMutable();
    }
}
