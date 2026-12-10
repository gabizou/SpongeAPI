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
package org.spongepowered.api.content.event;

import io.leangen.geantyref.TypeToken;
import net.kyori.adventure.audience.Audience;
import org.spongepowered.api.ResourceKey;
import org.spongepowered.api.block.BlockSnapshot;
import org.spongepowered.api.block.BlockState;
import org.spongepowered.api.block.transaction.BlockTransaction;
import org.spongepowered.api.data.type.HandType;
import org.spongepowered.api.entity.Entity;
import org.spongepowered.api.entity.living.Living;
import org.spongepowered.api.entity.living.player.CooldownTracker;
import org.spongepowered.api.entity.living.player.Player;
import org.spongepowered.api.entity.living.player.User;
import org.spongepowered.api.event.block.InteractBlockEvent;
import org.spongepowered.api.content.event.cause.entity.DismountType;
import org.spongepowered.api.content.event.cause.entity.MovementType;
import org.spongepowered.api.event.cause.entity.SpawnType;
import org.spongepowered.api.content.event.cause.entity.damage.DamageType;
import org.spongepowered.api.content.event.cause.entity.damage.source.DamageSource;
import org.spongepowered.api.event.item.inventory.InteractItemEvent;
import org.spongepowered.api.item.inventory.ItemStackSnapshot;
import org.spongepowered.api.profile.GameProfile;
import org.spongepowered.api.projectile.source.ProjectileSource;
import org.spongepowered.api.service.permission.Subject;
import org.spongepowered.api.util.Ticks;
import org.spongepowered.api.world.LocatableBlock;
import org.spongepowered.api.world.Location;
import org.spongepowered.api.world.World;
import org.spongepowered.api.content.world.explosion.Explosion;
import org.spongepowered.api.content.world.portal.Portal;
import org.spongepowered.api.content.world.portal.PortalLogic;
import org.spongepowered.api.world.server.ServerLocation;
import org.spongepowered.api.world.server.ServerWorld;
import org.spongepowered.eventgen.annotations.NoFactoryMethod;
import org.spongepowered.math.vector.Vector3d;
import org.spongepowered.plugin.PluginContainer;
import java.util.UUID;
import org.spongepowered.api.event.EventContextKey;
import org.spongepowered.api.event.EventContextKeys;

/**
 * Content-specific entries split out of {@code EventContextKeys}: their value types live in the
 * content layer, so core cannot reference them.
 */
public final class ContentEventContextKeys {

    // @formatter:off

    /**
     * Represents the {@link DamageType} to an entity.
     */
    public static final EventContextKey<DamageType> DAMAGE_TYPE = ContentEventContextKeys.key(ResourceKey.sponge("damage_type"), DamageType.class);

    /**
     * Used when a {@link Player} dismounts from an {@link Entity}.
     */
    public static final EventContextKey<DismountType> DISMOUNT_TYPE = ContentEventContextKeys.key(ResourceKey.sponge("dismount_type"), DismountType.class);

    /**
     * Represents the last {@link DamageSource} to an {@link Entity}.
     */
    public static final EventContextKey<DamageSource> LAST_DAMAGE_SOURCE = ContentEventContextKeys.key(ResourceKey.sponge("last_damage_source"), DamageSource.class);

    /**
     * Represents the {@link MovementType} when an entity moves.
     */
    public static final EventContextKey<MovementType> MOVEMENT_TYPE = ContentEventContextKeys.key(ResourceKey.sponge("movement_type"), MovementType.class);

    /**
     * Represents a {@link Portal}.
     */
    public static final EventContextKey<Portal> PORTAL = ContentEventContextKeys.key(ResourceKey.sponge("portal"), Portal.class);

    /**
     * Represents a {@link PortalLogic}.
     */
    public static final EventContextKey<PortalLogic> PORTAL_LOGIC = ContentEventContextKeys.key(ResourceKey.sponge("portal_logic"), PortalLogic.class);

    // @formatter:on

    private static <T> EventContextKey<T> key(final ResourceKey location, final TypeToken<T> token) {
        return EventContextKey.builder().key(location).type(token).build();
    }

    private static <T> EventContextKey<T> key(final ResourceKey location, final Class<T> token) {
        return EventContextKey.builder().key(location).type(token).build();
    }
}
