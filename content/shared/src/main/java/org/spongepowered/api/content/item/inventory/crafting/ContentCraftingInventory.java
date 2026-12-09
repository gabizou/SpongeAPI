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
package org.spongepowered.api.content.item.inventory.crafting;

import java.util.Optional;
import org.spongepowered.api.content.item.recipe.crafting.CraftingRecipe;
import org.spongepowered.api.item.inventory.Inventory;
import org.spongepowered.api.item.inventory.crafting.CraftingInventory;
import org.spongepowered.api.world.server.ServerWorld;

/**
 * The content-specific part of {@link CraftingInventory}: members whose signatures name
 * Minecraft content, which core cannot reference. Every {@link CraftingInventory} of an
 * implementation is a {@link ContentCraftingInventory}; use {@link #of(CraftingInventory)} to reach it.
 */
public interface ContentCraftingInventory extends CraftingInventory {

    /**
     * Gets the content-specific view of the given {@link CraftingInventory}.
     *
     * @param value The value
     * @return The value as a {@link ContentCraftingInventory}
     * @throws UnsupportedOperationException If the implementation has no such view
     */
    static ContentCraftingInventory of(final CraftingInventory value) {
        if (value instanceof final ContentCraftingInventory content) {
            return content;
        }
        throw new UnsupportedOperationException(value + " has no ContentCraftingInventory view in this implementation");
    }

    /**
     * Retrieves the recipe formed by this CraftingInventory, if any.
     *
     * @param world The world where the item would be crafted in
     * @return The recipe or {@link Optional#empty()} if no recipe is formed
     */
    default Optional<CraftingRecipe> recipe(ServerWorld world) {
        return ContentCraftingGridInventory.of(this.craftingGrid()).recipe(world);
    }


}
