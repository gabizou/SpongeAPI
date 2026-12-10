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
package org.spongepowered.api.content.entity.living.player.tab;

import java.util.Optional;
import net.kyori.adventure.text.Component;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.spongepowered.api.Sponge;
import org.spongepowered.api.content.entity.living.player.gamemode.GameMode;
import org.spongepowered.api.entity.living.player.Player;
import org.spongepowered.api.entity.living.player.tab.TabListEntry;
import org.spongepowered.api.profile.GameProfile;
import org.spongepowered.api.util.CopyableBuilder;

/**
 * The content-specific part of {@link TabListEntry.Builder}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link TabListEntry.Builder} of an
 * implementation is a {@link ContentTabListEntryBuilder}; use {@link #of(TabListEntry.Builder)} to reach it.
 */
public interface ContentTabListEntryBuilder extends TabListEntry.Builder {

    /**
     * Gets the content-specific view of the given {@link TabListEntry.Builder}.
     *
     * @param value The value
     * @return The value as a {@link ContentTabListEntryBuilder}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    static ContentTabListEntryBuilder of(final TabListEntry.Builder value) {
        if (value instanceof final ContentTabListEntryBuilder content) {
            return content;
        }
        throw new UnsupportedOperationException(value + " has no ContentTabListEntryBuilder view in this implementation");
    }

    /**
     * Sets the gamemode for entries created by this builder.
     *
     * @param gameMode The gamemode
     * @return The builder
     * @see TabListEntry#setGameMode(GameMode)
     */
    TabListEntry.Builder gameMode(GameMode gameMode);


}
