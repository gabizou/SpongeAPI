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
 * The content-specific part of {@link TabListEntry}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link TabListEntry} of an
 * implementation is a {@link ContentTabListEntry}, reached with {@link TabListEntry#content()}:
 * {@code ContentTabListEntry c = x.content();}
 */
public interface ContentTabListEntry extends TabListEntry {

    /**
     * Gets the {@code GameMode} this entry is in.
     *
     * @return The gamemode this entry is in
     */
    GameMode gameMode();

    /**
     * Sets this entry's gamemode.
     *
     * <p>When using {@code GameModes#SPECTATOR} and this entry is of an
     * online {@link Player}, the player will have "spectator effects". Such
     * effects can include invisibility and noclip.</p>
     *
     * @param gameMode The new gamemode
     * @return This entry, for chaining
     */
    TabListEntry setGameMode(GameMode gameMode);


}
