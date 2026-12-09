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
package org.spongepowered.api.data;

import io.leangen.geantyref.TypeToken;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.spongepowered.api.ResourceKey;
import org.spongepowered.api.block.BlockState;
import org.spongepowered.api.block.BlockType;
import org.spongepowered.api.block.entity.BlockEntity;
import org.spongepowered.api.block.entity.carrier.CarrierBlockEntity;
import org.spongepowered.api.data.type.BodyPart;
import org.spongepowered.api.data.type.HandPreference;
import org.spongepowered.api.data.type.SkinPart;
import org.spongepowered.api.data.value.ListValue;
import org.spongepowered.api.data.value.MapValue;
import org.spongepowered.api.data.value.SetValue;
import org.spongepowered.api.data.value.Value;
import org.spongepowered.api.data.value.ValueContainer;
import org.spongepowered.api.data.value.WeightedCollectionValue;
import org.spongepowered.api.effect.VanishState;
import org.spongepowered.api.effect.particle.ParticleEffect;
import org.spongepowered.api.effect.particle.ParticleOption;
import org.spongepowered.api.effect.particle.ParticleType;
import org.spongepowered.api.effect.sound.SoundType;
import org.spongepowered.api.effect.sound.music.MusicDisc;
import org.spongepowered.api.entity.Entity;
import org.spongepowered.api.entity.EntityArchetype;
import org.spongepowered.api.entity.EntityCategory;
import org.spongepowered.api.entity.EntityType;
import org.spongepowered.api.entity.Item;
import org.spongepowered.api.entity.ai.goal.GoalExecutorTypes;
import org.spongepowered.api.entity.attribute.ItemAttribute;
import org.spongepowered.api.entity.explosive.Explosive;
import org.spongepowered.api.entity.living.Agent;
import org.spongepowered.api.entity.living.Humanoid;
import org.spongepowered.api.entity.living.Living;
import org.spongepowered.api.entity.living.player.CooldownTracker;
import org.spongepowered.api.entity.living.player.Player;
import org.spongepowered.api.entity.living.player.User;
import org.spongepowered.api.entity.living.player.gamemode.GameMode;
import org.spongepowered.api.entity.living.player.server.ServerPlayer;
import org.spongepowered.api.entity.projectile.Projectile;
import org.spongepowered.api.fluid.FluidStackSnapshot;
import org.spongepowered.api.item.ItemType;
import org.spongepowered.api.item.inventory.Inventory;
import org.spongepowered.api.item.inventory.ItemStack;
import org.spongepowered.api.item.inventory.ItemStackLike;
import org.spongepowered.api.item.inventory.ItemStackSnapshot;
import org.spongepowered.api.item.inventory.Slot;
import org.spongepowered.api.item.inventory.equipment.EquipmentType;
import org.spongepowered.api.item.inventory.type.GridInventory;
import org.spongepowered.api.profile.GameProfile;
import org.spongepowered.api.profile.property.ProfileProperty;
import org.spongepowered.api.projectile.source.ProjectileSource;
import org.spongepowered.api.registry.DefaultedRegistryType;
import org.spongepowered.api.tag.Tag;
import org.spongepowered.api.util.Axis;
import org.spongepowered.api.util.Color;
import org.spongepowered.api.util.Direction;
import org.spongepowered.api.util.MinecraftDayTime;
import org.spongepowered.api.util.Range;
import org.spongepowered.api.util.RespawnLocation;
import org.spongepowered.api.util.Ticks;
import org.spongepowered.api.util.Transform;
import org.spongepowered.api.util.orientation.Orientation;
import org.spongepowered.api.world.DefaultWorldKeys;
import org.spongepowered.api.world.SerializationBehavior;
import org.spongepowered.api.world.World;
import org.spongepowered.api.world.WorldType;
import org.spongepowered.api.world.WorldTypeEffect;
import org.spongepowered.api.world.biome.Biome;
import org.spongepowered.api.world.biome.ambient.ParticleConfig;
import org.spongepowered.api.world.biome.ambient.SoundConfig;
import org.spongepowered.api.world.biome.climate.GrassColorModifier;
import org.spongepowered.api.world.biome.climate.Precipitation;
import org.spongepowered.api.world.biome.climate.TemperatureModifier;
import org.spongepowered.api.world.biome.spawner.NaturalSpawnCost;
import org.spongepowered.api.world.biome.spawner.NaturalSpawner;
import org.spongepowered.api.world.difficulty.Difficulty;
import org.spongepowered.api.world.explosion.Explosion;
import org.spongepowered.api.world.generation.ChunkGenerator;
import org.spongepowered.api.world.generation.config.WorldGenerationConfig;
import org.spongepowered.api.world.server.ServerLocation;
import org.spongepowered.api.world.server.ServerWorld;
import org.spongepowered.api.world.server.WorldArchetype;
import org.spongepowered.api.world.server.WorldArchetypeType;
import org.spongepowered.api.world.server.storage.ServerWorldProperties;
import org.spongepowered.api.world.storage.WorldProperties;
import org.spongepowered.math.matrix.Matrix4d;
import org.spongepowered.math.vector.Vector2i;
import org.spongepowered.math.vector.Vector3d;
import org.spongepowered.math.vector.Vector3i;
import org.spongepowered.plugin.PluginContainer;

import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/**
 * An enumeration of known {@link Key}s used throughout the API.
 */
@SuppressWarnings({"unused", "WeakerAccess"})
public final class Keys {

    // @formatter:off

    // SORTFIELDS:ON

    /**
     * The {@code PotionEffectTypes#ABSORPTION} amount of a {@link Living} entity.
     */
    public static final Key<Value<Double>> ABSORPTION = Keys.key(ResourceKey.sponge("absorption"), Double.class);

    /**
     * The item a {@link Living} entity is currently using.
     * For example a player eating a food or blocking with a shield.
     *
     * <p>If there is no item, the snapshot will be empty. You can check this
     * with {@link ItemStackSnapshot#isEmpty()}.</p>
     */
    public static final Key<Value<ItemStackSnapshot>> ACTIVE_ITEM = Keys.key(ResourceKey.sponge("active_item"), ItemStackSnapshot.class);

    /**
     * Whether a {@link Player}s affects spawning.
     *
     * <p>A {@link Player} who does not affect spawning will be treated as a
     * spectator in regards to spawning. A {@code MobSpawner} will not be
     * activated by his presence and mobs around him may naturally despawn
     * if there is no other Player around who affects spawning.</p>
     */
    public static final Key<Value<Boolean>> AFFECTS_SPAWNING = Keys.key(ResourceKey.sponge("affects_spawning"), Boolean.class);

    /**
     * The age (in ticks) of an entity.
     * e.g. The age of an {@code AreaEffectCloud}.
     * <p>Note that in vanilla this value is not persisted for most entities.</p>
     */
    public static final Key<Value<Integer>> AGE = Keys.key(ResourceKey.sponge("age"), Integer.class);

    /**
     * The additional ambient sound settings in a {@link Biome}
     * Readonly
     */
    public static final Key<Value<SoundConfig.Additional>> AMBIENT_ADDITIONAL_SOUND = Keys.key(ResourceKey.sponge("ambient_additional_sound"), SoundConfig.Additional.class);

    /**
     * The ambient lightning of a {@link WorldType}.
     * <p>Affects ambient light effects in a {@link ServerWorld} of that type.</p>
     * <p>In Vanilla, the value will be between {@code 0.0} and {@code 1.0}</p>
     * Readonly
     */
    public static final Key<Value<Float>> AMBIENT_LIGHTING = Keys.key(ResourceKey.sponge("ambient_lighting"), Float.class);

    /**
     * The ambient mood settings in a {@link Biome}
     * Readonly
     */
    public static final Key<Value<SoundConfig.Mood>> AMBIENT_MOOD = Keys.key(ResourceKey.sponge("ambient_mood"), SoundConfig.Mood.class);

    /**
     * The ambient particle settings in a {@link Biome}
     * Readonly
     */
    public static final Key<Value<ParticleConfig>> AMBIENT_PARTICLE = Keys.key(ResourceKey.sponge("ambient_particle"), ParticleConfig.class);

    /**
     * The ambient sound in a {@link Biome}
     * Readonly
     */
    public static final Key<Value<SoundType>> AMBIENT_SOUND = Keys.key(ResourceKey.sponge("ambient_sound"), SoundType.class);

    /**
     * The background music settings in a {@link Biome}
     * Readonly
     */
    public static final Key<Value<SoundConfig.BackgroundMusic>> BACKGROUND_MUSIC = Keys.key(ResourceKey.sponge("background_music"), SoundConfig.BackgroundMusic.class);

    /**
     * The width of the physical form of an {@link Entity}.
     *
     * <p>Together with {@link #HEIGHT} and {@code ContentKeys#SCALE} this defines
     * the size of an {@link Entity}.</p>
     * Readonly
     */
    public static final Key<Value<Double>> BASE_SIZE = Keys.key(ResourceKey.sponge("base_size"), Double.class);

    /**
     * The base vehicle a passenger is riding at the moment.
     * This may be different from {@link Keys#VEHICLE} as the
     * vehicle an {@link Entity} is riding may itself be the passenger of
     * another vehicle.
     * Readonly
     */
    public static final Key<Value<Entity>> BASE_VEHICLE = Keys.key(ResourceKey.sponge("base_vehicle"), Entity.class);

    /**
     * Whether a {@link WorldType} allows using beds.
     * <p>When bed usage is not allowed beds will instead explode in a {@link ServerWorld world} of that type.</p>
     * <p>Also see {@link #RESPAWN_ANCHOR_USABLE}</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> BEDS_USABLE = Keys.key(ResourceKey.sponge("beds_usable"), Boolean.class);

    /**
     * The default temperature of a {@link Biome} or the biome at a specific {@link ServerLocation}.
     * For the exact block temperature see {@code ContentKeys#BLOCK_TEMPERATURE}.
     * Readonly
     */
    public static final Key<Value<Double>> BIOME_TEMPERATURE = Keys.key(ResourceKey.sponge("biome_temperature"), Double.class);

    /**
     * The amount of light that is emitted by the surrounding blocks at a block {@link ServerLocation}.
     * The value scales normally from 0 to 1.
     * <p>In vanilla minecraft is this value in steps of 1/15 from 0 to 1.</p>
     * <p>For the skylight see {@link #SKY_LIGHT}.</p>
     * Readonly
     * <p>
     * Or the blocklight override for a {@code DisplayEntity}.
     * </p>
     */
    public static final Key<Value<Integer>> BLOCK_LIGHT = Keys.key(ResourceKey.sponge("block_light"), Integer.class);

    /**
     * The {@link BlockState} of a {@code BlockOccupiedMinecart}, {@code FallingBlock} or {@code Piston}.
     */
    public static final Key<Value<BlockState>> BLOCK_STATE = Keys.key(ResourceKey.sponge("block_state"), BlockState.class);

    /**
     * The rotation of specific body parts of a {@code ArmorStand} or {@link Living}.
     *
     * <p>This value provides a mapping, effectively combining the data
     * referenced by {@link #HEAD_ROTATION}, {@link #CHEST_ROTATION},
     * {@code ContentKeys#RIGHT_ARM_ROTATION}, {@code ContentKeys#LEFT_ARM_ROTATION},
     * {@code ContentKeys#RIGHT_LEG_ROTATION}, and {@code ContentKeys#LEFT_LEG_ROTATION}.</p>
     */
    public static final Key<MapValue<BodyPart, Vector3d>> BODY_ROTATIONS = Keys.mapKey(ResourceKey.sponge("body_rotations"), BodyPart.class, Vector3d.class);

    /**
     * The width of the interactable form of an {@link Entity}.
     *
     * <p>Together with {@link #BOUNDING_BOX_HEIGHT} this defines
     * the size of the {@link Entity}'s bounding box.</p>
     * Readonly(Entity.class) expect Interaction
     */
    public static final Key<Value<Double>> BOUNDING_BOX_BASE_SIZE = Keys.key(ResourceKey.sponge("bounding_box_base_size"), Double.class);

    /**
     * The height of the interactable form of an {@link Entity}.
     *
     * <p>Together with {@link #BOUNDING_BOX_BASE_SIZE} this defines
     * the size of the {@link Entity}'s bounding box.</p>
     * Readonly(Entity.class) expect Interaction
     */
    public static final Key<Value<Double>> BOUNDING_BOX_HEIGHT = Keys.key(ResourceKey.sponge("bounding_box_height"), Double.class);

    /**
     * Whether a {@link Humanoid} can fly.
     *
     * <p>For a {@link Player} this means they are able to toggle flight mode
     * by double-tapping the jump button.</p>
     */
    public static final Key<Value<Boolean>> CAN_FLY = Keys.key(ResourceKey.sponge("can_fly"), Boolean.class);

    /**
     * Whether a {@link Living} entity may change blocks.
     * This mostly applies to {@code Enderman} or
     * {@code Creeper}s, but also to some projectiles like {@code IgnitingProjectile}s or {@code WitherSkull}.
     */
    public static final Key<Value<Boolean>> CAN_GRIEF = Keys.key(ResourceKey.sponge("can_grief"), Boolean.class);

    /**
     * Whether a {@link ServerPlayer} can will see colours sent in messages.
     */
    public static final Key<Value<Boolean>> CHAT_COLORS_ENABLED = Keys.key(ResourceKey.sponge("chat_colors_enabled"), Boolean.class);

    /**
     * The rotation of the {@code BodyParts#CHEST}.
     */
    public static final Key<Value<Vector3d>> CHEST_ROTATION = Keys.key(ResourceKey.sponge("chest_rotation"), Vector3d.class);

    /**
     * The chunk generator of a {@link World}
     * Readonly
     */
    public static final Key<Value<ChunkGenerator>> CHUNK_GENERATOR = Keys.key(ResourceKey.sponge("chunk_generator"), ChunkGenerator.class);

    /**
     * The {@link Color} of an {@link ItemStack}
     * <p>
     *     e.g. {@code ItemTypes#LEATHER_CHESTPLATE} or {@code ItemTypes#POTION} custom color
     * </p>
     * or an {@code AreaEffectCloud}.
     */
    public static final Key<Value<Color>> COLOR = Keys.key(ResourceKey.sponge("color"), Color.class);

    /**
     * The coordinate scale of a {@link WorldType} applied to the coordinates of a {@link ServerPlayer player}
     * when traveling in between {@link ServerWorld worlds}.
     * <p>
     * Best seen when transferring that player from one world to another (as the player's
     * coordinates will adjust to the scale of the destination world's).
     * </p>
     * Readonly
     */
    public static final Key<Value<Double>> COORDINATE_MULTIPLIER = Keys.key(ResourceKey.sponge("coordinate_multiplier"), Double.class);

    /**
     * Overrides whether a {@link WorldType} allows the {@code EnderDragon} fight mechanic to spawn.
     * <p>By default, the dragon only spawns in the {@link DefaultWorldKeys#THE_END} world with {@code WorldTypes#THE_END} world type.</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> CREATE_DRAGON_FIGHT = Keys.key(ResourceKey.sponge("create_dragon_fight"), Boolean.class);

    /**
     * The creator, usually of an {@link Entity}. It is up to the implementation to define.
     */
    public static final Key<Value<UUID>> CREATOR = Keys.key(ResourceKey.sponge("creator"), UUID.class);

    /**
     * The custom name of an {@link Entity}, {@link ItemStack} or {@link BlockEntity}.
     * <p>If no custom name is set the dataholder may still have a {@link Keys#DISPLAY_NAME}</p>
     */
    public static final Key<Value<Component>> CUSTOM_NAME = Keys.key(ResourceKey.sponge("custom_name"), Component.class);

    /**
     * The despawn delay (in ticks) of a {@link Item}, {@code Endermite}, {@code WeatherType} {@code TraderLlama} or {@code EyeOfEnder}.
     */
    public static final Key<Value<Ticks>> DESPAWN_DELAY = Keys.key(ResourceKey.sponge("despawn_delay"), Ticks.class);

    /**
     * The {@link Direction} a {@link BlockState}, {@code Hanging}, or {@code Shulker} is facing or the
     * heading of a {@code ShulkerBullet}.
     */
    public static final Key<Value<Direction>> DIRECTION = Keys.key(ResourceKey.sponge("direction"), Direction.class);

    /**
     * The display name of an {@link Entity}, {@link ItemStack} or {@link BlockEntity}.
     *
     * <p>To change a display name set a {@link Keys#CUSTOM_NAME} instead.</p>
     * <p>On an {@link Entity}, this represents a combination of {@link Keys#CUSTOM_NAME} (if set), scoreboard info, and any click data.</p>
     * <p>On an {@link ItemStack}, this represents the {@link Keys#CUSTOM_NAME} or if not set the {@link ItemType}s translation.
     * <p>On a {@link BlockEntity}, this usually represents the name displayed in its {@link org.spongepowered.api.item.inventory.Container}
     * <p>On a {@link World} or {@link ServerWorldProperties}, this represents the display name of the corresponding {@link ServerWorld}</p>
     * <p>On a {@code TextDisplay} this is modifiable.</p>
     */
    public static final Key<Value<Component>> DISPLAY_NAME = Keys.key(ResourceKey.sponge("display_name"), Component.class);

    /**
     * The dominant {@link HandPreference} of an {@link Agent} entity.
     *
     * <p><em>NOTE:</em> For {@link Player}s is this key read-only, the
     * {@link HandPreference} of a player can not be changed server-side.</p>
     */
    public static final Key<Value<HandPreference>> DOMINANT_HAND = Keys.key(ResourceKey.sponge("dominant_hand"), HandPreference.class);

    /**
     * The current level of exhaustion of a {@link Humanoid}.
     *
     * <p>When the exhaustion level reaches 0, saturation is usually diminished
     * such that saturation is decreased and then exhaustion is reset to the
     * maximum. This type of effect occurs over time and can be modified by
     * movements and actions performed by the {@link Humanoid}.</p>
     */
    public static final Key<Value<Double>> EXHAUSTION = Keys.key(ResourceKey.sponge("exhaustion"), Double.class);

    /**
     * The amount of experience a {@link Player} has or an {@code ExperienceOrb} contains.
     */
    public static final Key<Value<Integer>> EXPERIENCE = Keys.key(ResourceKey.sponge("experience"), Integer.class);

    /**
     * The total experience a {@link Player} requires to advance from his current level to the next one.
     * Readonly
     */
    public static final Key<Value<Integer>> EXPERIENCE_FROM_START_OF_LEVEL = Keys.key(ResourceKey.sponge("experience_from_start_of_level"), Integer.class);

    /**
     * The current level a {@link Player} has.
     */
    public static final Key<Value<Integer>> EXPERIENCE_LEVEL = Keys.key(ResourceKey.sponge("experience_level"), Integer.class);

    /**
     * The amount of experience a {@link Player} has collected towards the next level.
     */
    public static final Key<Value<Integer>> EXPERIENCE_SINCE_LEVEL = Keys.key(ResourceKey.sponge("experience_since_level"), Integer.class);

    /**
     * The radius of the {@link Explosion} to be created by detonating an {@link Explosive}.
     *
     * <p>May be absent if the explosion radius is unknown because it is either
     * determined randomly at the time of the explosion or computed from the
     * context in which the {@link Explosive} explodes.</p>
     */
    public static final Key<Value<Float>> EXPLOSION_RADIUS = Keys.key(ResourceKey.sponge("explosion_radius"), Float.class);

    /**
     * The eye height of an {@link Entity}.
     * Readonly
     */
    public static final Key<Value<Double>> EYE_HEIGHT = Keys.key(ResourceKey.sponge("eye_height"), Double.class);

    /**
     * The eye position of an {@link Entity}.
     * Readonly
     */
    public static final Key<Value<Vector3d>> EYE_POSITION = Keys.key(ResourceKey.sponge("eye_position"), Vector3d.class);

    /**
     * The distance an {@link Entity} has fallen.
     */
    public static final Key<Value<Double>> FALL_DISTANCE = Keys.key(ResourceKey.sponge("fall_distance"), Double.class);

    /**
     * The delay in ticks until the {@link Entity} will be damaged by the fire.
     */
    public static final Key<Value<Ticks>> FIRE_DAMAGE_DELAY = Keys.key(ResourceKey.sponge("fire_damage_delay"), Ticks.class);

    /**
     * The amount of ticks an {@link Entity} is still burning.
     */
    public static final Key<Value<Ticks>> FIRE_TICKS = Keys.key(ResourceKey.sponge("fire_ticks"), Ticks.class);

    /**
     * The time a {@link User} first joined on the Server.
     */
    public static final Key<Value<Instant>> FIRST_DATE_JOINED = Keys.key(ResourceKey.sponge("first_date_joined"), Instant.class);

    /**
     * The fixed time in a {@link ServerWorld world} of a {@link WorldType}.
     * <p>If set the time is fixed at a particular {@link MinecraftDayTime} otherwise time flows freely.</p>
     * Readonly
     */
    public static final Key<Value<MinecraftDayTime>> FIXED_TIME = Keys.key(ResourceKey.sponge("fixed_time"), MinecraftDayTime.class);

    /**
     * The speed at which an {@link Player} flies.
     */
    public static final Key<Value<Double>> FLYING_SPEED = Keys.key(ResourceKey.sponge("flying_speed"), Double.class);

    /**
     * The color of fog in a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<Color>> FOG_COLOR = Keys.key(ResourceKey.sponge("fog_color"), Color.class);

    /**
     * The color override for foliage in a {@link Biome}.
     * <p>Such as {@code BlockTypes#OAK_LEAVES}, other leaves, {@code BlockTypes#VINE}</p>
     * <p>If not present foliage color is instead determined by {@link #BIOME_TEMPERATURE} and {@link #HUMIDITY}</p>
     * Readonly
     */
    public static final Key<Value<Color>> FOLIAGE_COLOR = Keys.key(ResourceKey.sponge("foliage_color"), Color.class);

    /**
     * The food level of a {@link Humanoid}.
     *
     * <p>For a {@link Humanoid}, food level has health effects, depending on game difficulty and
     * hunger levels. If the food level is high enough, the humanoid may heal. If the food level is at 0,
     * the humanoid may starve.</p>
     */
    public static final Key<Value<Integer>> FOOD_LEVEL = Keys.key(ResourceKey.sponge("food_level"), Integer.class);

    /**
     * The time (in ticks) an {@link Entity} is frozen.
     */
    public static final Key<Value<Ticks>> FROZEN_TIME = Keys.key(ResourceKey.sponge("frozen_time"), Ticks.class);

    /**
     * The {@link GameMode} a {@link Humanoid} or {@link ServerWorldProperties} or {@link World} has.
     */
    public static final Key<Value<GameMode>> GAME_MODE = Keys.key(ResourceKey.sponge("game_mode"), GameMode.class);

    /**
     * The player represented by a {@code BlockTypes#PLAYER_HEAD} (and {@code BlockTypes#PLAYER_WALL_HEAD})
     * {@link BlockState} or a {@code ItemTypes#PLAYER_HEAD} {@link ItemStack}.
     *
     * <p>The offered game profile will be set exactly, unlike in vanilla where the game profile will
     * be resolved automatically for properties (including textures). You can obtain a game profile with
     * properties using {@link org.spongepowered.api.profile.GameProfileManager#profile}.</p>
     */
    public static final Key<Value<GameProfile>> GAME_PROFILE = Keys.key(ResourceKey.sponge("game_profile"), GameProfile.class);

    /**
     * The color override for grass in a {@link Biome}.
     * <p>Such as {@code BlockTypes#GRASS_BLOCK}, {@code BlockTypes#SHORT_GRASS}, {@code BlockTypes#TALL_GRASS}, {@code BlockTypes#FERN}, {@code BlockTypes#LARGE_FERN}, {@code BlockTypes#SUGAR_CANE}</p>
     * <p>If not present grass color is instead determined by {@link #BIOME_TEMPERATURE} and {@link #HUMIDITY}</p>
     * Readonly
     */
    public static final Key<Value<Color>> GRASS_COLOR = Keys.key(ResourceKey.sponge("grass_color"), Color.class);

    /**
     * The grass color modifier in a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<GrassColorModifier>> GRASS_COLOR_MODIFIER = Keys.key(ResourceKey.sponge("grass_color_modifier"), GrassColorModifier.class);

    /**
     * Whether a {@link WorldType} generates a {@link ServerWorld world} with a ceiling at some
     * pre-determined y value composed of {@code BlockTypes#BEDROCK}. Most notable usage of
     * this is for the {@code WorldTypes#THE_NETHER}.
     *
     * <p>In Vanilla, used in weather, map items, and respawning mechanics</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> HAS_CEILING = Keys.key(ResourceKey.sponge("has_ceiling"), Boolean.class);

    /**
     * Whether a {@link WorldType} allows {@code Raid} to spawn.
     * <p>If true {@link ServerPlayer players} who have the {@code PotionEffectTypes#BAD_OMEN} effect
     * can cause a {@code Raid} while in a {@link ServerWorld world} of that type.</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> HAS_RAIDS = Keys.key(ResourceKey.sponge("has_rais"), Boolean.class);

    /**
     * Whether the {@link ServerWorld world} of a {@link WorldType} will have global lighting, used
     * in game mechanics such as {@link Entity} spawning.
     * <p>In Vanilla, used in weather, lighting engine, and respawning mechanics</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> HAS_SKYLIGHT = Keys.key(ResourceKey.sponge("has_skylight"), Boolean.class);

    /**
     * Whether a server player has viewed the credits.
     *
     * <p>The credits are displayed the first time a player returns to the overworld safely using an end portal.</p>
     */
    public static final Key<Value<Boolean>> HAS_VIEWED_CREDITS = Keys.key(ResourceKey.sponge("has_viewed_credits"), Boolean.class);

    /**
     * The rotation of a {@link Living}'s or {@code ArmorStand}'s head.
     *
     * <p>The format of the rotation is represented by:</p>
     *
     * <ul>
     *     <li>{@code x -> pitch}</li>
     * <li> {@code y -> yaw}</li>
     * <li>{@code z -> roll}</li>
     * </ul>
     *
     * <p>Note that the pitch will be the same x value returned by
     * {@link Entity#rotation()} and Minecraft does not currently support
     * head roll so the z value will always be zero.</p>
     */
    public static final Key<Value<Vector3d>> HEAD_ROTATION = Keys.key(ResourceKey.sponge("head_rotation"), Vector3d.class);

    /**
     * A {@link Living}'s or {@code EndCrystal}'s current health.
     *
     * <p>The range of the health depends on the object on which this
     * method is defined. For {@link Player Players} in Minecraft, the nominal range is
     * between 0 and 20, inclusive, but the range can be adjusted.</p>
     *
     * <p>Convention dictates that health does not fall below 0 but this
     * convention may be broken.</p>
     */
    public static final Key<Value<Double>> HEALTH = Keys.key(ResourceKey.sponge("health"), Double.class);

    /**
     * The value a {@link ServerPlayer}s max-health (excluding absorption) in the GUI will scale to.
     * <p>Two health is equal to one heart displayed.</p>
     * <p>With scaling is disabled health automatically scales to {@link #MAX_HEALTH}</p>
     */
    public static final Key<Value<Double>> HEALTH_SCALE = Keys.key(ResourceKey.sponge("health_scale"), Double.class);

    /**
     * The height of the physical form of an {@link Entity}.
     *
     * <p>Together with {@link #BASE_SIZE} and {@code ContentKeys#SCALE} this defines the size of an
     * {@link Entity}.</p>
     * Readonly
     */
    public static final Key<Value<Double>> HEIGHT = Keys.key(ResourceKey.sponge("height"), Double.class);

    /**
     * The humidity of a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<Double>> HUMIDITY = Keys.key(ResourceKey.sponge("humidity"), Double.class);

    /**
     * The tag to determine which {@link BlockType blocks} burn infinitely in a {@link ServerWorld world} of a {@link WorldType}.
     * Readonly
     */
    public static final Key<Value<Tag<BlockType>>> INFINIBURN = Keys.key(ResourceKey.sponge("infiniburn"), new TypeToken<Tag<BlockType>>() {});

    /**
     * Whether a world of a {@link ServerWorldProperties} was initialized.
     */
    public static final Key<Value<Boolean>> INITIALIZED = Keys.key(ResourceKey.sponge("initialized"), Boolean.class);

    /**
     * The amount of ticks an {@link Entity} will remain invulnerable for.
     */
    public static final Key<Value<Ticks>> INVULNERABILITY_TICKS = Keys.key(ResourceKey.sponge("invulnerability_ticks"), Ticks.class);

    /**
     * Whether an {@link Entity} is invulnerable.
     *
     * <p>This does not protect from the void, players in creative mode,
     * and manual killing like the /kill command.</p>
     */
    public static final Key<Value<Boolean>> INVULNERABLE = Keys.key(ResourceKey.sponge("invulnerable"), Boolean.class);

    /**
     * Whether a {@link Living} is considered an adult.
     */
    public static final Key<Value<Boolean>> IS_ADULT = Keys.key(ResourceKey.sponge("is_adult"), Boolean.class);

    /**
     * Whether an {@link Agent}s AI is enabled.
     */
    public static final Key<Value<Boolean>> IS_AI_ENABLED = Keys.key(ResourceKey.sponge("is_ai_enabled"), Boolean.class);

    /**
     * Whether a custom name is visible on an {@link Entity}.
     */
    public static final Key<Value<Boolean>> IS_CUSTOM_NAME_VISIBLE = Keys.key(ResourceKey.sponge("is_custom_name_visible"), Boolean.class);

    /**
     * Whether a {@link Player} is flying with an {@code ItemTypes#ELYTRA}.
     */
    public static final Key<Value<Boolean>> IS_ELYTRA_FLYING = Keys.key(ResourceKey.sponge("is_elytra_flying"), Boolean.class);

    /**
     * Whether an {@link Entity} is flying. TODO only player?
     *
     * <p>This key only tells whether an entity is flying at the moment. On a
     * {@link Player} it does not necessarily mean that the player may toggle
     * freely between flying and walking. To check whether a player may switch
     * his flying state, check {@link #CAN_FLY}.</p>
     */
    public static final Key<Value<Boolean>> IS_FLYING = Keys.key(ResourceKey.sponge("is_flying"), Boolean.class);

    /**
     * Whether an {@link Entity} has a glowing outline.
     */
    public static final Key<Value<Boolean>> IS_GLOWING = Keys.key(ResourceKey.sponge("is_glowing"), Boolean.class);

    /**
     * Whether something is affected by gravity.
     * e.g. {@link Entity}s and {@link BlockState}s
     * Readonly(BlockState.class)
     */
    public static final Key<Value<Boolean>> IS_GRAVITY_AFFECTED = Keys.key(ResourceKey.sponge("is_gravity_affected"), Boolean.class);

    /**
     * Whether an {@link Entity} is currently invisible.
     * This will only simply render the entity as vanished,
     * but not prevent any entity updates being sent to clients.
     * To fully "vanish" an {@link Entity}, use {@link #VANISH_STATE}.
     */
    public static final Key<Value<Boolean>> IS_INVISIBLE = Keys.key(ResourceKey.sponge("is_invisible"), Boolean.class);

    /**
     * Whether a world of a {@link World} or {@link ServerWorldProperties} is supposed to be loaded at startup.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_LOAD_ON_STARTUP = Keys.key(ResourceKey.sponge("is_load_on_startup"), Boolean.class);

    /**
     * Whether an {@link Entity} or leaves {@link BlockState} will
     * be prevented from despawning/decaying.
     *
     * <p>In Vanilla, entities may despawn if the player moves too far from
     * them. A persisting entity will not be removed due to no players being
     * near it.</p>
     */
    public static final Key<Value<Boolean>> IS_PERSISTENT = Keys.key(ResourceKey.sponge("is_persistent"), Boolean.class);

    /**
     * Whether an {@link Entity} is silent.
     *
     * <p>A silent entity will not emit sounds or make noises.</p>
     */
    public static final Key<Value<Boolean>> IS_SILENT = Keys.key(ResourceKey.sponge("is_silent"), Boolean.class);

    /**
     * Whether a {@code Bat}, {@code Fox} or {@link Player} is sleeping.
     *
     * <p>If a player is considered sleeping as per this data value, the player does
     * not need to be in bed in order for the other players to be able to
     * advance through the night by going to bed.</p>
     * Readonly(Player.class)
     */
    public static final Key<Value<Boolean>> IS_SLEEPING = Keys.key(ResourceKey.sponge("is_sleeping"), Boolean.class);

    /**
     * Whether a {@link Player Player's} sleeping status is ignored when checking whether to
     * skip the night due to players sleeping. The time in a world will be
     * advanced to day if all players in it either are sleeping or are set to ignore.
     */
    public static final Key<Value<Boolean>> IS_SLEEPING_IGNORED = Keys.key(ResourceKey.sponge("is_sleeping_ignored"), Boolean.class);

    /**
     * Whether an {@link Entity} is sneaking.
     *
     * <p>Sneaking entities generally move slower and do not make walking
     * sounds.</p>
     */
    public static final Key<Value<Boolean>> IS_SNEAKING = Keys.key(ResourceKey.sponge("is_sneaking"), Boolean.class);

    /**
     * Whether an {@link Entity} is sprinting.
     */
    public static final Key<Value<Boolean>> IS_SPRINTING = Keys.key(ResourceKey.sponge("is_sprinting"), Boolean.class);

    /**
     * Whether an {@link Entity} like {@code Wolf} is wet.
     * Readonly(Entity.class) except Wolf
     */
    public static final Key<Value<Boolean>> IS_WET = Keys.key(ResourceKey.sponge("is_wet"), Boolean.class);

    /**
     * The {@link ItemAttribute}s an {@link ItemStackLike} can apply.
     */
    public static final Key<ListValue<ItemAttribute>> ITEM_ATTRIBUTES = Keys.listKey(ResourceKey.sponge("item_attributes"), ItemAttribute.class);

    /**
     * The default item name of an {@link ItemStack}.
     * <p>May be overridden by {@link #CUSTOM_NAME}</p>
     */
    public static final Key<Value<Component>> ITEM_NAME = Keys.key(ResourceKey.sponge("item_name"), Component.class);

    /**
     * The {@link ItemStackSnapshot item} in an
     * {@link Item}, {@code ItemFrame}, {@code Jukebox}, {@code Lectern} or
     * {@code Potion}.
     */
    public static final Key<Value<ItemStackSnapshot>> ITEM_STACK_SNAPSHOT = Keys.key(ResourceKey.sponge("item_stack_snapshot"), ItemStackSnapshot.class);

    /**
     * The last attacking {@link Entity} of a {@link Living}.
     */
    public static final Key<Value<Entity>> LAST_ATTACKER = Keys.key(ResourceKey.sponge("last_attacker"), Entity.class);

    /**
     * The last damage a {@link Living} received.
     */
    public static final Key<Value<Double>> LAST_DAMAGE_RECEIVED = Keys.key(ResourceKey.sponge("last_damage_received"), Double.class);

    /**
     * The last time a {@link User} joined on the server.
     */
    public static final Key<Value<Instant>> LAST_DATE_JOINED = Keys.key(ResourceKey.sponge("last_date_joined"), Instant.class);

    /**
     * The last time a {@link User} has been playing on the server.
     */
    public static final Key<Value<Instant>> LAST_DATE_PLAYED = Keys.key(ResourceKey.sponge("last_date_played"), Instant.class);

    /**
     * The holder of a leashed {@link Entity}
     * e.g. a {@link Player} or {@code LeashKnot}.
     * <p>Usually, a {@code LeashKnot} will always exist so long as there is
     * a leashed {@link Entity} attached. If the leash is broken, the leash
     * hitch is removed.</p>
     */
    public static final Key<Value<Entity>> LEASH_HOLDER = Keys.key(ResourceKey.sponge("leash_holder"), Entity.class);

    /**
     * The amount of light that emitted by a {@link BlockState}.
     * Readonly
     */
    public static final Key<Value<Integer>> LIGHT_EMISSION = Keys.key(ResourceKey.sponge("light_emission"), Integer.class);

    /**
     * A {@link ServerPlayer}'s client language.
     */
    public static final Key<Value<Locale>> LOCALE = Keys.key(ResourceKey.sponge("locale"), Locale.class);

    /**
     * The token used to lock a {@link CarrierBlockEntity}. Or the token on an {@link ItemStack} to unlock it.
     */
    public static final Key<Value<String>> LOCK_TOKEN = Keys.key(ResourceKey.sponge("lock_token"), String.class);

    /**
     * The displayed description ("lore") text of an {@link ItemStack}.
     *
     * <p>The lore text is usually displayed when the player hovers his cursor
     * over the stack. For the contents of a book see {@code ContentKeys#PAGES}
     * instead.</p>
     */
    public static final Key<ListValue<Component>> LORE = Keys.listKey(ResourceKey.sponge("lore"), Component.class);

    /**
     * The maximum air supply a {@link Living} may have.
     *
     * <p>For the current amount of air, check {@link #REMAINING_AIR}.</p>
     */
    public static final Key<Value<Integer>> MAX_AIR = Keys.key(ResourceKey.sponge("max_air"), Integer.class);

    /**
     * The maximum exhuastion of a {@link Humanoid}. Readonly.
     *
     * @see Keys#EXHAUSTION
     */
    public static final Key<Value<Double>> MAX_EXHAUSTION = Keys.key(ResourceKey.sponge("max_exhaustion"), Double.class);

    /**
     * The maximum food level of a {@link Humanoid}. Readonly.
     *
     * @see Keys#FOOD_LEVEL
     */
    public static final Key<Value<Integer>> MAX_FOOD_LEVEL = Keys.key(ResourceKey.sponge("max_food_level"), Integer.class);

    /**
     * The frozen time after which an {@link Entity} is completely frozen. Readonly.
     *
     * @see Keys#FROZEN_TIME
     */
    public static final Key<Value<Ticks>> MAX_FROZEN_TIME = Keys.key(ResourceKey.sponge("max_frozen_time"), Ticks.class);

    /**
     * The maximum health of a {@link Living}.
     *
     * <p>The maximum health set here may affect the attribute increasing
     * health points. The base health should be minded that it may be lower
     * than the total maximum health of the entity.</p>
     */
    public static final Key<Value<Double>> MAX_HEALTH = Keys.key(ResourceKey.sponge("max_health"), Double.class);

    /**
     * The maximum saturation of a {@link Humanoid}. Readonly.
     *
     * @see Keys#SATURATION
     */
    public static final Key<Value<Double>> MAX_SATURATION = Keys.key(ResourceKey.sponge("max_saturation"), Double.class);

    /**
     * The maximum stack size of slots in an inventory. For most vanilla inventories this is 64.
     * Readonly
     */
    public static final Key<Value<Integer>> MAX_STACK_SIZE = Keys.key(ResourceKey.sponge("max_stack_size"), Integer.class);

    /**
     * The settings for entities that can naturally spawn in a {@link Biome}.
     * <p>See {@link #SPAWN_CHANCE} for the spawn chance during world generation</p>
     * Readonly
     */
    public static final Key<MapValue<EntityCategory, List<NaturalSpawner>>> NATURAL_SPAWNERS = Keys.mapKey(ResourceKey.sponge("natural_spawners"), TypeToken.get(EntityCategory.class), new TypeToken<List<NaturalSpawner>>() {});

    /**
     * The cost settings for {@link #NATURAL_SPAWNERS} in a {@link Biome}.
     * <p>This is an alternative to mob-cap</p>
     * Readonly
     */
    public static final Key<MapValue<EntityType<?>, NaturalSpawnCost>> NATURAL_SPAWNER_COST = Keys.mapKey(ResourceKey.sponge("natural_spawner_cost"), new TypeToken<EntityType<?>>() {}, TypeToken.get(NaturalSpawnCost.class));

    /**
     * Whether a {@link WorldType} is considered natural.
     * <p>Natural worlds allow
     * sleeping in beds and setting the respawn point,
     * {@code BlockTypes#NETHER_PORTAL} portals to spawn {@code ZombifiedPiglin} and
     * {@code ItemTypes#COMPASS} to work</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> NATURAL_WORLD_TYPE = Keys.key(ResourceKey.sponge("natural_world_type"), Boolean.class);

    /**
     * The notifier, usually of an {@link Entity}. It is up to the implementation to define.
     */
    public static final Key<Value<UUID>> NOTIFIER = Keys.key(ResourceKey.sponge("notifier"), UUID.class);

    /**
     * Whether an {@link Entity} is currently considered to be on the ground.
     * Readonly
     */
    public static final Key<Value<Boolean>> ON_GROUND = Keys.key(ResourceKey.sponge("on_ground"), Boolean.class);

    /**
     * The {@link Orientation} of an {@code ItemFrame}.
     */
    public static final Key<Value<Orientation>> ORIENTATION = Keys.key(ResourceKey.sponge("orientation"), Orientation.class);

    /**
     * The entities that act as passengers for an {@link Entity}.
     *
     * <p>For example, a {@link Player} riding on a {@code Horse} or a
     * {@code Pig} would be considered its passenger.</p>
     */
    public static final Key<ListValue<Entity>> PASSENGERS = Keys.listKey(ResourceKey.sponge("passengers"), Entity.class);

    /**
     * The pickup delay (in ticks) of an {@link Item}.
     */
    public static final Key<Value<Ticks>> PICKUP_DELAY = Keys.key(ResourceKey.sponge("pickup_delay"), Ticks.class);

    /**
     * Whether a {@link WorldType} is safe for {@code Piglin} to not transform
     * into {@code ZombifiedPiglin} over time in a {@link ServerWorld world} of that type
     * Readonly
     */
    public static final Key<Value<Boolean>> PIGLIN_SAFE = Keys.key(ResourceKey.sponge("piglin_safe"), Boolean.class);

    /**
     * The plugin that created an {@link Inventory}
     */
    public static final Key<Value<PluginContainer>> PLUGIN_CONTAINER = Keys.key(ResourceKey.sponge("plugin_container"), PluginContainer.class);

    /**
     * The default {@link Precipitation} type of a {@link Biome}. Readonly.
     */
    public static final Key<Value<Precipitation>> PRECIPITATION = Keys.key(ResourceKey.sponge("precipitation"), Precipitation.class);

    /**
     * Whether a {@link Biome} has {@link Precipitation}. Readonly.
     */
    public static final Key<Value<Boolean>> HAS_PRECIPITATION = Keys.key(ResourceKey.sponge("has_precipitation"), Boolean.class);

    /**
     * The previous {@link GameMode} of a {@link ServerPlayer}. Readonly.
     */
    public static final Key<Value<GameMode>> PREVIOUS_GAME_MODE = Keys.key(ResourceKey.sponge("previous_game_mode"), GameMode.class);

    /**
     * The amount of air a {@link Living} has left.
     */
    public static final Key<Value<Integer>> REMAINING_AIR = Keys.key(ResourceKey.sponge("remaining_air"), Integer.class);

    /**
     * Whether a {@link WorldType} allows using {@code BlockTypes#RESPAWN_ANCHOR}s.
     * TODO check if true
     * <p>When respawn anchor usage is not allowed they will instead explode in a {@link ServerWorld world} of that type.</p>
     * <p>Also see {@link #BEDS_USABLE}</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> RESPAWN_ANCHOR_USABLE = Keys.key(ResourceKey.sponge("respawn_anchor_usable"), Boolean.class);

    /**
     * The spawn locations a {@link Player}
     * may have for various worlds based on {@link UUID} of the world.
     */
    public static final Key<MapValue<ResourceKey, RespawnLocation>> RESPAWN_LOCATIONS = Keys.mapKey(ResourceKey.sponge("respawn_locations"), ResourceKey.class, RespawnLocation.class);

    /**
     * The current saturation of a {@link Player}.
     *
     * <p>When the saturation level reaches 0, the food level is usually
     * diminished such that the food level is decreased by 1, then
     * saturation is reset to the maximum value. This type of effect occurs
     * over time and can be modified by movements and actions performed by the
     * {@link Player}.</p>
     */
    public static final Key<Value<Double>> SATURATION = Keys.key(ResourceKey.sponge("saturation"), Double.class);

    /**
     * The scoreboard tags applied to an {@link Entity}.
     *
     * @see <a href="https://minecraft.wiki/w/Scoreboard#Tags">
     * https://minecraft.wiki/w/Scoreboard#Tags</a>
     */
    public static final Key<SetValue<String>> SCOREBOARD_TAGS = Keys.setKey(ResourceKey.sponge("scoreboard_tags"), String.class);

    /**
     * Whether a {@link WorldType} is considered scorching hot.
     * <p>Affects {@code BlockTypes#WATER}, {@code BlockTypes#WET_SPONGE} and flow of {@code FluidTypes#LAVA}</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> SCORCHING = Keys.key(ResourceKey.sponge("scorching"), Boolean.class);

    /**
     * The seed of a {@link World}
     */
    public static final Key<Value<Long>> SEED = Keys.key(ResourceKey.sponge("structure_seed"), Long.class);

    /**
     * The {@link SerializationBehavior} of a {@link World} or {@link ServerWorldProperties}
     * Readonly
     */
    public static final Key<Value<SerializationBehavior>> SERIALIZATION_BEHAVIOR = Keys.key(ResourceKey.sponge("serialization_behavior"), SerializationBehavior.class);

    /**
     * The shooter of a {@link Projectile}.
     */
    public static final Key<Value<ProjectileSource>> SHOOTER = Keys.key(ResourceKey.sponge("shooter"), ProjectileSource.class);

    /**
     * The parts of a {@link ServerPlayer} skin that should be displayed.
     *
     * <p>This is a read-only value, set by the client.</p>
     */
    public static final Key<SetValue<SkinPart>> SKIN_PARTS = Keys.setKey(ResourceKey.sponge("skin_parts"), SkinPart.class);

    /**
     * The skin of a {@link Humanoid} or {@link ServerPlayer}.
     *
     * <p>Usable with {@link ProfileProperty#TEXTURES}</p>
     */
    public static final Key<Value<ProfileProperty>> SKIN_PROFILE_PROPERTY = Keys.key(ResourceKey.sponge("skin_profile_property"), ProfileProperty.class);

    /**
     * The skylight value at a {@link ServerLocation}.
     * For the blocklight see {@link #BLOCK_LIGHT}.
     * Readonly
     * <p>
     * Or the skylight override for a {@code DisplayEntity}.
     * </p>
     */
    public static final Key<Value<Integer>> SKY_LIGHT = Keys.key(ResourceKey.sponge("sky_light"), Integer.class);

    /**
     * The color of the sky in a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<Color>> SKY_COLOR = Keys.key(ResourceKey.sponge("sky_color"), Color.class);

    /**
     * The sleep timer of a {@link Player}.
     */
    public static final Key<Value<Integer>> SLEEP_TIMER = Keys.key(ResourceKey.sponge("sleep_timer"), Integer.class);

    /**
     * The index of a {@link Slot} in an {@link Inventory}.
     * The selected slot of an {@link ItemStack}. For example, the selected slot of a {@code ItemTypes#BUNDLE}.
     * Readonly
     */
    public static final Key<Value<Integer>> SLOT_INDEX = Keys.key(ResourceKey.sponge("slot_index"), Integer.class);

    /**
     * The {@link ItemStackSnapshot} stored in the holder’s {@link Inventory} at the {@link Slot} indexed by {@link #SLOT_INDEX}.
     * For example, the item in the selected slot of a {@code ItemTypes#BUNDLE}.
     * <p>
     * Usage with {@link ItemStack}s:
     * <pre>{@code
     *   final ItemStack stack = ...;
     *
     *   // Get
     *   final ItemStackSnapshot selectedItem = stack.require(Keys.SLOT_ITEM_STACK_SNAPSHOT); // Get the item in the selected slot of a bundle
     *   // Equivalent to:
     *   final ItemStackSnapshot selectedItem = stack.require(ContentKeys.INVENTORY).slot(stack.require(Keys.SLOT_INDEX)).get().peek();
     *
     *   // Set
     *   stack.offer(Keys.SLOT_ITEM_STACK_SNAPSHOT, ItemStack.of(ItemTypes.DIRT).asImmutable()); // Set the item in the selected slot of a bundle
     *   // Equivalent to:
     *   final Inventory itemInventory = stack.require(ContentKeys.INVENTORY);
     *   itemInventory.set(stack.require(Keys.SLOT_INDEX), ItemStack.of(ItemTypes.DIRT));
     *   stack.offer(ContentKeys.INVENTORY, itemInventory);
     * }</pre>
     */
    public static final Key<Value<ItemStackSnapshot>> SLOT_ITEM_STACK_SNAPSHOT = Keys.key(ResourceKey.sponge("slot_item_stack_snapshot"), ItemStackSnapshot.class);

    /**
     * The position of a {@link Slot} within a {@link GridInventory}.
     * Readonly
     */
    public static final Key<Value<Vector2i>> SLOT_POSITION = Keys.key(ResourceKey.sponge("slot_position"), Vector2i.class);

    /**
     * The side of a particular {@link Slot}, for use in querying "sided inventories".
     * Readonly
     */
    public static final Key<Value<Direction>> SLOT_SIDE = Keys.key(ResourceKey.sponge("slot_side"), Direction.class);

    /**
     * The chance for an entity to spawn in a {@link Biome} during world generation.
     * <p>Must be between 0 and 1</p>
     * <p>Also see {@link #NATURAL_SPAWNERS}</p>
     * Readonly
     */
    public static final Key<Value<Double>> SPAWN_CHANCE = Keys.key(ResourceKey.sponge("spawn_chance"), Double.class);

    /**
     * The light level needed to block monster spawning in a {@link WorldType}.
     */
    public static final Key<Value<Integer>> SPAWN_LIGHT_LIMIT = Keys.key(ResourceKey.sponge("spawn_light_limit"), Integer.class);

    /**
     * The light level range needed to block monster spawning in a {@link WorldType}
     */
    public static final Key<Value<Range<Integer>>> SPAWN_LIGHT_RANGE = Keys.key(ResourceKey.sponge("spawn_light_range"), new TypeToken<Range<Integer>>() {});

    /**
     * The {@link Entity target} of the spectator camera of a {@link Player}.
     */
    public static final Key<Value<Entity>> SPECTATOR_TARGET = Keys.key(ResourceKey.sponge("spectator_target"), Entity.class);

    /**
     * The amount of "stuck arrows" in a {@link Living}.
     */
    public static final Key<Value<Integer>> STUCK_ARROWS = Keys.key(ResourceKey.sponge("stuck_arrows"), Integer.class);

    /**
     * The swiftness of an {@link Entity} e.g. {@code Minecart}s.
     * <p>This is equivalent to the magnitude of the {@link #VELOCITY} vector</p>
     */
    public static final Key<Value<Double>> SWIFTNESS = Keys.key(ResourceKey.sponge("swiftness"), Double.class);

    /**
     * The targeted entity either by an {@link Agent} and it's
     * {@link GoalExecutorTypes#TARGET} selector or by a {@code FishingBobber} or {@code ShulkerBullet}.
     */
    public static final Key<Value<Entity>> TARGET_ENTITY = Keys.key(ResourceKey.sponge("target_entity"), Entity.class);

    /**
     * The {@link TemperatureModifier} of a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<TemperatureModifier>> TEMPERATURE_MODIFIER = Keys.key(ResourceKey.sponge("temperature_modifier"), TemperatureModifier.class);

    /**
     * Whether an {@link Entity} is transient.
     * This prevents the entity from being saved to disk.
     * The rules for this are as follows...
     *   If the entity type says that it isn't transient then this key is readonly.
     *   If the entity type says that it is transient, then this key dictates the current state.
     */
    public static final Key<Value<Boolean>> TRANSIENT = Keys.key(ResourceKey.sponge("transient"), Boolean.class);

    /**
     * The {@link Transform} of a {@code DisplayEntity}
     */
    public static final Key<Value<Transform>> TRANSFORM = Keys.key(ResourceKey.sponge("transform"), Transform.class);

    /**
     * The {@link UUID} of a custom inventory.
     */
    public static final Key<Value<UUID>> UNIQUE_ID = Keys.key(ResourceKey.sponge("unique_id"), UUID.class);

    /**
     * Whether changes to {@link Keys#SKIN_PROFILE_PROPERTY} should
     * be reflected in an entity's {@link GameProfile}.
     */
    public static final Key<Value<Boolean>> UPDATE_GAME_PROFILE = Keys.key(ResourceKey.sponge("update_game_profile"), Boolean.class);

    /**
     * The {@link VanishState} of an {@link Entity}.
     *
     * <p>The presence of a vanished entity will not be made known to a client;
     * no packets pertaining to this entity are sent. Client-side, this entity
     * will cease to exist. Server-side it may still be targeted by hostile
     * entities or collide with other entities.</p>
     *
     * <p>Vanishing an {@link Entity} ridden by other entities (see
     * {@link #PASSENGERS} will cause problems.</p>
     */
    public static final Key<Value<VanishState>> VANISH_STATE = Keys.key(ResourceKey.sponge("vanish"), VanishState.class);

    /**
     * The vehicle an {@link Entity} is riding.
     *
     * <p>Vehicles may be nested as a vehicle might itself ride another entity.
     * To get the vehicle on bottom, use {@link Keys#BASE_VEHICLE}.</p>
     */
    public static final Key<Value<Entity>> VEHICLE = Keys.key(ResourceKey.sponge("vehicle"), Entity.class);

    /**
     * The velocity of an {@link Entity}.
     */
    public static final Key<Value<Vector3d>> VELOCITY = Keys.key(ResourceKey.sponge("velocity"), Vector3d.class);

    /**
     * The client view distance of a {@link ServerPlayer}
     * <p>or the view distance in a world of a {@link World} or {@link ServerWorldProperties}</p>
     *
     * <p>This value represents the radius (around the player) in
     * unit chunks.</p>
     * Readonly
     */
    public static final Key<Value<Integer>> VIEW_DISTANCE = Keys.key(ResourceKey.sponge("view_distance"), Integer.class);

    /**
     * The base speed at which a {@link Player} or {@link Living} walks.
     */
    public static final Key<Value<Double>> WALKING_SPEED = Keys.key(ResourceKey.sponge("walking_speed"), Double.class);

    /**
     * The color of water in a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<Color>> WATER_COLOR = Keys.key(ResourceKey.sponge("water_color"), Color.class);

    /**
     * The color of water fog in a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<Color>> WATER_FOG_COLOR = Keys.key(ResourceKey.sponge("water_fog_color"), Color.class);

    /**
     * The {@link WorldArchetype} of a {@link World} or {@link ServerWorldProperties}
     * Readonly
     */
    public static final Key<Value<WorldArchetype>> WORLD_ARCHETYPE = Keys.key(ResourceKey.sponge("world_archetype"), WorldArchetype.class);

    /**
     * The {@link WorldArchetypeType} of a {@link World} or {@link ServerWorldProperties}
     * Readonly
     */
    public static final Key<Value<WorldArchetypeType>> WORLD_ARCHETYPE_TYPE = Keys.key(ResourceKey.sponge("world_archetype_type"), WorldArchetypeType.class);

    /**
     * The minimum {@code Y} coordinate of a {@link WorldType}
     * <p>Blocks cannot exist at a lower {@code Y} value in a {@link ServerWorld} of that type</p>
     * <p>In vanilla this is a multiple of 16 between -2032 and 2016</p>
     * <p>Also see {@link #WORLD_HEIGHT}</p>
     * Readonly
     */
    public static final Key<Value<Integer>> WORLD_FLOOR = Keys.key(ResourceKey.sponge("world_floor"), Integer.class);

    /**
     * The world generation config of a {@link ServerWorldProperties}
     * Readonly
     */
    public static final Key<Value<WorldGenerationConfig>> WORLD_GEN_CONFIG = Keys.key(ResourceKey.sponge("world_gen_config"), WorldGenerationConfig.class);

    /**
     * The height of a {@link WorldType}
     * <p>In vanilla this is a multiple of 16 between 16 and 4064. {@code floor+height} may not be more than 2032</p>
     * <p>Also see {@link #WORLD_FLOOR}</p>
     * Readonly
     */
    public static final Key<Value<Integer>> WORLD_HEIGHT = Keys.key(ResourceKey.sponge("world_floor"), Integer.class);

    /**
     * The logical height of a {@link WorldType}
     * <p>Restricts teleportation via {@code ItemTypes#CHORUS_FRUIT} or {@code PortalLogic}
     * or portal generation
     * to below the logical height.</p>
     * Readonly
     */
    public static final Key<Value<Integer>> WORLD_LOGICAL_HEIGHT = Keys.key(ResourceKey.sponge("world_logical_height"), Integer.class);

    /**
     * The {@link WorldType} of a {@link World} or {@link ServerWorldProperties}
     * Readonly
     */
    public static final Key<Value<WorldType>> WORLD_TYPE = Keys.key(ResourceKey.sponge("world_type"), WorldType.class);

    /**
     * The {@link WorldTypeEffect effect} of a {@link WorldType} that will play for a {@link ServerPlayer player}
     * in a {@link ServerWorld world} of this type.
     * Readonly
     */
    public static final Key<Value<WorldTypeEffect>> WORLD_TYPE_EFFECT = Keys.key(ResourceKey.sponge("world_type_effect"), WorldTypeEffect.class);

    // SORTFIELDS:OFF

    // @formatter:on

    private static <T> Key<Value<T>> key(final ResourceKey resourceKey, final TypeToken<T> token) {
        return Key.builder().key(resourceKey).elementType(token).build();
    }

    private static <T> Key<Value<T>> key(final ResourceKey resourceKey, final Class<T> type) {
        return Key.builder().key(resourceKey).elementType(type).build();
    }

    private static <T> Key<ListValue<T>> listKey(final ResourceKey resourceKey, final Class<T> elementType) {
        return Key.builder().key(resourceKey).listElementType(elementType).build();
    }

    private static <T> Key<ListValue<T>> listKey(final ResourceKey resourceKey, final TypeToken<T> elementType) {
        return Key.builder().key(resourceKey).listElementType(elementType).build();
    }

    private static <T> Key<SetValue<T>> setKey(final ResourceKey resourceKey, final Class<T> elementType) {
        return Key.builder().key(resourceKey).setElementType(elementType).build();
    }

    private static <T> Key<SetValue<T>> setKey(final ResourceKey resourceKey, final TypeToken<T> elementType) {
        return Key.builder().key(resourceKey).setElementType(elementType).build();
    }

    private static <K, V> Key<MapValue<K, V>> mapKey(final ResourceKey resourceKey, final Class<K> keyType, final Class<V> valueType) {
        return Key.builder().key(resourceKey).mapElementType(keyType, valueType).build();
    }

    private static <K, V> Key<MapValue<K, V>> mapKey(final ResourceKey resourceKey, final TypeToken<K> keyType, final TypeToken<V> valueType) {
        return Key.builder().key(resourceKey).mapElementType(keyType, valueType).build();
    }

    private static <T> Key<WeightedCollectionValue<T>> weightedKey(final ResourceKey resourceKey, final Class<T> elementType) {
        return Key.builder().key(resourceKey).weightedCollectionElementType(elementType).build();
    }

    private static <T> Key<WeightedCollectionValue<T>> weightedKey(final ResourceKey resourceKey, final TypeToken<T> elementType) {
        return Key.builder().key(resourceKey).weightedCollectionElementType(elementType).build();
    }

    private Keys() {
    }
}
