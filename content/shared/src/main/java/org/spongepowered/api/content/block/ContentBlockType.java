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
package org.spongepowered.api.content.block;

import java.util.Optional;
import java.util.function.Supplier;
import net.kyori.adventure.text.ComponentLike;
import org.spongepowered.api.block.BlockType;
import org.spongepowered.api.block.entity.BlockEntity;
import org.spongepowered.api.data.DataHolder;
import org.spongepowered.api.item.ItemType;
import org.spongepowered.api.registry.DefaultedRegistryValue;
import org.spongepowered.api.state.StateContainer;
import org.spongepowered.api.tag.Taggable;

/**
 * The content-specific part of {@link BlockType}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link BlockType} of an
 * implementation is a {@link ContentBlockType}; use {@link #of(BlockType)} to reach it.
 */
public interface ContentBlockType extends BlockType {

    /**
     * Gets the content-specific view of the given {@link BlockType}.
     *
     * @param value The value
     * @return The value as a {@link ContentBlockType}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    static ContentBlockType of(final BlockType value) {
        if (value instanceof final ContentBlockType content) {
            return content;
        }
        throw new UnsupportedOperationException(value + " has no ContentBlockType view in this implementation");
    }

    /**
     * Gets the {@code BlockSoundGroup} for this block.
     *
     * @return This block's sound group.
     */
    BlockSoundGroup soundGroup();


}
