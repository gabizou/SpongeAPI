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
package org.spongepowered.api.content.data;

import io.leangen.geantyref.TypeToken;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.spongepowered.api.ResourceKey;
import org.spongepowered.api.block.BlockState;
import org.spongepowered.api.block.BlockType;
import org.spongepowered.api.content.block.entity.Banner;
import org.spongepowered.api.block.entity.BlockEntity;
import org.spongepowered.api.content.block.entity.CommandBlock;
import org.spongepowered.api.content.block.entity.CreakingHeart;
import org.spongepowered.api.content.block.entity.DecoratedPot;
import org.spongepowered.api.content.block.entity.EndGateway;
import org.spongepowered.api.content.block.entity.Jukebox;
import org.spongepowered.api.content.block.entity.Lectern;
import org.spongepowered.api.content.block.entity.MobSpawner;
import org.spongepowered.api.content.block.entity.Piston;
import org.spongepowered.api.content.block.entity.Sign;
import org.spongepowered.api.content.block.entity.StructureBlock;
import org.spongepowered.api.content.block.entity.TrialSpawner;
import org.spongepowered.api.content.block.entity.carrier.Beacon;
import org.spongepowered.api.content.block.entity.carrier.BrewingStand;
import org.spongepowered.api.block.entity.carrier.CarrierBlockEntity;
import org.spongepowered.api.content.block.entity.carrier.Crafter;
import org.spongepowered.api.content.block.entity.carrier.Hopper;
import org.spongepowered.api.content.block.entity.carrier.furnace.FurnaceBlockEntity;
import org.spongepowered.api.content.data.meta.BannerPatternLayer;
import org.spongepowered.api.content.data.type.ArmorMaterial;
import org.spongepowered.api.content.data.type.ArtType;
import org.spongepowered.api.content.data.type.AttachmentSurface;
import org.spongepowered.api.content.data.type.AxolotlVariant;
import org.spongepowered.api.data.type.BodyPart;
import org.spongepowered.api.content.data.type.CatType;
import org.spongepowered.api.content.data.type.ChestAttachmentType;
import org.spongepowered.api.content.data.type.ChickenVariant;
import org.spongepowered.api.content.data.type.ComparatorMode;
import org.spongepowered.api.content.data.type.CopperOxidation;
import org.spongepowered.api.content.data.type.CowVariant;
import org.spongepowered.api.content.data.type.DoorHinge;
import org.spongepowered.api.content.data.type.DripstoneSegment;
import org.spongepowered.api.content.data.type.DyeColor;
import org.spongepowered.api.content.data.type.FoxType;
import org.spongepowered.api.content.data.type.FrogType;
import org.spongepowered.api.data.type.HandPreference;
import org.spongepowered.api.content.data.type.HorseColor;
import org.spongepowered.api.content.data.type.HorseStyle;
import org.spongepowered.api.content.data.type.InstrumentType;
import org.spongepowered.api.content.data.type.ItemAction;
import org.spongepowered.api.content.data.type.ItemTier;
import org.spongepowered.api.content.data.type.LlamaType;
import org.spongepowered.api.content.data.type.MatterType;
import org.spongepowered.api.content.data.type.MooshroomType;
import org.spongepowered.api.content.data.type.NotePitch;
import org.spongepowered.api.content.data.type.PandaGene;
import org.spongepowered.api.content.data.type.ParrotType;
import org.spongepowered.api.content.data.type.PhantomPhase;
import org.spongepowered.api.content.data.type.PickupRule;
import org.spongepowered.api.content.data.type.PigType;
import org.spongepowered.api.content.data.type.PistonType;
import org.spongepowered.api.content.data.type.PortionType;
import org.spongepowered.api.content.data.type.ProfessionType;
import org.spongepowered.api.content.data.type.PushReaction;
import org.spongepowered.api.content.data.type.RabbitType;
import org.spongepowered.api.content.data.type.RailDirection;
import org.spongepowered.api.content.data.type.SalmonSize;
import org.spongepowered.api.content.data.type.SculkSensorState;
import org.spongepowered.api.content.data.type.ShieldDamageReduction;
import org.spongepowered.api.content.data.type.ShieldItemDamageFunction;
import org.spongepowered.api.data.type.SkinPart;
import org.spongepowered.api.content.data.type.SlabPortion;
import org.spongepowered.api.content.data.type.SpellType;
import org.spongepowered.api.content.data.type.StairShape;
import org.spongepowered.api.content.data.type.StructureMode;
import org.spongepowered.api.content.data.type.Tilt;
import org.spongepowered.api.content.data.type.ToolRule;
import org.spongepowered.api.content.data.type.TropicalFishShape;
import org.spongepowered.api.content.data.type.VillagerType;
import org.spongepowered.api.content.data.type.WallConnectionState;
import org.spongepowered.api.content.data.type.WireAttachmentType;
import org.spongepowered.api.content.data.type.WolfSoundVariant;
import org.spongepowered.api.content.data.type.WolfVariant;
import org.spongepowered.api.data.value.ListValue;
import org.spongepowered.api.data.value.MapValue;
import org.spongepowered.api.data.value.SetValue;
import org.spongepowered.api.data.value.Value;
import org.spongepowered.api.data.value.ValueContainer;
import org.spongepowered.api.data.value.WeightedCollectionValue;
import org.spongepowered.api.effect.VanishState;
import org.spongepowered.api.content.effect.particle.ParticleEffect;
import org.spongepowered.api.content.effect.particle.ParticleOption;
import org.spongepowered.api.content.effect.particle.ParticleType;
import org.spongepowered.api.content.effect.potion.PotionEffect;
import org.spongepowered.api.content.effect.potion.PotionEffectType;
import org.spongepowered.api.content.effect.sound.SoundType;
import org.spongepowered.api.content.effect.sound.music.MusicDisc;
import org.spongepowered.api.content.entity.Ageable;
import org.spongepowered.api.content.entity.Angerable;
import org.spongepowered.api.content.entity.AreaEffectCloud;
import org.spongepowered.api.entity.Entity;
import org.spongepowered.api.entity.EntityArchetype;
import org.spongepowered.api.entity.EntityCategory;
import org.spongepowered.api.entity.EntityType;
import org.spongepowered.api.content.entity.ExperienceOrb;
import org.spongepowered.api.content.entity.FallingBlock;
import org.spongepowered.api.entity.Item;
import org.spongepowered.api.content.entity.Ownable;
import org.spongepowered.api.content.entity.ai.goal.GoalExecutorTypes;
import org.spongepowered.api.content.entity.attribute.ItemAttribute;
import org.spongepowered.api.content.entity.display.BillboardType;
import org.spongepowered.api.content.entity.display.DisplayEntity;
import org.spongepowered.api.content.entity.display.ItemDisplayType;
import org.spongepowered.api.content.entity.display.TextAlignment;
import org.spongepowered.api.content.entity.display.TextDisplay;
import org.spongepowered.api.content.entity.explosive.EndCrystal;
import org.spongepowered.api.content.entity.explosive.Explosive;
import org.spongepowered.api.content.entity.explosive.fused.FusedExplosive;
import org.spongepowered.api.content.entity.explosive.fused.PrimedTNT;
import org.spongepowered.api.content.entity.hanging.Hanging;
import org.spongepowered.api.content.entity.hanging.ItemFrame;
import org.spongepowered.api.content.entity.hanging.LeashKnot;
import org.spongepowered.api.content.entity.hanging.Painting;
import org.spongepowered.api.entity.living.Agent;
import org.spongepowered.api.content.entity.living.ArmorStand;
import org.spongepowered.api.content.entity.living.Bat;
import org.spongepowered.api.entity.living.Humanoid;
import org.spongepowered.api.entity.living.Living;
import org.spongepowered.api.content.entity.living.animal.Animal;
import org.spongepowered.api.content.entity.living.animal.Axolotl;
import org.spongepowered.api.content.entity.living.animal.Cat;
import org.spongepowered.api.content.entity.living.animal.Chicken;
import org.spongepowered.api.content.entity.living.animal.Fox;
import org.spongepowered.api.content.entity.living.animal.Ocelot;
import org.spongepowered.api.content.entity.living.animal.Panda;
import org.spongepowered.api.content.entity.living.animal.Parrot;
import org.spongepowered.api.content.entity.living.animal.Pig;
import org.spongepowered.api.content.entity.living.animal.PolarBear;
import org.spongepowered.api.content.entity.living.animal.Rabbit;
import org.spongepowered.api.content.entity.living.animal.Sheep;
import org.spongepowered.api.content.entity.living.animal.TameableAnimal;
import org.spongepowered.api.content.entity.living.animal.Turtle;
import org.spongepowered.api.content.entity.living.animal.Wolf;
import org.spongepowered.api.content.entity.living.animal.cow.Cow;
import org.spongepowered.api.content.entity.living.animal.cow.Mooshroom;
import org.spongepowered.api.content.entity.living.animal.frog.Frog;
import org.spongepowered.api.content.entity.living.animal.horse.Horse;
import org.spongepowered.api.content.entity.living.animal.horse.PackHorse;
import org.spongepowered.api.content.entity.living.animal.horse.llama.Llama;
import org.spongepowered.api.content.entity.living.animal.horse.llama.TraderLlama;
import org.spongepowered.api.content.entity.living.aquatic.Dolphin;
import org.spongepowered.api.content.entity.living.aquatic.fish.Pufferfish;
import org.spongepowered.api.content.entity.living.aquatic.fish.school.Salmon;
import org.spongepowered.api.content.entity.living.aquatic.fish.school.TropicalFish;
import org.spongepowered.api.content.entity.living.golem.CopperGolem;
import org.spongepowered.api.content.entity.living.golem.IronGolem;
import org.spongepowered.api.content.entity.living.golem.Shulker;
import org.spongepowered.api.content.entity.living.monster.Blaze;
import org.spongepowered.api.content.entity.living.monster.Creaking;
import org.spongepowered.api.content.entity.living.monster.Creeper;
import org.spongepowered.api.content.entity.living.monster.Enderman;
import org.spongepowered.api.content.entity.living.monster.Endermite;
import org.spongepowered.api.content.entity.living.monster.Patroller;
import org.spongepowered.api.content.entity.living.monster.Phantom;
import org.spongepowered.api.content.entity.living.monster.Vex;
import org.spongepowered.api.content.entity.living.monster.boss.Boss;
import org.spongepowered.api.content.entity.living.monster.boss.Wither;
import org.spongepowered.api.content.entity.living.monster.boss.dragon.EnderDragon;
import org.spongepowered.api.content.entity.living.monster.guardian.Guardian;
import org.spongepowered.api.content.entity.living.monster.piglin.Piglin;
import org.spongepowered.api.content.entity.living.monster.raider.Raider;
import org.spongepowered.api.content.entity.living.monster.raider.Ravager;
import org.spongepowered.api.content.entity.living.monster.raider.illager.Pillager;
import org.spongepowered.api.content.entity.living.monster.raider.illager.Vindicator;
import org.spongepowered.api.content.entity.living.monster.raider.illager.spellcaster.Evoker;
import org.spongepowered.api.content.entity.living.monster.raider.illager.spellcaster.Spellcaster;
import org.spongepowered.api.content.entity.living.monster.spider.Spider;
import org.spongepowered.api.content.entity.living.monster.zombie.ZombieVillager;
import org.spongepowered.api.content.entity.living.monster.zombie.ZombifiedPiglin;
import org.spongepowered.api.entity.living.player.CooldownTracker;
import org.spongepowered.api.entity.living.player.Player;
import org.spongepowered.api.entity.living.player.User;
import org.spongepowered.api.content.entity.living.player.chat.ChatVisibility;
import org.spongepowered.api.content.entity.living.player.gamemode.GameMode;
import org.spongepowered.api.entity.living.player.server.ServerPlayer;
import org.spongepowered.api.content.entity.living.slime.Slime;
import org.spongepowered.api.content.entity.living.trader.Villager;
import org.spongepowered.api.content.entity.projectile.AcceleratingProjectile;
import org.spongepowered.api.content.entity.projectile.EyeOfEnder;
import org.spongepowered.api.content.entity.projectile.FishingBobber;
import org.spongepowered.api.content.entity.projectile.IgnitingProjectile;
import org.spongepowered.api.content.entity.projectile.Potion;
import org.spongepowered.api.entity.projectile.Projectile;
import org.spongepowered.api.content.entity.projectile.ShulkerBullet;
import org.spongepowered.api.content.entity.projectile.arrow.Arrow;
import org.spongepowered.api.content.entity.projectile.arrow.ArrowLike;
import org.spongepowered.api.content.entity.projectile.explosive.FireworkRocket;
import org.spongepowered.api.content.entity.projectile.explosive.WitherSkull;
import org.spongepowered.api.content.entity.vehicle.Boat;
import org.spongepowered.api.content.entity.vehicle.minecart.BlockOccupiedMinecart;
import org.spongepowered.api.content.entity.vehicle.minecart.CommandBlockMinecart;
import org.spongepowered.api.content.entity.vehicle.minecart.FurnaceMinecart;
import org.spongepowered.api.content.entity.vehicle.minecart.Minecart;
import org.spongepowered.api.content.entity.vehicle.minecart.MinecartLike;
import org.spongepowered.api.content.entity.weather.LightningBolt;
import org.spongepowered.api.content.event.cause.entity.damage.DamageType;
import org.spongepowered.api.content.event.cause.entity.damage.source.DamageSource;
import org.spongepowered.api.fluid.FluidStackSnapshot;
import org.spongepowered.api.content.item.FireworkEffect;
import org.spongepowered.api.content.item.FireworkShape;
import org.spongepowered.api.content.item.ItemRarity;
import org.spongepowered.api.item.ItemType;
import org.spongepowered.api.content.item.enchantment.Enchantment;
import org.spongepowered.api.item.inventory.Inventory;
import org.spongepowered.api.item.inventory.ItemStack;
import org.spongepowered.api.item.inventory.ItemStackLike;
import org.spongepowered.api.item.inventory.ItemStackSnapshot;
import org.spongepowered.api.item.inventory.Slot;
import org.spongepowered.api.item.inventory.equipment.EquipmentType;
import org.spongepowered.api.content.item.inventory.slot.EquipmentSlot;
import org.spongepowered.api.item.inventory.type.GridInventory;
import org.spongepowered.api.content.item.merchant.Merchant;
import org.spongepowered.api.content.item.merchant.TradeOffer;
import org.spongepowered.api.content.item.potion.PotionType;
import org.spongepowered.api.content.item.recipe.smithing.ArmorTrim;
import org.spongepowered.api.content.map.MapCanvas;
import org.spongepowered.api.content.map.MapInfo;
import org.spongepowered.api.content.map.decoration.MapDecoration;
import org.spongepowered.api.profile.GameProfile;
import org.spongepowered.api.profile.property.ProfileProperty;
import org.spongepowered.api.projectile.source.ProjectileSource;
import org.spongepowered.api.content.raid.Raid;
import org.spongepowered.api.content.raid.RaidWave;
import org.spongepowered.api.registry.DefaultedRegistryType;
import org.spongepowered.api.content.statistic.Statistic;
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
import org.spongepowered.api.content.world.WorldTypeEffect;
import org.spongepowered.api.world.biome.Biome;
import org.spongepowered.api.content.world.biome.ambient.ParticleConfig;
import org.spongepowered.api.content.world.biome.ambient.SoundConfig;
import org.spongepowered.api.content.world.biome.climate.GrassColorModifier;
import org.spongepowered.api.content.world.biome.climate.Precipitation;
import org.spongepowered.api.content.world.biome.climate.TemperatureModifier;
import org.spongepowered.api.content.world.biome.spawner.NaturalSpawnCost;
import org.spongepowered.api.content.world.biome.spawner.NaturalSpawner;
import org.spongepowered.api.content.world.border.WorldBorder;
import org.spongepowered.api.content.world.difficulty.Difficulty;
import org.spongepowered.api.content.world.explosion.Explosion;
import org.spongepowered.api.world.generation.ChunkGenerator;
import org.spongepowered.api.content.world.generation.carver.Carver;
import org.spongepowered.api.world.generation.config.WorldGenerationConfig;
import org.spongepowered.api.content.world.generation.feature.DecorationStep;
import org.spongepowered.api.content.world.generation.feature.PlacedFeature;
import org.spongepowered.api.content.world.portal.Portal;
import org.spongepowered.api.content.world.portal.PortalLogic;
import org.spongepowered.api.world.server.ServerLocation;
import org.spongepowered.api.world.server.ServerWorld;
import org.spongepowered.api.world.server.WorldArchetype;
import org.spongepowered.api.world.server.WorldArchetypeType;
import org.spongepowered.api.world.server.storage.ServerWorldProperties;
import org.spongepowered.api.world.storage.WorldProperties;
import org.spongepowered.api.content.world.weather.Weather;
import org.spongepowered.api.content.world.weather.WeatherType;
import org.spongepowered.api.content.world.weather.WeatherTypes;
import org.spongepowered.math.matrix.Matrix4d;
import org.spongepowered.math.vector.Vector2i;
import org.spongepowered.math.vector.Vector3d;
import org.spongepowered.math.vector.Vector3i;
import org.spongepowered.plugin.PluginContainer;
import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.spongepowered.api.data.DataManipulator;
import org.spongepowered.api.data.Key;
import org.spongepowered.api.data.Keys;

/**
 * Content-specific entries split out of {@code Keys}: their value types live in the
 * content layer, so core cannot reference them.
 */
public final class ContentKeys {

    // @formatter:off

    /**
     * The acceleration of a {@link AcceleratingProjectile}.
     */
    public static final Key<Value<Double>> ACCELERATION = ContentKeys.key(ResourceKey.sponge("acceleration"), Double.class);

    /**
     * The modifier to {@link Keys#VELOCITY} of a {@link Minecart} while airborne.
     */
    public static final Key<Value<Vector3d>> AIRBORNE_VELOCITY_MODIFIER = ContentKeys.key(ResourceKey.sponge("airborne_velocity_modifier"), Vector3d.class);

    /**
     * The set of {@link EntityType} allowed to equip an {@link ItemStack}.
     */
    public static final Key<SetValue<EntityType<?>>> ALLOWED_ENTITIES = ContentKeys.setKey(ResourceKey.sponge("allowed_entities"), new TypeToken<>() {});

    /**
     * The additional ambient sound settings in a {@link Biome}
     * Readonly
     */
    public static final Key<Value<SoundConfig.Additional>> AMBIENT_ADDITIONAL_SOUND = ContentKeys.key(ResourceKey.sponge("ambient_additional_sound"), SoundConfig.Additional.class);

    /**
     * The ambient lightning of a {@link WorldType}.
     * <p>Affects ambient light effects in a {@link ServerWorld} of that type.</p>
     * <p>In Vanilla, the value will be between {@code 0.0} and {@code 1.0}</p>
     * Readonly
     */
    public static final Key<Value<Float>> AMBIENT_LIGHTING = ContentKeys.key(ResourceKey.sponge("ambient_lighting"), Float.class);

    /**
     * The ambient mood settings in a {@link Biome}
     * Readonly
     */
    public static final Key<Value<SoundConfig.Mood>> AMBIENT_MOOD = ContentKeys.key(ResourceKey.sponge("ambient_mood"), SoundConfig.Mood.class);

    /**
     * The ambient particle settings in a {@link Biome}
     * Readonly
     */
    public static final Key<Value<ParticleConfig>> AMBIENT_PARTICLE = ContentKeys.key(ResourceKey.sponge("ambient_particle"), ParticleConfig.class);

    /**
     * The ambient sound in a {@link Biome}
     * Readonly
     */
    public static final Key<Value<SoundType>> AMBIENT_SOUND = ContentKeys.key(ResourceKey.sponge("ambient_sound"), SoundType.class);

    /**
     * The anger level of a {@link Angerable}.
     *
     * <p>Unlike {@link ContentKeys#IS_ANGRY}, the aggressiveness represented by this key may
     * fade over time and the entity will become peaceful again once its anger
     * reaches its minimum.</p>
     */
    public static final Key<Value<Long>> ANGER_LEVEL = ContentKeys.key(ResourceKey.sponge("anger_level"), Long.class);

    /**
     * The set of {@link PotionEffect}s applied on use of an {@link ItemStack}.
     */
    public static final Key<WeightedCollectionValue<PotionEffect>> APPLICABLE_POTION_EFFECTS = ContentKeys.weightedKey(ResourceKey.sponge("applicable_potion_effects"), PotionEffect.class);

    /**
     * The enchantments applied to an {@link ItemStack}.
     *
     * <p>This data is usually applicable to all types of armor, weapons and
     * tools. Enchantments that are only stored on an item stack in order to
     * be transferred to another item (like on
     * {@code ItemTypes#ENCHANTED_BOOK}s) use the {@link #STORED_ENCHANTMENTS}
     * key instead.)</p>
     */
    public static final Key<ListValue<Enchantment>> APPLIED_ENCHANTMENTS = ContentKeys.listKey(ResourceKey.sponge("applied_enchantments"), Enchantment.class);

    /**
     * The {@link ArmorMaterial} of an armor {@link ItemStack}.
     * Readonly
     */
    public static final Key<Value<ArmorMaterial>> ARMOR_MATERIAL = ContentKeys.key(ResourceKey.sponge("armor_material"), ArmorMaterial.class);

    /**
     * The {@link ArmorTrim} of an armor {@link ItemStackLike ItemStack}. Can be modified.
     */
    public static final Key<Value<ArmorTrim>> ARMOR_TRIM = ContentKeys.key(ResourceKey.sponge("armor_trim"), ArmorTrim.class);

    /**
     * The type of {@link ArtType} shown by {@link Painting}s.
     */
    public static final Key<Value<ArtType>> ART_TYPE = ContentKeys.key(ResourceKey.sponge("art_type"), ArtType.class);

    /**
     * The attachment {@link AttachmentSurface} of a button or lever {@link BlockState}
     */
    public static final Key<Value<AttachmentSurface>> ATTACHMENT_SURFACE = ContentKeys.key(ResourceKey.sponge("attachment_surface"), AttachmentSurface.class);

    /**
     * The damage dealt by an {@link ArrowLike} on impact.
     */
    public static final Key<Value<Double>> ATTACK_DAMAGE = ContentKeys.key(ResourceKey.sponge("attack_damage"), Double.class);

    /**
     * The time of a {@link Ravager} is considered attacking.
     */
    public static final Key<Value<Ticks>> ATTACK_TIME = ContentKeys.key(ResourceKey.sponge("attack_time"), Ticks.class);

    /**
     * The author of a {@code ItemTypes#WRITTEN_BOOK} {@link ItemStack}.
     */
    public static final Key<Value<Component>> AUTHOR = ContentKeys.key(ResourceKey.sponge("author"), Component.class);

    /**
     * The attack damage of the auto spin attack a {@link Living} is doing.
     * @see #IS_AUTO_SPIN_ATTACK
     */
    public static final Key<Value<Double>> AUTO_SPIN_ATTACK_DAMAGE = ContentKeys.key(ResourceKey.sponge("auto_spin_attack_damage"), Double.class);

    /**
     * Remaining ticks of the auto spin attack a {@link Living} is doing.
     * @see #IS_AUTO_SPIN_ATTACK
     */
    public static final Key<Value<Ticks>> AUTO_SPIN_ATTACK_TICKS = ContentKeys.key(ResourceKey.sponge("auto_spin_attack_ticks"), Ticks.class);

    /**
     * The ItemStack of the auto spin attack a {@link Living} is doing.
     * @see #IS_AUTO_SPIN_ATTACK
     */
    public static final Key<Value<ItemStackSnapshot>> AUTO_SPIN_ATTACK_WEAPON = ContentKeys.key(ResourceKey.sponge("auto_spin_attack_weapon"), ItemStackSnapshot.class);

    /**
     * The {@link Axis} direction of a {@link BlockState}.
     */
    public static final Key<Value<Axis>> AXIS = ContentKeys.key(ResourceKey.sponge("axis"), Axis.class);

    /**
     * The {@link AxolotlVariant} of an {@link Axolotl}.
     */
    public static final Key<Value<AxolotlVariant>> AXOLOTL_VARIANT = ContentKeys.key(ResourceKey.sponge("axolotl_variant"), AxolotlVariant.class);

    /**
     * The ticks until a {@link Ageable} turns into an adult.
     */
    public static final Key<Value<Ticks>> BABY_TICKS = ContentKeys.key(ResourceKey.sponge("baby_ticks"), Ticks.class);

    /**
     * The background music settings in a {@link Biome}
     * Readonly
     */
    public static final Key<Value<SoundConfig.BackgroundMusic>> BACKGROUND_MUSIC = ContentKeys.key(ResourceKey.sponge("background_music"), SoundConfig.BackgroundMusic.class);

    /**
     * The {@link BannerPatternLayer}s of a {@link Banner}.
     */
    public static final Key<ListValue<BannerPatternLayer>> BANNER_PATTERN_LAYERS = ContentKeys.listKey(ResourceKey.sponge("banner_pattern_layers"), BannerPatternLayer.class);

    /**
     * The target entity of a {@link Guardian} beam.
     */
    public static final Key<Value<Living>> BEAM_TARGET_ENTITY = ContentKeys.key(ResourceKey.sponge("beam_target_entity"), Living.class);

    /**
     * Whether a {@link WorldType} allows using beds.
     * <p>When bed usage is not allowed beds will instead explode in a {@link ServerWorld world} of that type.</p>
     * <p>Also see {@link #RESPAWN_ANCHOR_USABLE}</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> BEDS_USABLE = ContentKeys.key(ResourceKey.sponge("beds_usable"), Boolean.class);

    /**
     * The {@link BillboardType} of a {@link DisplayEntity}.
     */
    public static final Key<Value<BillboardType>> BILLBOARD_TYPE = ContentKeys.key(ResourceKey.sponge("billboard_type"), BillboardType.class);

    /**
     * The default temperature of a {@link Biome} or the biome at a specific {@link ServerLocation}.
     * For the exact block temperature see {@link #BLOCK_TEMPERATURE}.
     * Readonly
     */
    public static final Key<Value<Double>> BIOME_TEMPERATURE = ContentKeys.key(ResourceKey.sponge("biome_temperature"), Double.class);

    /**
     * The blast resistance of a {@link BlockState}.
     * Readonly
     */
    public static final Key<Value<Double>> BLAST_RESISTANCE = ContentKeys.key(ResourceKey.sponge("blast_resistance"), Double.class);

    /**
     * The temperature at a specific {@link ServerLocation}.
     * For the default biome temperature see {@link #BIOME_TEMPERATURE}.
     * Readonly
     */
    public static final Key<Value<Double>> BLOCK_TEMPERATURE = ContentKeys.key(ResourceKey.sponge("block_temperature"), Double.class);

    /**
     * The {@link BossBar} displayed to the client by a {@link Boss}.
     * TODO Readonly but mutable?
     */
    public static final Key<Value<BossBar>> BOSS_BAR = ContentKeys.key(ResourceKey.sponge("boss_bar"), BossBar.class);

    /**
     * The {@link BlockType}s able to be broken by an {@link ItemStack}.
     */
    public static final Key<SetValue<BlockType>> BREAKABLE_BLOCK_TYPES = ContentKeys.setKey(ResourceKey.sponge("breakable_block_types"), BlockType.class);

    /**
     * The current breeder of an {@link Animal}, usually a {@link Player}s UUID.
     */
    public static final Key<Value<UUID>> BREEDER = ContentKeys.key(ResourceKey.sponge("breeder"), UUID.class);

    /**
     * The ticks until an {@link Animal} can breed again. Also see {@link #CAN_BREED}.
     */
    public static final Key<Value<Ticks>> BREEDING_COOLDOWN = ContentKeys.key(ResourceKey.sponge("breeding_cooldown"), Ticks.class);

    /**
     * Whether a {@link BlockState} can be lit on fire by things like spreading lava,
     * or sometimes a {@link ServerLocation} to be directionally specific.
     */
    public static final Key<Value<Boolean>> BURNABLE = ContentKeys.key(ResourceKey.sponge("burnable"), Boolean.class);

    /**
     * The burntime of an {@link ItemStack} fuel in a furnace.
     * See {@link #FUEL} for the time
     * Readonly
     */
    public static final Key<Value<Integer>> BURN_TIME = ContentKeys.key(ResourceKey.sponge("burn_time"), Integer.class);

    /**
     * The {@link DamageType} tag that bypasses a shield-like {@link ItemStack}.
     */
    public static final Key<Value<Tag<DamageType>>> BYPASS_DAMAGE_TAG = ContentKeys.key(ResourceKey.sponge("bypass_damage_tag"), new TypeToken<>() {});

    /**
     * The {@link ResourceKey} overlay rendered when {@link ItemStack} equipped on head.
     */
    public static final Key<Value<ResourceKey>> CAMERA_OVERLAY = ContentKeys.key(ResourceKey.sponge("camera_overlay"), ResourceKey.class);

    /**
     * The number of candles within a candle block.
     */
    public static final Key<Value<Integer>> CANDLES = ContentKeys.key(ResourceKey.sponge("candles"), Integer.class);

    /**
     * Whether an {@link ItemStack} can always be eaten.
     */
    public static final Key<Value<Boolean>> CAN_ALWAYS_EAT = ContentKeys.key(ResourceKey.sponge("can_always_eat"), Boolean.class);

    /**
     * Whether an equipped {@link ItemStack} can be removed using shears.
     */
    public static final Key<Value<Boolean>> CAN_BE_SHEARED = ContentKeys.key(ResourceKey.sponge("can_be_sheared"), Boolean.class);

    /**
     * Whether an {@link Animal} can breed.
     * In Vanilla, animals can breed if their {@link ContentKeys#BREEDING_COOLDOWN} is equal to 0.
     */
    public static final Key<Value<Boolean>> CAN_BREED = ContentKeys.key(ResourceKey.sponge("can_breed"), Boolean.class);

    /**
     * Whether a {@link FallingBlock} can drop as an item.
     */
    public static final Key<Value<Boolean>> CAN_DROP_AS_ITEM = ContentKeys.key(ResourceKey.sponge("can_drop_as_item"), Boolean.class);

    /**
     * The set of harvestable {@link BlockType}s with an {@link ItemStack}.
     * See {@link #TOOL_RULES} for the rules resulting in this set.
     * Readonly
     */
    public static final Key<SetValue<BlockType>> CAN_HARVEST = ContentKeys.setKey(ResourceKey.sponge("can_harvest"), BlockType.class);

    /**
     * Whether a {@link FallingBlock} will damage an {@link Entity} it lands on.
     */
    public static final Key<Value<Boolean>> CAN_HURT_ENTITIES = ContentKeys.key(ResourceKey.sponge("can_hurt_entities"), Boolean.class);

    /**
     * Whether a {@link Raider} can join a raid.
     */
    public static final Key<Value<Boolean>> CAN_JOIN_RAID = ContentKeys.key(ResourceKey.sponge("can_join_raid"), Boolean.class);

    /**
     * Whether a {@link Boat} can move on land.
     */
    public static final Key<Value<Boolean>> CAN_MOVE_ON_LAND = ContentKeys.key(ResourceKey.sponge("can_move_on_land"), Boolean.class);

    /**
     * Whether a {@link Living} can pick up loot.
     */
    public static final Key<Value<Boolean>> CAN_PICK_UP_LOOT = ContentKeys.key(ResourceKey.sponge("can_pick_up_loot"), Boolean.class);

    /**
     * Whether a {@link FallingBlock} will place itself upon landing.
     */
    public static final Key<Value<Boolean>> CAN_PLACE_AS_BLOCK = ContentKeys.key(ResourceKey.sponge("can_place_as_block"), Boolean.class);

    /**
     * The carvers of a {@link Biome} used during world generation.
     * Readonly
     */
    public static final Key<ListValue<Carver>> CARVERS = ContentKeys.listKey(ResourceKey.sponge("carvers"), Carver.class);

    /**
     * The current casting time of a {@link Spellcaster}.
     */
    public static final Key<Value<Integer>> CASTING_TIME = ContentKeys.key(ResourceKey.sponge("casting_time"), Integer.class);

    /**
     * The type of a {@link Cat}.
     */
    public static final Key<Value<CatType>> CAT_TYPE = ContentKeys.key(ResourceKey.sponge("cat_type"), CatType.class);

    /**
     * The projectiles stored in an {@code ItemTypes#CROSSBOW}.
     */
    public static final Key<ListValue<ItemStackSnapshot>> CHARGED_PROJECTILES = ContentKeys.listKey(ResourceKey.sponge("charged_projectiles"), ItemStackSnapshot.class);

    /**
     * The types of chat a {@link ServerPlayer} can see.
     */
    public static final Key<Value<ChatVisibility>> CHAT_VISIBILITY = ContentKeys.key(ResourceKey.sponge("chat_visibility"), ChatVisibility.class);

    /**
     * The attachment of a {@code BlockTypes#CHEST} or {@code BlockTypes#TRAPPED_CHEST} {@link BlockState}.
     */
    public static final Key<Value<ChestAttachmentType>> CHEST_ATTACHMENT_TYPE = ContentKeys.key(ResourceKey.sponge("chest_attachment_type"), ChestAttachmentType.class);

    /**
     * The {@link ChickenVariant} of a {@link Chicken}.
     */
    public static final Key<Value<ChickenVariant>> CHICKEN_VARIANT = ContentKeys.key(ResourceKey.sponge("chicken_variant"), ChickenVariant.class);

    /**
     * A command stored in a {@link CommandBlock} or {@link CommandBlockMinecart}.
     */
    public static final Key<Value<String>> COMMAND = ContentKeys.key(ResourceKey.sponge("command"), String.class);

    /**
     * Whether commands can be run in a world of a {@link World} or {@link ServerWorldProperties}
     * Readonly
     */
    public static final Key<Value<Boolean>> COMMANDS = ContentKeys.key(ResourceKey.sponge("commands"), Boolean.class);

    /**
     * The {@link ComparatorMode} of a {@code BlockTypes#COMPARATOR} {@link BlockState}.
     */
    public static final Key<Value<ComparatorMode>> COMPARATOR_MODE = ContentKeys.key(ResourceKey.sponge("comparator_mode"), ComparatorMode.class);

    /**
     * The connected directions of a {@link BlockState}.
     * <p>
     *     e.g. {@code BlockTypes#GLASS_PANE}, {@code BlockTypes#IRON_BARS}, {@code BlockTypes#CHEST},
     * </p>
     */
    public static final Key<SetValue<Direction>> CONNECTED_DIRECTIONS = ContentKeys.setKey(ResourceKey.sponge("connected_directions"), Direction.class);

    /**
     * The {@link ItemAction}s an {@link ItemStack} will apply when consumed.
     */
    public static final Key<ListValue<ItemAction>> CONSUME_ACTIONS = ContentKeys.listKey(ResourceKey.sponge("consume_effects"), ItemAction.class);

    /**
     * The container {@link ItemType} of an {@link ItemStack}.
     * e.g. {@code ItemTypes#BUCKET} for a {@code ItemTypes#WATER_BUCKET} stack.
     * Readonly
     */
    public static final Key<Value<ItemType>> CONTAINER_ITEM = ContentKeys.key(ResourceKey.sponge("container_item"), ItemType.class);

    /**
     * The amount of ticks a {@link Hopper} has to wait before transferring the next item. (in Vanilla this is 8 ticks)
     * or
     * The amount of ticks a {@link EndGateway} has to wait for the next teleportation.
     * or
     * The amount of ticks a {@link Crafter} has to wait for the next craft.
     * or
     * The amount of ticks an {@link ItemStack} has to wait before being used again, primarily in conjunction
     * with {@link #COOLDOWN_GROUP} in a joined {@link ValueContainer} to be offered as a custom cooldown. Using
     * a {@link DataManipulator#mutableOf( Iterable)} to set this value using {@link Value#mutableOf( Key, Object)}
     * to join together a group is ideal.
     */
    public static final Key<Value<Ticks>> COOLDOWN = ContentKeys.key(ResourceKey.sponge("cooldown"), Ticks.class);

    /**
     * The {@link ResourceKey group} of an {@link ItemStackLike ItemStack} that would apply a
     * cooldown to the item when used. Note that this affects the {@link CooldownTracker} when
     * a {@link Player} uses the item. Can be used in tandem with the {@link #COOLDOWN} key
     * to apply a cooldown to said group. A group will differentiate a cooldown from the default
     * {@link ItemStackLike ItemStack} cooldown based on the
     * {@link ItemType#key(DefaultedRegistryType) ResourceKey}.
     */
    public static final Key<Value<ResourceKey>> COOLDOWN_GROUP = ContentKeys.key(ResourceKey.sponge("cooldown_group"), ResourceKey.class);

    /**
     * The coordinate scale of a {@link WorldType} applied to the coordinates of a {@link ServerPlayer player}
     * when traveling in between {@link ServerWorld worlds}.
     * <p>
     * Best seen when transferring that player from one world to another (as the player's
     * coordinates will adjust to the scale of the destination world's).
     * </p>
     * Readonly
     */
    public static final Key<Value<Double>> COORDINATE_MULTIPLIER = ContentKeys.key(ResourceKey.sponge("coordinate_multiplier"), Double.class);

    /**
     * The {@link CopperOxidation} state of a {@link BlockState block}
     * (given that it applies to the {@code BlockTypeTags#COPPER} tag) or
     * a {@link CopperGolem}
     */
    public static final Key<Value<CopperOxidation>> COPPER_OXIDATION = ContentKeys.key(ResourceKey.sponge("copper_oxidation"), CopperOxidation.class);

    /**
     * The {@link CowVariant} of a {@link Cow}.
     */
    public static final Key<Value<CowVariant>> COW_VARIANT = ContentKeys.key(ResourceKey.sponge("cow_variant"), CowVariant.class);

    /**
     * The coordinates of where a {@link Creaking} has
     * it's bonded {@link CreakingHeart home} set to. Can be
     * overridden.
     *
     * When a {@link Creaking} is spawned, it can
     * be considered linked to a heart or not.
     */
    public static final Key<Value<Vector3i>> CREAKING_HOME_POSITION = ContentKeys.key(ResourceKey.sponge("creaking_home_position"), Vector3i.class);

    /**
     * Marks whether a {@link Creaking} is considered transient. When transient, it may be
     * invulnerable to most all {@link DamageSource}s. Note that this is not mutable.
     */
    public static final Key<Value<Boolean>> CREAKING_IS_LINKED = ContentKeys.key(ResourceKey.sponge("creaking_transient"), Boolean.class);

    /**
     * Overrides whether a {@link WorldType} allows the {@link EnderDragon dragon} fight mechanic to spawn.
     * <p>By default, the dragon only spawns in the {@link DefaultWorldKeys#THE_END} world with {@code WorldTypes#THE_END} world type.</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> CREATE_DRAGON_FIGHT = ContentKeys.key(ResourceKey.sponge("create_dragon_fight"), Boolean.class);

    /**
     * The current {@link SpellType} a {@link Spellcaster} is casting.
     */
    public static final Key<Value<SpellType>> CURRENT_SPELL = ContentKeys.key(ResourceKey.sponge("current_spell"), SpellType.class);

    /**
     * The currently trading customer with this {@link Merchant}.
     */
    public static final Key<Value<Player>> CUSTOMER = ContentKeys.key(ResourceKey.sponge("customer"), Player.class);

    /**
     * The damage dealt towards entities of a specific {@link EntityType} by a {@link ArrowLike}.
     *
     * <p>Note that in events, the damage defined for the provided
     * {@link EntityType} will take priority over the "default" damage as
     * defined from {@link ArrowLike#attackDamage()}.</p>
     *
     * <p>Types not present in this mapping will be
     * dealt damage to according to {@link #ATTACK_DAMAGE}.</p>
     */
    public static final Key<MapValue<EntityType<?>, Double>> CUSTOM_ATTACK_DAMAGE = ContentKeys.mapKey(ResourceKey.sponge("custom_attack_damage"), new TypeToken<EntityType<?>>() {}, TypeToken.get(Double.class));

    /**
     * List of colors used by items model definitions.
     *
     * @see <a href="https://minecraft.wiki/w/Items_model_definition">Items model definition</a>
     */
    public static final Key<ListValue<Color>> CUSTOM_MODEL_DATA_COLORS = ContentKeys.listKey(ResourceKey.sponge("custom_model_data_colors"), Color.class);

    /**
     * List of booleans used by items model definitions.
     *
     * @see <a href="https://minecraft.wiki/w/Items_model_definition">Items model definition</a>
     */
    public static final Key<ListValue<Boolean>> CUSTOM_MODEL_DATA_FLAGS = ContentKeys.listKey(ResourceKey.sponge("custom_model_data_flags"), Boolean.class);

    /**
     * List of floats used by items model definitions.
     *
     * @see <a href="https://minecraft.wiki/w/Items_model_definition">Items model definition</a>
     */
    public static final Key<ListValue<Float>> CUSTOM_MODEL_DATA_FLOATS = ContentKeys.listKey(ResourceKey.sponge("custom_model_data_floats"), Float.class);

    /**
     * List of strings used by items model definitions.
     *
     * @see <a href="https://minecraft.wiki/w/Items_model_definition">Items model definition</a>
     */
    public static final Key<ListValue<String>> CUSTOM_MODEL_DATA_STRINGS = ContentKeys.listKey(ResourceKey.sponge("custom_model_data_strings"), String.class);

    /**
     * The custom potion effects that are stored on an {@link ItemStack}.
     */
    public static final Key<ListValue<PotionEffect>> CUSTOM_POTION_EFFECTS = ContentKeys.listKey(ResourceKey.sponge("custom_potion_effects"), PotionEffect.class);

    /**
     * The damage absorbed by an armor {@link ItemStack}.
     * Readonly
     */
    public static final Key<Value<Double>> DAMAGE_ABSORPTION = ContentKeys.key(ResourceKey.sponge("damage_absorption"), Double.class);

    /**
     * Whether an equipped {@link ItemStack} is damaged when the wearer is hurt.
     */
    public static final Key<Value<Boolean>> DAMAGE_ON_HURT = ContentKeys.key(ResourceKey.sponge("damage_on_hurt"), Boolean.class);

    /**
     * How much damage a {@link FallingBlock} deals to {@link Living} entities
     * it hits per block fallen.
     *
     * <p>This damage is capped by {@link #MAX_FALL_DAMAGE}.</p>
     */
    public static final Key<Value<Double>> DAMAGE_PER_BLOCK = ContentKeys.key(ResourceKey.sponge("damage_per_block"), Double.class);

    /**
     * The {@link ItemAction}s an {@link ItemStack} will apply on death.
     */
    public static final Key<ListValue<ItemAction>> DEATH_PROTECTION_ACTIONS = ContentKeys.listKey(ResourceKey.sponge("death_protection_effects"), ItemAction.class);

    /**
     * The distance at which a {@link BlockState} will decay.
     * This usually applies to leaves, for example {@code BlockTypes#OAK_LEAVES}.
     */
    public static final Key<Value<Integer>> DECAY_DISTANCE = ContentKeys.key(ResourceKey.sponge("decay_distance"), Integer.class);

    /**
     * The modifier to {@link Keys#VELOCITY} of a {@link Minecart} while derailed.
     */
    public static final Key<Value<Vector3d>> DERAILED_VELOCITY_MODIFIER = ContentKeys.key(ResourceKey.sponge("derailed_velocity_modifier"), Vector3d.class);

    /**
     * The destroy speed of a {@link BlockState}s {@link BlockType}.
     *
     * <p>This value is read-only.</p>
     */
    public static final Key<Value<Double>> DESTROY_SPEED = ContentKeys.key(ResourceKey.sponge("destroy_speed"), Double.class);

    /**
     * The detonator of a {@link PrimedTNT}.
     */
    public static final Key<Value<Living>> DETONATOR = ContentKeys.key(ResourceKey.sponge("detonator"), Living.class);

    /**
     * The amount of {@link Ticks} this {@link ItemStack} disables blocking with a shield-like {@link ItemStack} on a successful attack.
     */
    public static final Key<Value<Ticks>> DISABLE_SHIELD_TICKS = ContentKeys.key(ResourceKey.sponge("disable_shield_ticks"), Ticks.class);

    /**
     * The multiplier applied to the cooldown time during which blocking using this shield-like {@link ItemStack} is disabled.
     * If set to 0, this item can never be disabled by attacks.
     */
    public static final Key<Value<Double>> DISABLE_SHIELD_TICKS_SCALE = ContentKeys.key(ResourceKey.sponge("disable_shield_ticks_scale"), Double.class);

    /**
     * The {@link DoorHinge} of a door {@link BlockState}.
     */
    public static final Key<Value<DoorHinge>> DOOR_HINGE = ContentKeys.key(ResourceKey.sponge("door_hinge"), DoorHinge.class);

    /**
     * Whether exact teleport location should be used with a {@link EndGateway}.
     */
    public static final Key<Value<Boolean>> DO_EXACT_TELEPORT = ContentKeys.key(ResourceKey.sponge("do_exact_teleport"), Boolean.class);

    /**
     * The type of dripstone a certain {@code BlockTypes#DRIPSTONE_BLOCK} represents.
     */
    public static final Key<Value<DripstoneSegment>> DRIPSTONE_SEGMENT = ContentKeys.key(ResourceKey.sponge("dripstone_segment"), DripstoneSegment.class);

    /**
     * The remaining duration (in ticks) of an {@link AreaEffectCloud}.
     */
    public static final Key<Value<Ticks>> DURATION = ContentKeys.key(ResourceKey.sponge("duration"), Ticks.class);

    /**
     * The amount of ticks the duration of an {@link AreaEffectCloud}
     * is increased or reduced when it applies its effect.
     */
    public static final Key<Value<Ticks>> DURATION_ON_USE = ContentKeys.key(ResourceKey.sponge("duration_on_use"), Ticks.class);

    /**
     * The color of a dyeable {@link BlockState}, {@link ItemStack} or entity like {@link Cat}s.
     * or
     * The base {@link DyeColor} of a {@link Banner} or {@link TropicalFish}.
     */
    public static final Key<Value<DyeColor>> DYE_COLOR = ContentKeys.key(ResourceKey.sponge("dye_color"), DyeColor.class);

    /**
     * The time a {@link Panda} has been eating (in ticks) or
     * the time an {@link ItemStack} takes to eat.
     */
    public static final Key<Value<Ticks>> EATING_TIME = ContentKeys.key(ResourceKey.sponge("eating_time"), Ticks.class);

    /**
     * The efficiency of an {@link ItemStack} tool. Affects mining speed of supported materials. {@link #CAN_HARVEST}
     * Removing this from a tool makes it no longer a tool.
     */
    public static final Key<Value<Double>> EFFICIENCY = ContentKeys.key(ResourceKey.sponge("efficiency"), Double.class);

    /**
     * The time (in ticks) until a {@link Chicken} lays an {@code ItemTypes#EGG}.
     *
     * <p>
     *     Vanilla will calculate the egg timer by taking a random value between
     *     0 (inclusive) and 6000 (exclusive) and then add that by another 6000.
     *     This unit ends up being in ticks. Once the chicken lays the egg, this
     *     calculation is ran again.
     * </p>
     */
    public static final Key<Value<Ticks>> EGG_TIME = ContentKeys.key(ResourceKey.sponge("egg_time"), Ticks.class);

    /**
     * Whether the glint effect on an {@link ItemStack} is shown.
     * This overrides the default behaviour when {@link #APPLIED_ENCHANTMENTS} or {@link #STORED_ENCHANTMENTS} are present.
     */
    public static final Key<Value<Boolean>> ENCHANTMENT_GLINT_OVERRIDE = ContentKeys.key(ResourceKey.sponge("enchantment_glint_override"), Boolean.class);

    /**
     * The age (in ticks) of an {@link EndGateway}
     */
    public static final Key<Value<Ticks>> END_GATEWAY_AGE = ContentKeys.key(ResourceKey.sponge("end_gateway_age"), Ticks.class);

    /**
     * The {@link EntityArchetype} to spawn from any spawn egg, such as a
     * {@code ItemTypes#ZOMBIE_SPAWN_EGG} or {@code ItemTypes#CREEPER_SPAWN_EGG}.
     * <p>The {@link #ENTITY_TYPE} is not guaranteed to be the same as the
     * {@link EntityArchetype#type()} returned, but the spawned entity will be
     * based on the {@link EntityArchetype} returned here.
     */
    public static final Key<Value<EntityArchetype>> ENTITY_TO_SPAWN = ContentKeys.key(ResourceKey.sponge("entity_to_spawn"), EntityArchetype.class);

    /**
     * The {@link EntityType entity type} of a spawn egg, which may be one of
     * several based on {@code ItemTypes#ZOMBIE_SPAWN_EGG}, etc. It is not
     * guaranteed that the type of entity is the same as the one that will be
     * spawned when used. It is likely unable to change the type of entity on
     * an {@link ItemStack}, but it is possible to change the
     * {@link EntityArchetype archetype} by using {@link #ENTITY_TO_SPAWN}.
     *
     * @see #ENTITY_TO_SPAWN
     */
    @SuppressWarnings("unchecked")
    public static final Key<Value<EntityType<?>>> ENTITY_TYPE = ContentKeys.key(ResourceKey.sponge("entity_type"), (Class) EntityType.class);

    /**
     * The {@link EquipmentType} that the target inventory supports. This usually applies to {@link EquipmentSlot}s.
     * or
     * The {@link EquipmentType} of an {@link ItemStack}
     */
    public static final Key<Value<EquipmentType>> EQUIPMENT_TYPE = ContentKeys.key(ResourceKey.sponge("equipment_type"), EquipmentType.class);

    /**
     * Whether an item is equipped when interacting with it.
     */
    public static final Key<Value<Boolean>> EQUIP_ON_INTERACT = ContentKeys.key(ResourceKey.sponge("equip_on_interact"), Boolean.class);

    /**
     * The {@link SoundType} played when equipping an item.
     */
    public static final Key<Value<SoundType>> EQUIP_SOUND = ContentKeys.key(ResourceKey.sponge("equip_sound"), SoundType.class);

    /**
     * The radius of the {@link Explosion} to be created by detonating an {@link Explosive}.
     *
     * <p>May be absent if the explosion radius is unknown because it is either
     * determined randomly at the time of the explosion or computed from the
     * context in which the {@link Explosive} explodes.</p>
     */
    public static final Key<Value<Float>> EXPLOSION_RADIUS = ContentKeys.key(ResourceKey.sponge("explosion_radius"), Float.class);

    /**
     * The amount of ticks a {@link FallingBlock} has been falling for.
     */
    public static final Key<Value<Ticks>> FALL_TIME = ContentKeys.key(ResourceKey.sponge("fall_time"), Ticks.class);

    /**
     * The features to place during decoration steps during world generation for a {@link Biome}
     * Readonly
     */
    public static final Key<MapValue<DecorationStep, List<PlacedFeature>>> FEATURES = ContentKeys.mapKey(ResourceKey.sponge("features"), TypeToken.get(DecorationStep.class), new TypeToken<List<PlacedFeature>>() {});

    /**
     * The {@link FireworkEffect}s of a
     * {@code ItemTypes#FIREWORK_STAR}, {@code ItemTypes#FIREWORK_ROCKET} {@link ItemStack} or a
     * {@link FireworkRocket}.
     */
    public static final Key<ListValue<FireworkEffect>> FIREWORK_EFFECTS = ContentKeys.listKey(ResourceKey.sponge("firework_effects"), FireworkEffect.class);

    /**
     * The flight duration of a {@link FireworkRocket}
     *
     * <p>The duration is tiered and will stay partially random. A rocket will
     * fly for roughly {@code modifier * 10 + (random number from 0 to 13)}
     * ticks in Vanilla Minecraft.</p>
     */
    public static final Key<Value<Ticks>> FIREWORK_FLIGHT_MODIFIER = ContentKeys.key(ResourceKey.sponge("firework_flight_modifier"), Ticks.class);

    public static final Key<Value<FireworkShape>> FIREWORK_SHAPE = ContentKeys.key(ResourceKey.sponge("firework_shape"), FireworkShape.class);

    /**
     * Whether an {@link ItemStack} will burn in fire.
     */
    public static final Key<Value<Boolean>> FIRE_RESISTANT = ContentKeys.key(ResourceKey.sponge("fire_resistant"), Boolean.class);

    /**
     * A {@link Fox fox's} first trusted {@link UUID}, usually a {@link Player}.
     */
    public static final Key<Value<UUID>> FIRST_TRUSTED = ContentKeys.key(ResourceKey.sponge("first_trusted"), UUID.class);

    /**
     * Whether a {@link ItemFrame} is "fixed".
     *
     * <p>Fixed item frames can not have their contents modified.</p>
     */
    public static final Key<Value<Boolean>> FIXED = ContentKeys.key(ResourceKey.sponge("fixed"), Boolean.class);

    /**
     * The fixed time in a {@link ServerWorld world} of a {@link WorldType}.
     * <p>If set the time is fixed at a particular {@link MinecraftDayTime} otherwise time flows freely.</p>
     * Readonly
     */
    public static final Key<Value<MinecraftDayTime>> FIXED_TIME = ContentKeys.key(ResourceKey.sponge("fixed_time"), MinecraftDayTime.class);

    /**
     * The {@link FluidStackSnapshot} contained within an item container.
     * Item containers may include buckets and other mod added items.
     * See {@link #CONTAINER_ITEM}
     */
    public static final Key<Value<FluidStackSnapshot>> FLUID_ITEM_STACK = ContentKeys.key(ResourceKey.sponge("fluid_item_stack"), FluidStackSnapshot.class);

    /**
     * The fluid level of a liquid {@link BlockState}.
     */
    public static final Key<Value<Integer>> FLUID_LEVEL = ContentKeys.key(ResourceKey.sponge("fluid_level"), Integer.class);

    /**
     * The directional tank information.
     * TODO dataholder? cauldron blockstate? modded?
     */
    public static final Key<MapValue<Direction, List<FluidStackSnapshot>>> FLUID_TANK_CONTENTS = ContentKeys.mapKey(ResourceKey.sponge("fluid_tank_contents"), TypeToken.get(Direction.class), new TypeToken<List<FluidStackSnapshot>>() {});

    /**
     * The color of fog in a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<Color>> FOG_COLOR = ContentKeys.key(ResourceKey.sponge("fog_color"), Color.class);

    /**
     * The color override for foliage in a {@link Biome}.
     * <p>Such as {@code BlockTypes#OAK_LEAVES}, other leaves, {@code BlockTypes#VINE}</p>
     * <p>If not present foliage color is instead determined by {@link #BIOME_TEMPERATURE} and {@link #HUMIDITY}</p>
     * Readonly
     */
    public static final Key<Value<Color>> FOLIAGE_COLOR = ContentKeys.key(ResourceKey.sponge("foliage_color"), Color.class);

    /**
     * The {@link ItemStack} a food {@link ItemStack} converts to when eaten.
     */
    public static final Key<Value<ItemStack>> FOOD_CONVERTS_TO = ContentKeys.key(ResourceKey.sponge("food_converts_to"), ItemStack.class);

    /**
     * The type of a {@link Fox}.
     */
    public static final Key<Value<FoxType>> FOX_TYPE = ContentKeys.key(ResourceKey.sponge("fox_type"), FoxType.class);

    /**
     * The type of a {@link Frog}.
     */
    public static final Key<Value<FrogType>> FROG_TYPE = ContentKeys.key(ResourceKey.sponge("frog_type"), FrogType.class);

    /**
     * Represents the {@link Key} for the amount of fuel left in a {@link BrewingStand} or {@link FurnaceBlockEntity} or {@link FurnaceMinecart}
     *
     * <p>One {@code ItemTypes#BLAZE_POWDER} adds 20 fuel to the brewing stand.</p>
     * <p>The fuel value corresponds with the number of batches of potions that can be brewed.</p>
     *
     * <p>See {@link #BURN_TIME} for the burn time added by a fuel {@link ItemStack} to a furnace</p>
     */
    public static final Key<Value<Integer>> FUEL = ContentKeys.key(ResourceKey.sponge("fuel"), Integer.class);

    /**
     * The time (in ticks) a {@link FusedExplosive}'s fuse will burn before the explosion.
     */
    public static final Key<Value<Ticks>> FUSE_DURATION = ContentKeys.key(ResourceKey.sponge("fuse_duration"), Ticks.class);

    /**
     * The {@link GameMode} a {@link Humanoid} or {@link ServerWorldProperties} or {@link World} has.
     */
    public static final Key<Value<GameMode>> GAME_MODE = ContentKeys.key(ResourceKey.sponge("game_mode"), GameMode.class);

    /**
     * The generation of a {@code ItemTypes#WRITTEN_BOOK} {@link ItemStack}.
     * Depending on the book's generation it may be impossible to copy it.
     */
    public static final Key<Value<Integer>> GENERATION = ContentKeys.key(ResourceKey.sponge("generation"), Integer.class);

    /**
     * Whether a {@link org.spongepowered.api.content.block.entity.Sign.SignText} has glowing text (from dying
     * with {@code ItemTypes#GLOW_INK_SAC}). When using it on {@link Sign} this refers to the {@link #SIGN_FRONT_TEXT} only.
     */
    public static final Key<Value<Boolean>> GLOWING_TEXT = ContentKeys.key(ResourceKey.sponge("glowing_text"), Boolean.class);

    /**
     * The color override for grass in a {@link Biome}.
     * <p>Such as {@code BlockTypes#GRASS_BLOCK}, {@code BlockTypes#SHORT_GRASS}, {@code BlockTypes#TALL_GRASS}, {@code BlockTypes#FERN}, {@code BlockTypes#LARGE_FERN}, {@code BlockTypes#SUGAR_CANE}</p>
     * <p>If not present grass color is instead determined by {@link #BIOME_TEMPERATURE} and {@link #HUMIDITY}</p>
     * Readonly
     */
    public static final Key<Value<Color>> GRASS_COLOR = ContentKeys.key(ResourceKey.sponge("grass_color"), Color.class);

    /**
     * The grass color modifier in a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<GrassColorModifier>> GRASS_COLOR_MODIFIER = ContentKeys.key(ResourceKey.sponge("grass_color_modifier"), GrassColorModifier.class);

    /**
     * The "growth stage" state of a {@link BlockState}.
     * e.g. {@code BlockTypes#CACTUS} or {@code BlockTypes#WHEAT} etc.
     */
    public static final Key<Value<Integer>> GROWTH_STAGE = ContentKeys.key(ResourceKey.sponge("growth_stage"), Integer.class);

    /**
     * Whether world of a {@link World} or {@link WorldProperties} is in hardcore mode.
     * Readonly
     */
    public static final Key<Value<Boolean>> HARDCORE = ContentKeys.key(ResourceKey.sponge("hardcore"), Boolean.class);

    /**
     * Whether an {@link ArmorStand}'s arms are visible.
     */
    public static final Key<Value<Boolean>> HAS_ARMS = ContentKeys.key(ResourceKey.sponge("has_arms"), Boolean.class);

    /**
     * Whether an {@link ArmorStand} has a visible base plate.
     */
    public static final Key<Value<Boolean>> HAS_BASE_PLATE = ContentKeys.key(ResourceKey.sponge("has_base_plate"), Boolean.class);

    /**
     * Whether a {@code BlockTypes#CAVE_VINES} or
     * {@code BlockTypes#CAVE_VINES_PLANT} has glow berries.
     */
    public static final Key<Value<Boolean>> HAS_BERRIES = ContentKeys.key(ResourceKey.sponge("has_berries"), Boolean.class);

    /**
     * Whether a {@link WorldType} generates a {@link ServerWorld world} with a ceiling at some
     * pre-determined y value composed of {@code BlockTypes#BEDROCK}. Most notable usage of
     * this is for the {@code WorldTypes#THE_NETHER}.
     *
     * <p>In Vanilla, used in weather, map items, and respawning mechanics</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> HAS_CEILING = ContentKeys.key(ResourceKey.sponge("has_ceiling"), Boolean.class);

    /**
     * Whether a {@link PackHorse} has a chest.
     */
    public static final Key<Value<Boolean>> HAS_CHEST = ContentKeys.key(ResourceKey.sponge("has_chest"), Boolean.class);

    /**
     * Whether the {@link TextDisplay} has a default background.
     */
    public static final Key<Value<Boolean>> HAS_DEFAULT_BACKGROUND = ContentKeys.key(ResourceKey.sponge("has_default_background"), Boolean.class);

    /**
     *Whether a {@link Turtle} currently has an egg.
     */
    public static final Key<Value<Boolean>> HAS_EGG = ContentKeys.key(ResourceKey.sponge("has_egg"), Boolean.class);

    /**
     * Whether a {@link Dolphin} has a fish.
     * <p>
     *     Dolphins will navigate to a treasure (if a structure that provides one is nearby)
     *     if they have been given a fish.
     * </p>
     */
    public static final Key<Value<Boolean>> HAS_FISH = ContentKeys.key(ResourceKey.sponge("has_fish"), Boolean.class);

    /**
     * Whether an {@link ArmorStand} is a "marker" stand.
     *
     * <p>If {@code true}, the armor stand's bounding box is near
     * impossible to see, and the armor stand can no longer be
     * interacted with.</p>
     */
    public static final Key<Value<Boolean>> HAS_MARKER = ContentKeys.key(ResourceKey.sponge("has_marker"), Boolean.class);

    /**
     * Whether a giant mushroom {@link BlockState} has pores on the {@link Direction#DOWN} direction. See {@link #PORES}.
     */
    public static final Key<Value<Boolean>> HAS_PORES_DOWN = ContentKeys.key(ResourceKey.sponge("has_pores_down"), Boolean.class);

    /**
     * Whether a giant mushroom {@link BlockState} has pores on the {@link Direction#EAST} direction. See {@link #PORES}.
     */
    public static final Key<Value<Boolean>> HAS_PORES_EAST = ContentKeys.key(ResourceKey.sponge("has_pores_east"), Boolean.class);

    /**
     * Whether a giant mushroom {@link BlockState} has pores on the {@link Direction#NORTH} direction. See {@link #PORES}.
     */
    public static final Key<Value<Boolean>> HAS_PORES_NORTH = ContentKeys.key(ResourceKey.sponge("has_pores_north"), Boolean.class);

    /**
     * Whether a giant mushroom {@link BlockState} has pores on the {@link Direction#SOUTH} direction. See {@link #PORES}.
     */
    public static final Key<Value<Boolean>> HAS_PORES_SOUTH = ContentKeys.key(ResourceKey.sponge("has_pores_south"), Boolean.class);

    /**
     * Whether a giant mushroom {@link BlockState} has pores on the {@link Direction#UP} direction. See {@link #PORES}.
     */
    public static final Key<Value<Boolean>> HAS_PORES_UP = ContentKeys.key(ResourceKey.sponge("has_pores_up"), Boolean.class);

    /**
     * Whether a giant mushroom {@link BlockState} has pores on the {@link Direction#WEST} direction. See {@link #PORES}.
     */
    public static final Key<Value<Boolean>> HAS_PORES_WEST = ContentKeys.key(ResourceKey.sponge("has_pores_west"), Boolean.class);

    /**
     * Whether a {@link Biome} has {@link Precipitation}. Readonly.
     */
    public static final Key<Value<Boolean>> HAS_PRECIPITATION = ContentKeys.key(ResourceKey.sponge("has_precipitation"), Boolean.class);

    /**
     * Whether a {@link WorldType} allows {@link Raid raids} to spawn.
     * <p>If true {@link ServerPlayer players} who have the {@code PotionEffectTypes#BAD_OMEN} effect
     * can cause a {@link Raid} while in a {@link ServerWorld world} of that type.</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> HAS_RAIDS = ContentKeys.key(ResourceKey.sponge("has_rais"), Boolean.class);

    /**
     * Whether the {@link ServerWorld world} of a {@link WorldType} will have global lighting, used
     * in game mechanics such as {@link Entity} spawning.
     * <p>In Vanilla, used in weather, lighting engine, and respawning mechanics</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> HAS_SKYLIGHT = ContentKeys.key(ResourceKey.sponge("has_skylight"), Boolean.class);

    /**
     * Whether the {@link TextDisplay} has a shadow.
     */
    public static final Key<Value<Boolean>> HAS_TEXT_SHADOW = ContentKeys.key(ResourceKey.sponge("has_text_shadow"), Boolean.class);

    /**
     * The {@link EndCrystal} currently healing an {@link EnderDragon}.
     */
    public static final Key<Value<EndCrystal>> HEALING_CRYSTAL = ContentKeys.key(ResourceKey.sponge("healing_crystal"), EndCrystal.class);

    /**
     * The {@link ItemType} a {@link BlockState} represents.
     * Readonly
     */
    public static final Key<Value<ItemType>> HELD_ITEM = ContentKeys.key(ResourceKey.sponge("held_item"), ItemType.class);

    /**
     * The hidden {@link PandaGene gene} of a {@link Panda}.
     */
    public static final Key<Value<PandaGene>> HIDDEN_GENE = ContentKeys.key(ResourceKey.sponge("hidden_gene"), PandaGene.class);

    /**
     * Whether the {@link #ARMOR_TRIM} of an {@link ItemStack} is hidden.
     */
    public static final Key<Value<Boolean>> HIDE_ARMOR_TRIM = ContentKeys.key(ResourceKey.sponge("hide_armor_trim"), Boolean.class);

    /**
     * Whether the attributes of an {@link ItemStack} are hidden.
     */
    public static final Key<Value<Boolean>> HIDE_ATTRIBUTES = ContentKeys.key(ResourceKey.sponge("hide_attributes"), Boolean.class);

    /**
     * Whether the {@link #BANNER_PATTERN_LAYERS} of an {@link ItemStack} are hidden in the item description.
     */
    public static final Key<Value<Boolean>> HIDE_BANNER_PATTERNS = ContentKeys.key(ResourceKey.sponge("hide_banner_patterns"), Boolean.class);

    /**
     * Whether the bundle contents of an {@link ItemStack} are hidden.
     */
    public static final Key<Value<Boolean>> HIDE_BUNDLE_CONTENTS = ContentKeys.key(ResourceKey.sponge("hide_bundle_contents"), Boolean.class);

    /**
     * Whether the {@link #BREAKABLE_BLOCK_TYPES} of an {@link ItemStack} are hidden.
     */
    public static final Key<Value<Boolean>> HIDE_CAN_DESTROY = ContentKeys.key(ResourceKey.sponge("hide_can_destroy"), Boolean.class);

    /**
     * Whether the {@link #PLACEABLE_BLOCK_TYPES} of an {@link ItemStack} are hidden.
     */
    public static final Key<Value<Boolean>> HIDE_CAN_PLACE = ContentKeys.key(ResourceKey.sponge("hide_can_place"), Boolean.class);

    /**
     * Whether the {@link Keys#COLOR} of an {@link ItemStack} is hidden in the item description.
     */
    public static final Key<Value<Boolean>> HIDE_COLOR = ContentKeys.key(ResourceKey.sponge("hide_color"), Boolean.class);

    /**
     * Whether the {@link #APPLIED_ENCHANTMENTS} of an {@link ItemStack} are hidden.
     */
    public static final Key<Value<Boolean>> HIDE_ENCHANTMENTS = ContentKeys.key(ResourceKey.sponge("hide_enchantments"), Boolean.class);

    /**
     * Whether the instrument of an {@link ItemStack} (e.g. {@code ItemTypes#GOAT_HORN}) is hidden.
     */
    public static final Key<Value<Boolean>> HIDE_INSTRUMENT = ContentKeys.key(ResourceKey.sponge("hide_instrument"), Boolean.class);

    /**
     * Whether miscellaneous values of an {@link ItemStack} are hidden.
     */
    public static final Key<Value<Boolean>> HIDE_MISCELLANEOUS = ContentKeys.key(ResourceKey.sponge("hide_miscellaneous"), Boolean.class);

    /**
     * Whether the {@link #MUSIC_DISC} of and {@link ItemStack} is hidden in the item description.
     */
    public static final Key<Value<Boolean>> HIDE_MUSIC_DISC = ContentKeys.key(ResourceKey.sponge("hide_music_disc"), Boolean.class);

    /**
     * Whether the potion effects (e.g. {@link #CUSTOM_POTION_EFFECTS}) of an {@link ItemStack} are hidden.
     */
    public static final Key<Value<Boolean>> HIDE_POTION_EFFECTS = ContentKeys.key(ResourceKey.sponge("hide_potion_effects"), Boolean.class);

    /**
     * Whether the {@link #STORED_ENCHANTMENTS} of an {@link ItemStack} are hidden.
     */
    public static final Key<Value<Boolean>> HIDE_STORED_ENCHANTMENTS = ContentKeys.key(ResourceKey.sponge("hide_stored_enchantments"), Boolean.class);

    /**
     * Whether the tooltip of an {@link ItemStack} is hidden.
     */
    public static final Key<Value<Boolean>> HIDE_TOOLTIP = ContentKeys.key(ResourceKey.sponge("hide_tooltip"), Boolean.class);

    /**
     * Whether {@link #IS_UNBREAKABLE} state of an {@link ItemStack} is hidden.
     */
    public static final Key<Value<Boolean>> HIDE_UNBREAKABLE = ContentKeys.key(ResourceKey.sponge("hide_unbreakable"), Boolean.class);

    /**
     * The {@link Vector3i position} where a {@link Turtle} lays {@code BlockTypes#TURTLE_EGG}.
     */
    public static final Key<Value<Vector3i>> HOME_POSITION = ContentKeys.key(ResourceKey.sponge("home_position"), Vector3i.class);

    /**
     * The {@link HorseColor} of a {@link Horse}.
     */
    public static final Key<Value<HorseColor>> HORSE_COLOR = ContentKeys.key(ResourceKey.sponge("horse_color"), HorseColor.class);

    /**
     * The {@link HorseStyle} of a {@link Horse}.
     */
    public static final Key<Value<HorseStyle>> HORSE_STYLE = ContentKeys.key(ResourceKey.sponge("horse_style"), HorseStyle.class);

    /**
     * The humidity of a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<Double>> HUMIDITY = ContentKeys.key(ResourceKey.sponge("humidity"), Double.class);

    /**
     * The inaccuracy of an {@link ItemStack} that launches {@link Projectile}s.
     *
     * <p>An inaccuracy of 0 means perfect accuracy. Inaccuracy of 1 is the default for most vanilla items.</p>
     */
    public static final Key<Value<Double>> INACCURACY = ContentKeys.key(ResourceKey.sponge("inaccuracy"), Double.class);

    /**
     * The tag to determine which {@link BlockType blocks} burn infinitely in a {@link ServerWorld world} of a {@link WorldType}.
     * Readonly
     */
    public static final Key<Value<Tag<BlockType>>> INFINIBURN = ContentKeys.key(ResourceKey.sponge("infiniburn"), new TypeToken<Tag<BlockType>>() {});

    /**
     * The {@link InstrumentType} of a {@code BlockTypes#NOTE_BLOCK} {@link BlockState}.
     */
    public static final Key<Value<InstrumentType>> INSTRUMENT_TYPE = ContentKeys.key(ResourceKey.sponge("instrument_type"), InstrumentType.class);

    /**
     * Whether a projectile {@link ItemStack} would be intangible when fired.
     * Intangible {@link Projectile projectiles} have {@code org.spongepowered.api.content.data.type.PickupRules#CREATIVE_ONLY}.
     * See {@link ContentKeys#PICKUP_RULE}.
     */
    public static final Key<Value<Boolean>> INTANGIBLE_PROJECTILE = ContentKeys.key(ResourceKey.sponge("intangible_projectile"), Boolean.class);

    /**
     * The interpolation delay of a {@link DisplayEntity}
     */
    public static final Key<Value<Ticks>> INTERPOLATION_DELAY = ContentKeys.key(ResourceKey.sponge("interpolation_delay"), Ticks.class);

    /**
     * The interpolation duration of a {@link DisplayEntity}
     */
    public static final Key<Value<Ticks>> INTERPOLATION_DURATION = ContentKeys.key(ResourceKey.sponge("interpolation_duration"), Ticks.class);

    /**
     * The {@link Inventory} held in an {@link ItemStack} such as {@code ItemTypes#SHULKER_BOX} or {@code ItemTypes#BUNDLE}.
     */
    public static final Key<Value<Inventory>> INVENTORY = ContentKeys.key(ResourceKey.sponge("inventory"), Inventory.class);

    /**
     * Whether a {@code BlockTypes#DAYLIGHT_DETECTOR} {@link BlockState} is inverted.
     */
    public static final Key<Value<Boolean>> INVERTED = ContentKeys.key(ResourceKey.sponge("inverted"), Boolean.class);

    /**
     * Whether a fence gate {@link BlockState} is in a wall.
     */
    public static final Key<Value<Boolean>> IN_WALL = ContentKeys.key(ResourceKey.sponge("in_wall"), Boolean.class);

    /**
     * Whether a {@link Blaze} is currently burning.
     *
     * <p>Unlike {@link Keys#FIRE_TICKS}, the burning effect will not damage
     * the burning entity.</p>
     */
    public static final Key<Value<Boolean>> IS_AFLAME = ContentKeys.key(ResourceKey.sponge("is_aflame"), Boolean.class);

    /**
     * Whether a {@link Angerable} is currently aggressive.
     */
    public static final Key<Value<Boolean>> IS_ANGRY = ContentKeys.key(ResourceKey.sponge("is_angry"), Boolean.class);

    /**
     * Whether a {@link BlockState} is "attached" to another block.
     */
    public static final Key<Value<Boolean>> IS_ATTACHED = ContentKeys.key(ResourceKey.sponge("is_attached"), Boolean.class);

    /**
     * Whether a {@link Living} is doing an auto spin attack (doable with the {@code EnchantmentTypes#RIPTIDE} enchantment.)
     * @see #AUTO_SPIN_ATTACK_TICKS
     */
    public static final Key<Value<Boolean>> IS_AUTO_SPIN_ATTACK = ContentKeys.key(ResourceKey.sponge("is_auto_spin_attack"), Boolean.class);

    /**
     * Whether an entity is begging for food.
     * e.g. {@link Cat cats} or tamed {@link Wolf wolves}
     */
    public static final Key<Value<Boolean>> IS_BEGGING_FOR_FOOD = ContentKeys.key(ResourceKey.sponge("is_begging_for_food"), Boolean.class);

    /**
     * Whether {@link Raider}s are currently celebrating.
     */
    public static final Key<Value<Boolean>> IS_CELEBRATING = ContentKeys.key(ResourceKey.sponge("is_celebrating"), Boolean.class);

    /**
     * Whether a {@link Creeper} is charged.
     */
    public static final Key<Value<Boolean>> IS_CHARGED = ContentKeys.key(ResourceKey.sponge("is_charged"), Boolean.class);

    /**
     * Whether a {@link Pillager} is charging it's crossbow.
     */
    public static final Key<Value<Boolean>> IS_CHARGING_CROSSBOW = ContentKeys.key(ResourceKey.sponge("is_charging_crossbow"), Boolean.class);

    /**
     * Whether a {@link Spider} is currently climbing.
     */
    public static final Key<Value<Boolean>> IS_CLIMBING = ContentKeys.key(ResourceKey.sponge("is_climbing"), Boolean.class);

    /**
     * Whether a {@link BlockState} is connected to the {@link Direction#EAST}.
     * Also see {@link #CONNECTED_DIRECTIONS}.
     */
    public static final Key<Value<Boolean>> IS_CONNECTED_EAST = ContentKeys.key(ResourceKey.sponge("is_connected_east"), Boolean.class);

    /**
     * Whether a {@link BlockState} is connected to the {@link Direction#NORTH}.
     * Also see {@link #CONNECTED_DIRECTIONS}.
     */
    public static final Key<Value<Boolean>> IS_CONNECTED_NORTH = ContentKeys.key(ResourceKey.sponge("is_connected_north"), Boolean.class);

    /**
     * Whether a {@link BlockState} is connected to the {@link Direction#SOUTH}.
     * Also see {@link #CONNECTED_DIRECTIONS}.
     */
    public static final Key<Value<Boolean>> IS_CONNECTED_SOUTH = ContentKeys.key(ResourceKey.sponge("is_connected_south"), Boolean.class);

    /**
     * Whether a {@link BlockState} is connected to the {@link Direction#UP}.
     * Also see {@link #CONNECTED_DIRECTIONS}.
     */
    public static final Key<Value<Boolean>> IS_CONNECTED_UP = ContentKeys.key(ResourceKey.sponge("is_connected_up"), Boolean.class);

    /**
     * Whether a {@link BlockState} is connected to the {@link Direction#WEST}.
     * Also see {@link #CONNECTED_DIRECTIONS}.
     */
    public static final Key<Value<Boolean>> IS_CONNECTED_WEST = ContentKeys.key(ResourceKey.sponge("is_connected_west"), Boolean.class);

    /**
     * Whether an {@link Arrow} will cause a critical hit.
     */
    public static final Key<Value<Boolean>> IS_CRITICAL_HIT = ContentKeys.key(ResourceKey.sponge("is_critical_hit"), Boolean.class);

    /**
     * Whether a {@link Fox} is currently crouching.
     */
    public static final Key<Value<Boolean>> IS_CROUCHING = ContentKeys.key(ResourceKey.sponge("is_crouching"), Boolean.class);

    /**
     * Whether a {@link Fox} is currently defending.
     */
    public static final Key<Value<Boolean>> IS_DEFENDING = ContentKeys.key(ResourceKey.sponge("is_defending"), Boolean.class);

    /**
     * Whether a {@link BlockState} is disarmed.
     * e.g. {@code BlockTypes#TRIPWIRE}s and {@code BlockTypes#TRIPWIRE_HOOK}s.
     */
    public static final Key<Value<Boolean>> IS_DISARMED = ContentKeys.key(ResourceKey.sponge("is_disarmed"), Boolean.class);

    /**
     * Whether an item can be equipped using a dispenser.
     */
    public static final Key<Value<Boolean>> IS_DISPENSABLE = ContentKeys.key(ResourceKey.sponge("is_dispensable"), Boolean.class);

    /**
     * Whether an entity is eating.
     * e.g. {@link Panda}
     */
    public static final Key<Value<Boolean>> IS_EATING = ContentKeys.key(ResourceKey.sponge("is_eating"), Boolean.class);

    /**
     * Whether a {@link LightningBolt} is harmful to other {@link Entity entities}.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_EFFECT_ONLY = ContentKeys.key(ResourceKey.sponge("is_effect_only"), Boolean.class);

    /**
     * Whether a piston {@link BlockState} is currently extended or
     * {@link Piston moving Piston} is extending.
     */
    public static final Key<Value<Boolean>> IS_EXTENDED = ContentKeys.key(ResourceKey.sponge("is_extended"), Boolean.class);

    /**
     * Whether a {@link Fox} is currently faceplanted.
     */
    public static final Key<Value<Boolean>> IS_FACEPLANTED = ContentKeys.key(ResourceKey.sponge("is_faceplanted"), Boolean.class);

    /**
     * Whether a {@link BlockState} is filled.
     * <p>e.g. {@code BlockTypes#END_PORTAL_FRAME}s.</p>
     */
    public static final Key<Value<Boolean>> IS_FILLED = ContentKeys.key(ResourceKey.sponge("is_filled"), Boolean.class);

    /**
     * Whether a {@link BlockState} is flammable.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_FLAMMABLE = ContentKeys.key(ResourceKey.sponge("is_flammable"), Boolean.class);

    /**
     * Whether an entity is frightened.
     *
     * <p>In vanilla, {@link Panda}s that have a {@link Panda#knownGene()}
     * of {@code PandaGenes#WORRIED} and are in a {@link ServerWorld world} whose {@link WeatherType} is currently a
     * {@link WeatherTypes#THUNDER} are considered "frightened".</p>
     */
    public static final Key<Value<Boolean>> IS_FRIGHTENED = ContentKeys.key(ResourceKey.sponge("is_frightened"), Boolean.class);

    /**
     * Whether the block at the {@link ServerLocation} is a full block.
     */
    public static final Key<Value<Boolean>> IS_FULL_BLOCK = ContentKeys.key(ResourceKey.sponge("is_full_block"), Boolean.class);

    /**
     * Whether {@link Turtle} is proceeding to it's {@link Vector3i home position}.
     */
    public static final Key<Value<Boolean>> IS_GOING_HOME = ContentKeys.key(ResourceKey.sponge("is_going_home"), Boolean.class);

    /**
     * Whether a lantern block is hanging.
     */
    public static final Key<Value<Boolean>> IS_HANGING = ContentKeys.key(ResourceKey.sponge("is_hanging"), Boolean.class);

    /**
     * Whether a {@link Cat} is hissing.
     */
    public static final Key<Value<Boolean>> IS_HISSING = ContentKeys.key(ResourceKey.sponge("is_hissing"), Boolean.class);

    /**
     * Whether a {@link Ravager} is immobilized.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_IMMOBILIZED = ContentKeys.key(ResourceKey.sponge("is_immobilized"), Boolean.class);

    /**
     * Whether a {@link ServerLocation} is indirectly powered.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_INDIRECTLY_POWERED = ContentKeys.key(ResourceKey.sponge("is_indirectly_powered"), Boolean.class);

    /**
     * Whether a {@link Fox} is currently interested in something.
     */
    public static final Key<Value<Boolean>> IS_INTERESTED = ContentKeys.key(ResourceKey.sponge("is_interested"), Boolean.class);

    /**
     * Whether a {@link Boat} is currently in {@code BlockTypes#WATER}.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_IN_WATER = ContentKeys.key(ResourceKey.sponge("is_in_water"), Boolean.class);

    /**
     * Whether a {@link Vindicator} is exhibiting "johnny" behavior.
     *
     * @see <a href="https://minecraft.wiki/w/Vindicator#Behavior">
     * The Minecraft Wiki for more information about "johnny" behavior</a>
     */
    public static final Key<Value<Boolean>> IS_JOHNNY = ContentKeys.key(ResourceKey.sponge("is_johnny"), Boolean.class);

    /**
     * Whether a {@link Turtle} is currently digging to lay an egg.
     */
    public static final Key<Value<Boolean>> IS_LAYING_EGG = ContentKeys.key(ResourceKey.sponge("is_laying_egg"), Boolean.class);

    /**
     * Whether a {@link Patroller} is the leader.
     */
    public static final Key<Value<Boolean>> IS_LEADER = ContentKeys.key(ResourceKey.sponge("is_leader"), Boolean.class);

    /**
     * Whether a {@link BlockState} is lit.
     * e.g. {@code BlockTypes#FURNACE}, {@code BlockTypes#CAMPFIRE}
     * or {@code BlockTypes#REDSTONE_TORCH}.
     */
    public static final Key<Value<Boolean>> IS_LIT = ContentKeys.key(ResourceKey.sponge("is_lit"), Boolean.class);

    /**
     * Whether a {@link Cat} is lying down.
     *
     * <p>In vanilla, a cat lies down near its owner when the owner goes to
     * sleep.</p>
     */
    public static final Key<Value<Boolean>> IS_LYING_DOWN = ContentKeys.key(ResourceKey.sponge("is_lying_down"), Boolean.class);

    /**
     * Whether a {@link Panda} is lying on it's back.
     */
    public static final Key<Value<Boolean>> IS_LYING_ON_BACK = ContentKeys.key(ResourceKey.sponge("is_lying_on_back"), Boolean.class);

    /**
     * Whether a bed {@link BlockState} is occupied.
     * e.g. {@code BlockTypes#WHITE_BED}.
     */
    public static final Key<Value<Boolean>> IS_OCCUPIED = ContentKeys.key(ResourceKey.sponge("is_occupied"), Boolean.class);

    /**
     * Whether a {@link Minecart} is on it's rail
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_ON_RAIL = ContentKeys.key(ResourceKey.sponge("is_on_rail"), Boolean.class);

    /**
     * Whether a door/fencegate/trapdoor {@link BlockState} is open.
     */
    public static final Key<Value<Boolean>> IS_OPEN = ContentKeys.key(ResourceKey.sponge("is_open"), Boolean.class);

    /**
     * Whether a {@link BlockState} is passable (can be walked through).
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_PASSABLE = ContentKeys.key(ResourceKey.sponge("is_passable"), Boolean.class);

    /**
     * Whether a {@link Patroller} is currently patrolling.
     */
    public static final Key<Value<Boolean>> IS_PATROLLING = ContentKeys.key(ResourceKey.sponge("is_patrolling"), Boolean.class);

    /**
     * Whether players are prevented from placing
     * items from an equipment slot on an {@link ArmorStand}
     */
    public static final Key<MapValue<EquipmentType, Boolean>> IS_PLACING_DISABLED = ContentKeys.mapKey(ResourceKey.sponge("is_placing_disabled"), EquipmentType.class, Boolean.class);

    /**
     * Whether a {@link IronGolem} has been created by a {@link Player}.
     */
    public static final Key<Value<Boolean>> IS_PLAYER_CREATED = ContentKeys.key(ResourceKey.sponge("is_player_created"), Boolean.class);

    /**
     * Whether a {@link Fox} is currently pouncing.
     */
    public static final Key<Value<Boolean>> IS_POUNCING = ContentKeys.key(ResourceKey.sponge("is_pouncing"), Boolean.class);

    /**
     * Whether a {@link BlockState} is powered.
     *
     * <p>Applies to blocks that may be powered in order to emit a
     * Redstone signal of consistently maximum strength, such as
     * {@code BlockTypes#LEVER}, {@code BlockTypes#OAK_BUTTON},
     * {@code BlockTypes#OAK_PRESSURE_PLATE}, and their stone
     * counterparts.</p>
     */
    public static final Key<Value<Boolean>> IS_POWERED = ContentKeys.key(ResourceKey.sponge("is_powered"), Boolean.class);

    /**
     * Whether a {@link FusedExplosive} is currently primed.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_PRIMED = ContentKeys.key(ResourceKey.sponge("is_primed"), Boolean.class);

    /**
     * Whether a {@link Cat} is purring.
     */
    public static final Key<Value<Boolean>> IS_PURRING = ContentKeys.key(ResourceKey.sponge("is_purring"), Boolean.class);

    /**
     * Whether a {@link Cat} is relaxed.
     *
     * <p>In vanilla, a cat relaxes before lying down.</p>
     */
    public static final Key<Value<Boolean>> IS_RELAXED = ContentKeys.key(ResourceKey.sponge("is_relaxed"), Boolean.class);

    /**
     * Whether a {@link BlockState} can be replaced by a player without breaking it first.
     * e.g. {@code BlockTypes#WATER}
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_REPLACEABLE = ContentKeys.key(ResourceKey.sponge("is_replaceable"), Boolean.class);

    /**
     * Whether a {@link Ravager} is roaring.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_ROARING = ContentKeys.key(ResourceKey.sponge("is_roaring"), Boolean.class);

    /**
     * Whether a {@link Panda} is rolling around.
     */
    public static final Key<Value<Boolean>> IS_ROLLING_AROUND = ContentKeys.key(ResourceKey.sponge("is_rolling_around"), Boolean.class);

    /**
     * Whether an entity is saddled.
     * e.g. {@link Horse}s and {@link Pig}s
     */
    public static final Key<Value<Boolean>> IS_SADDLED = ContentKeys.key(ResourceKey.sponge("is_saddled"), Boolean.class);

    /**
     * Whether an {@link Enderman} is screaming.
     */
    public static final Key<Value<Boolean>> IS_SCREAMING = ContentKeys.key(ResourceKey.sponge("is_screaming"), Boolean.class);

    /**
     * Whether a {@link Sheep} is sheared.
     */
    public static final Key<Value<Boolean>> IS_SHEARED = ContentKeys.key(ResourceKey.sponge("is_sheared"), Boolean.class);

    /**
     * Whether a {@link Wolf}, {@link Cat}, {@link Panda}, or {@link Fox} is sitting.
     */
    public static final Key<Value<Boolean>> IS_SITTING = ContentKeys.key(ResourceKey.sponge("is_sitting"), Boolean.class);

    /**
     * Whether an {@link ArmorStand} is small.
     */
    public static final Key<Value<Boolean>> IS_SMALL = ContentKeys.key(ResourceKey.sponge("is_small"), Boolean.class);

    /**
     * Whether a {@link Panda} is sneezing.
     */
    public static final Key<Value<Boolean>> IS_SNEEZING = ContentKeys.key(ResourceKey.sponge("is_sneezing"), Boolean.class);

    /**
     * Whether a {@code BlockTypes#DIRT} {@link BlockState} is snowy.
     */
    public static final Key<Value<Boolean>> IS_SNOWY = ContentKeys.key(ResourceKey.sponge("is_snowy"), Boolean.class);

    /**
     * Whether a {@link BlockState} is solid.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_SOLID = ContentKeys.key(ResourceKey.sponge("is_solid"), Boolean.class);

    /**
     * Whether a {@link PolarBear} is currently standing.
     */
    public static final Key<Value<Boolean>> IS_STANDING = ContentKeys.key(ResourceKey.sponge("is_standing"), Boolean.class);

    /**
     * Whether a {@link Ravager} is stunned.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_STUNNED = ContentKeys.key(ResourceKey.sponge("is_stunned"), Boolean.class);

    /**
     * Whether a {@link BlockState} is a surrogate block for a block that was provided in an environment
     * (almost always modded), that the block type provider no longer exists.
     * If true this may indicate that the surrogate block functions differently than the original block.
     * Readonly
     */
    public static final Key<Value<Boolean>> IS_SURROGATE_BLOCK = ContentKeys.key(ResourceKey.sponge("is_surrogate_block"), Boolean.class);

    /**
     * Whether an equipped item can be swapped by interacting with it.
     */
    public static final Key<Value<Boolean>> IS_SWAPPABLE = ContentKeys.key(ResourceKey.sponge("is_swappable"), Boolean.class);

    /**
     * Whether players are prevented from taking
     * items from an equipment slot on an {@link ArmorStand}
     */
    public static final Key<MapValue<EquipmentType, Boolean>> IS_TAKING_DISABLED = ContentKeys.mapKey(ResourceKey.sponge("is_taking_disabled"), EquipmentType.class, Boolean.class);

    /**
     * Whether a {@link TameableAnimal} is currently tamed
     */
    public static final Key<Value<Boolean>> IS_TAMED = ContentKeys.key(ResourceKey.sponge("is_tamed"), Boolean.class);

    /**
     * Whether a {@link Turtle} is currently traveling.
     */
    public static final Key<Value<Boolean>> IS_TRAVELING = ContentKeys.key(ResourceKey.sponge("is_traveling"), Boolean.class);

    /**
     * Whether an {@link Ocelot} is currently trusting of {@link Player}s.
     */
    public static final Key<Value<Boolean>> IS_TRUSTING = ContentKeys.key(ResourceKey.sponge("is_trusting"), Boolean.class);

    /**
     * Whether an {@link ItemStack} or {@link BlockState} is unbreakable.
     *
     * <p>Setting this to {@code true} will prevent the item stack's
     * {@link #ITEM_DURABILITY} from changing.</p>
     * Readonly(BlockState.class)
     */
    public static final Key<Value<Boolean>> IS_UNBREAKABLE = ContentKeys.key(ResourceKey.sponge("is_unbreakable"), Boolean.class);

    /**
     * Whether a {@link Panda} is unhappy.
     */
    public static final Key<Value<Boolean>> IS_UNHAPPY = ContentKeys.key(ResourceKey.sponge("is_unhappy"), Boolean.class);

    /**
     * Whehter a {@link BlockState} is waterlogged.
     */
    public static final Key<Value<Boolean>> IS_WATERLOGGED = ContentKeys.key(ResourceKey.sponge("is_waterlogged"), Boolean.class);

    /**
     * The {@link ItemAttribute}s an {@link ItemStackLike} can apply.
     */
    public static final Key<ListValue<ItemAttribute>> ITEM_ATTRIBUTES = ContentKeys.listKey(ResourceKey.sponge("item_attributes"), ItemAttribute.class);

    /**
     * The {@link ItemDisplayType display type} of a {@link org.spongepowered.api.content.entity.display.ItemDisplay}.
     */
    public static final Key<Value<ItemDisplayType>> ITEM_DISPLAY_TYPE = ContentKeys.key(ResourceKey.sponge("item_display_type"), ItemDisplayType.class);

    /**
     * The durability of an {@link ItemStack}. {@link #MAX_DURABILITY}
     */
    public static final Key<Value<Integer>> ITEM_DURABILITY = ContentKeys.key(ResourceKey.sponge("item_durability"), Integer.class);

    /**
     * The rarity of an item.
     */
    public static final Key<Value<ItemRarity>> ITEM_RARITY = ContentKeys.key(ResourceKey.sponge("item_rarity"), ItemRarity.class);

    /**
     * The custom knockback strength applied by an {@link ArrowLike}.
     *
     * <p>For the knockback provided by hits with a weapon according to the
     * enchantment of the same name, see {@link #APPLIED_ENCHANTMENTS}.</p>
     */
    public static final Key<Value<Double>> KNOCKBACK_STRENGTH = ContentKeys.key(ResourceKey.sponge("knockback_strength"), Double.class);

    /**
     * The known {@link PandaGene gene} of a {@link Panda}.
     */
    public static final Key<Value<PandaGene>> KNOWN_GENE = ContentKeys.key(ResourceKey.sponge("known_gene"), PandaGene.class);

    /**
     * The output yielded by the last command of a {@link CommandBlock} or {@link CommandBlockMinecart}.
     */
    public static final Key<Value<Component>> LAST_COMMAND_OUTPUT = ContentKeys.key(ResourceKey.sponge("last_command_output"), Component.class);

    /**
     * The amount of layers a {@link BlockState} has.
     * e.g. {@code BlockTypes#SNOW}, {@code BlockTypes#CAKE}
     */
    public static final Key<Value<Integer>> LAYER = ContentKeys.key(ResourceKey.sponge("layer"), Integer.class);

    /**
     * The rotation of an {@link ArmorStand}'s left arm.
     */
    public static final Key<Value<Vector3d>> LEFT_ARM_ROTATION = ContentKeys.key(ResourceKey.sponge("left_arm_rotation"), Vector3d.class);

    /**
     * The rotation of an {@link ArmorStand}'s left leg.
     */
    public static final Key<Value<Vector3d>> LEFT_LEG_ROTATION = ContentKeys.key(ResourceKey.sponge("left_leg_rotation"), Vector3d.class);

    /**
     * The amount of ticks till a {@link Vex} starts
     * taking damage due to living too long.
     *
     * <p>When this value hits 0 or lower, the Vex will receive damage and
     * then the value will set back to 20 until the Vex dies.</p>
     *
     * <p>If the Vex was summoned by a player, this value will be {@link Ticks#infinite()}</p>
     */
    public static final Key<Value<Ticks>> LIFE_TICKS = ContentKeys.key(ResourceKey.sponge("life_ticks"), Ticks.class);

    /**
     * The maximum line width of a {@link TextDisplay}.
     */
    public static final Key<Value<Integer>> LINE_WIDTH = ContentKeys.key(ResourceKey.sponge("line_width"), Integer.class);

    /**
     * A {@link Llama}'s {@link LlamaType}.
     */
    public static final Key<Value<LlamaType>> LLAMA_TYPE = ContentKeys.key(ResourceKey.sponge("llama_type"), LlamaType.class);

    /**
     * A lodestone location, used with {@code ItemTypes#COMPASS}.
     */
    public static final Key<Value<ServerLocation>> LODESTONE = ContentKeys.key(ResourceKey.sponge("lodestone"), ServerLocation.class);

    /**
     * Whether to remove the {@link #LODESTONE target location} when the {@code BlockTypes#LODESTONE} at that location is removed.
     */
    public static final Key<Value<Boolean>> LODESTONE_TRACKED = ContentKeys.key(ResourceKey.sponge("lodestone_tracked"), Boolean.class);

    /**
     * Represents the {@link Key} for the {@link MapCanvas} of a map
     * for a {@link MapInfo}.
     * This contains the colors displayed on a map.
     *
     */
    public static final Key<Value<MapCanvas>> MAP_CANVAS = ContentKeys.key(ResourceKey.sponge("map_canvas"), MapCanvas.class);

    /**
     * Represents the {@link Key} for the Set of {@link MapDecoration}s
     * for a {@link MapInfo}.
     *
     */
    public static final Key<SetValue<MapDecoration>> MAP_DECORATIONS = ContentKeys.setKey(ResourceKey.sponge("map_decorations"), MapDecoration.class);

    /**
     * Represents the {@link Key} for the {@link MapInfo}
     * of an {@link ItemStack} of type {@code ItemTypes#FILLED_MAP}.
     * <p>
     * <b>Can be null if the ItemStack was made by a plugin and hasn't been offered a MapInfo yet.</b>
     */
    public static final Key<Value<MapInfo>> MAP_INFO = ContentKeys.key(ResourceKey.sponge("map_info"), MapInfo.class);

    /**
     * Represents the {@link Key} for the centre x and z of where a
     * {@link MapInfo} represents.
     * This will be automatically centralised correctly.
     */
    public static final Key<Value<Vector2i>> MAP_LOCATION = ContentKeys.key(ResourceKey.sponge("map_location"), Vector2i.class);

    /**
     * Represents the {@link Key} for whether a map updates from players
     * for a {@link MapInfo}.
     * By default this is false.
     * Can be used in combination with {@link ContentKeys#MAP_CANVAS} to create
     * custom static map.
     * See <a href="https://minecraft.wiki/w/Map#Locking">Minecraft Wiki - Map Locking</a>
     */
    public static final Key<Value<Boolean>> MAP_LOCKED = ContentKeys.key(ResourceKey.sponge("map_locked"), Boolean.class);

    /**
     * Represents the {@link Key} for the scale of a map
     * for a {@link MapInfo}.
     * @see <a href="https://minecraft.wiki/w/Map#Zoom_details">Minecraft Wiki - Zoom Details</a>
     */
    public static final Key<Value<Integer>> MAP_SCALE = ContentKeys.key(ResourceKey.sponge("map_scale"), Integer.class);

    /**
     * Represents the {@link Key} for whether a {@link MapInfo}
     * tracks player positions.
     */
    public static final Key<Value<Boolean>> MAP_TRACKS_PLAYERS = ContentKeys.key(ResourceKey.sponge("map_tracks_players"), Boolean.class);

    /**
     * Represents the {@link Key} for whether a {@link MapInfo} can track
     * a player from anywhere in the world.
     */
    public static final Key<Value<Boolean>> MAP_UNLIMITED_TRACKING = ContentKeys.key(ResourceKey.sponge("map_unlimited_tracking"), Boolean.class);

    /**
     * Represents the {@link Key} for the {@link ResourceKey} of a {@link ServerWorld}.
     * {@link MapInfo}
     */
    public static final Key<Value<ResourceKey>> MAP_WORLD = ContentKeys.key(ResourceKey.sponge("map_world"), ResourceKey.class);

    /**
     * The {@link Matrix4d} of a {@link DisplayEntity}
     */
    public static final Key<Value<Matrix4d>> MATRIX = ContentKeys.key(ResourceKey.sponge("matrix"), Matrix4d.class);

    /**
     * The matter state of a {@link BlockState}
     * Readonly
     */
    public static final Key<Value<MatterType>> MATTER_TYPE = ContentKeys.key(ResourceKey.sponge("matter_type"), MatterType.class);

    /**
     * The maximum amount of ticks a {@link FurnaceBlockEntity}
     * can burn with the currently used fuel item.
     */
    public static final Key<Value<Ticks>> MAX_BURN_TIME = ContentKeys.key(ResourceKey.sponge("max_burn_time"), Ticks.class);

    /**
     * The total time the current {@link ItemStack} in a
     * {@link FurnaceBlockEntity} has to be cooked.
     */
    public static final Key<Value<Ticks>> MAX_COOK_TIME = ContentKeys.key(ResourceKey.sponge("max_cook_time"), Ticks.class);

    /**
     * The maximum durability of an {@link ItemStack}. {@link #ITEM_DURABILITY}
     */
    public static final Key<Value<Integer>> MAX_DURABILITY = ContentKeys.key(ResourceKey.sponge("max_durability"), Integer.class);

    /**
     * The maximum damage a {@link FallingBlock} can deal.
     */
    public static final Key<Value<Double>> MAX_FALL_DAMAGE = ContentKeys.key(ResourceKey.sponge("max_fall_damage"), Double.class);

    /**
     * The max growth stage of a {@link BlockState}.
     * e.g. {@code BlockTypes#CACTUS} or {@code BlockTypes#WHEAT} etc.
     * Readonly
     */
    public static final Key<Value<Integer>> MAX_GROWTH_STAGE = ContentKeys.key(ResourceKey.sponge("max_growth_stage"), Integer.class);

    /**
     * The maximum number of entities tracked by a {@link MobSpawner} or {@link TrialSpawner}
     * <p>A spawner will not spawn entities if there are more
     * entities tracked than this value permits.</p>
     */
    public static final Key<Value<Integer>> MAX_NEARBY_ENTITIES = ContentKeys.key(ResourceKey.sponge("max_nearby_entities"), Integer.class);

    /**
     * The maximum amount of ticks between two
     * batches of entities spawned by a {@link MobSpawner} or {@link TrialSpawner}
     */
    public static final Key<Value<Ticks>> MAX_SPAWN_DELAY = ContentKeys.key(ResourceKey.sponge("max_spawn_delay"), Ticks.class);

    /**
     * The max speed of a {@link Boat}. In vanilla, this is 0.4
     */
    public static final Key<Value<Double>> MAX_SPEED = ContentKeys.key(ResourceKey.sponge("max_speed"), Double.class);

    /**
     * The represented block's offset of a {@link MinecartLike}.
     */
    public static final Key<Value<Integer>> MINECART_BLOCK_OFFSET = ContentKeys.key(ResourceKey.sponge("minecart_block_offset"), Integer.class);

    /**
     * The minimum amount of ticks between two
     * batches of entities spawned by a {@link MobSpawner} or {@link TrialSpawner}
     */
    public static final Key<Value<Ticks>> MIN_SPAWN_DELAY = ContentKeys.key(ResourceKey.sponge("min_spawn_delay"), Ticks.class);

    /**
     * Location of the resource pack model for an {@link ItemStack}.
     *
     * @see <a href="https://minecraft.wiki/w/Model">Model</a>
     */
    public static final Key<Value<ResourceKey>> MODEL = ContentKeys.key(ResourceKey.sponge("model"), ResourceKey.class);

    /**
     * The moisture value of a {@code BlockTypes#FARMLAND} {@link BlockState}.
     */
    public static final Key<Value<Integer>> MOISTURE = ContentKeys.key(ResourceKey.sponge("moisture"), Integer.class);

    /**
     * The type of a {@link Mooshroom}.
     */
    public static final Key<Value<MooshroomType>> MOOSHROOM_TYPE = ContentKeys.key(ResourceKey.sponge("mooshroom_type"), MooshroomType.class);

    /**
     * The type of {@link MusicDisc} an {@link ItemStack} holds.
     */
    public static final Key<Value<MusicDisc>> MUSIC_DISC = ContentKeys.key(ResourceKey.sponge("music_disc"), MusicDisc.class);

    /**
     * The settings for entities that can naturally spawn in a {@link Biome}.
     * <p>See {@link #SPAWN_CHANCE} for the spawn chance during world generation</p>
     * Readonly
     */
    public static final Key<MapValue<EntityCategory, List<NaturalSpawner>>> NATURAL_SPAWNERS = ContentKeys.mapKey(ResourceKey.sponge("natural_spawners"), TypeToken.get(EntityCategory.class), new TypeToken<List<NaturalSpawner>>() {});

    /**
     * The cost settings for {@link #NATURAL_SPAWNERS} in a {@link Biome}.
     * <p>This is an alternative to mob-cap</p>
     * Readonly
     */
    public static final Key<MapValue<EntityType<?>, NaturalSpawnCost>> NATURAL_SPAWNER_COST = ContentKeys.mapKey(ResourceKey.sponge("natural_spawner_cost"), new TypeToken<EntityType<?>>() {}, TypeToken.get(NaturalSpawnCost.class));

    /**
     * Whether a {@link WorldType} is considered natural.
     * <p>Natural worlds allow
     * sleeping in beds and setting the respawn point,
     * {@code BlockTypes#NETHER_PORTAL} portals to spawn {@link ZombifiedPiglin} and
     * {@code ItemTypes#COMPASS} to work</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> NATURAL_WORLD_TYPE = ContentKeys.key(ResourceKey.sponge("natural_world_type"), Boolean.class);

    /**
     * The next entity that will be spawned by a {@link MobSpawner} or {@link TrialSpawner}
     *
     * <p>Normally the entities to be spawned are determined by a random value
     * applied to the {@link #SPAWNABLE_ENTITIES} weighted collection. If this
     * value exists, it will override the random spawn with a definite one.</p>
     */
    public static final Key<Value<EntityArchetype>> NEXT_ENTITY_TO_SPAWN = ContentKeys.key(ResourceKey.sponge("next_entity_to_spawn"), EntityArchetype.class);

    /**
     * The sound played by a {@code ItemTypes#PLAYER_HEAD} {@link ItemStack} on a {@code BlockTypes#NOTE_BLOCK}.
     * Value is the key of a {@link SoundType}.
     */
    public static final Key<Value<ResourceKey>> NOTE_BLOCK_SOUND = ContentKeys.key(ResourceKey.sponge("note_block_sound"), ResourceKey.class);

    /**
     * The pitch of a {@code BlockTypes#NOTE_BLOCK} {@link BlockState}.
     */
    public static final Key<Value<NotePitch>> NOTE_PITCH = ContentKeys.key(ResourceKey.sponge("note_pitch"), NotePitch.class);

    /**
     * The deceleration a {@link Boat} while it has {@link Keys#PASSENGERS}.
     */
    public static final Key<Value<Double>> OCCUPIED_DECELERATION = ContentKeys.key(ResourceKey.sponge("occupied_deceleration"), Double.class);

    /**
     * The text opacity of a {@link TextDisplay}. 0 to 255
     */
    public static final Key<Value<Byte>> OPACITY = ContentKeys.key(ResourceKey.sponge("opacity"), Byte.class);

    /**
     * The owner of a {@link Ownable}.
     */
    public static final Key<Value<UUID>> OWNER = ContentKeys.key(ResourceKey.sponge("owner"), UUID.class);

    /**
     * The content of a {@code ItemTypes#WRITTEN_BOOK} {@link ItemStack}.
     *
     * <p>Use {@link ContentKeys#PLAIN_PAGES} if you wish to inspect the contents
     * of a {@code ItemTypes#WRITABLE_BOOK}.</p>
     */
    public static final Key<ListValue<Component>> PAGES = ContentKeys.listKey(ResourceKey.sponge("pages"), Component.class);

    /**
     * The {@link ParrotType type} of a {@link Parrot}.
     */
    public static final Key<Value<ParrotType>> PARROT_TYPE = ContentKeys.key(ResourceKey.sponge("parrot_type"), ParrotType.class);

    /**
     * The particle type of an {@link AreaEffectCloud}.
     *
     * <p>Only a few {@link ParticleOption}s will be usable for this
     * effect for specific {@link ParticleType}s and not every
     * {@link ParticleType} will be applicable.</p>
     */
    public static final Key<Value<ParticleEffect>> PARTICLE_EFFECT = ContentKeys.key(ResourceKey.sponge("particle_effect"), ParticleEffect.class);

    /**
     * The amount of ticks a {@link FurnaceBlockEntity} has
     * been cooking the current item for.
     *
     * <p>Once this value reaches the {@link #MAX_COOK_TIME}, the
     * item will be finished cooking.</p>
     */
    public static final Key<Value<Ticks>> PASSED_COOK_TIME = ContentKeys.key(ResourceKey.sponge("passed_cook_time"), Ticks.class);

    /**
     * A {@link TropicalFish}'s pattern color.
     */
    public static final Key<Value<DyeColor>> PATTERN_COLOR = ContentKeys.key(ResourceKey.sponge("pattern_color"), DyeColor.class);

    /**
     * Whether spawn logic is performed on a world of a {@link World} or {@link ServerWorldProperties}
     * See {@code ContentServerWorldProperties#performsSpawnLogic()}.
     * Readonly
     */
    public static final Key<Value<Boolean>> PERFORM_SPAWN_LOGIC = ContentKeys.key(ResourceKey.sponge("perform_spawn_logic"), Boolean.class);

    /**
     * The {@link PhantomPhase phase} of a {@link Phantom}.
     */
    public static final Key<Value<PhantomPhase>> PHANTOM_PHASE = ContentKeys.key(ResourceKey.sponge("phantom_phase"), PhantomPhase.class);

    /**
     * The {@link PickupRule} of an {@link ArrowLike}.
     */
    public static final Key<Value<PickupRule>> PICKUP_RULE = ContentKeys.key(ResourceKey.sponge("pickup_rule"), PickupRule.class);

    /**
     * Whether a {@link WorldType} is safe for {@link Piglin} to not transform
     * into {@link ZombifiedPiglin} over time in a {@link ServerWorld world} of that type
     * Readonly
     */
    public static final Key<Value<Boolean>> PIGLIN_SAFE = ContentKeys.key(ResourceKey.sponge("piglin_safe"), Boolean.class);

    /**
     * The {@link PigType} for a {@link Pig}, which can vary based on
     * {@link Biome}.
     *
     * @see <a href="https://minecraft.wiki/w/Java_Edition_25w02a#Mobs">Pig Variant Changes</a>
     */
    public static final Key<Value<PigType>> PIG_TYPE = ContentKeys.key(ResourceKey.sponge("pig_variant"), PigType.class);

    /**
     * The piston type of a piston {@link BlockState} TODO dataholder {@link Piston}.
     */
    public static final Key<Value<PistonType>> PISTON_TYPE = ContentKeys.key(ResourceKey.sponge("piston_type"), PistonType.class);

    /**
     * The block types an {@link ItemStack} may be placed on.
     */
    public static final Key<SetValue<BlockType>> PLACEABLE_BLOCK_TYPES = ContentKeys.setKey(ResourceKey.sponge("placeable_block_types"), BlockType.class);

    /**
     * The content of a {@code ItemTypes#WRITABLE_BOOK} {@link ItemStack}.
     *
     * <p>Use {@link ContentKeys#PAGES} if you wish to get the contents of a
     * {@code ItemTypes#WRITTEN_BOOK}</p>
     */
    public static final Key<ListValue<String>> PLAIN_PAGES = ContentKeys.listKey(ResourceKey.sponge("plain_pages"), String.class);

    /**
     * The pore sides of a {@code BlockTypes#BROWN_MUSHROOM_BLOCK} or
     * {@code BlockTypes#RED_MUSHROOM_BLOCK} {@link BlockState}.
     * See {@link #HAS_PORES_UP}, {@link #HAS_PORES_DOWN}, {@link #HAS_PORES_NORTH}, {@link #HAS_PORES_EAST}, {@link #HAS_PORES_SOUTH}, {@link #HAS_PORES_WEST}.
     */
    public static final Key<SetValue<Direction>> PORES = ContentKeys.setKey(ResourceKey.sponge("pores"), Direction.class);

    /**
     * The {@link Portal} an {@link Entity} is currently in.
     * <p>To modify this set the {@link #PORTAL_LOGIC} to use instead</p>
     * Readonly
     */
    public static final Key<Value<Portal>> PORTAL = ContentKeys.key(ResourceKey.sponge("portal"), Portal.class);

    /**
     * The {@link PortalLogic} an {@link Entity} is currently in.
     */
    public static final Key<Value<PortalLogic>> PORTAL_LOGIC = ContentKeys.key(ResourceKey.sponge("portal"), PortalLogic.class);

    /**
     * The {@link PortionType} of a {@link BlockState}.
     * e.g. {@code BlockTypes#OAK_DOOR}, {@code BlockTypes#ROSE_BUSH} or {@code BlockTypes#WHITE_BED}
     * For slabs use {@link #SLAB_PORTION} instead
     */
    public static final Key<Value<PortionType>> PORTION_TYPE = ContentKeys.key(ResourceKey.sponge("portion_type"), PortionType.class);

    /**
     * The potential max speed of a {@link Minecart}.
     */
    public static final Key<Value<Double>> POTENTIAL_MAX_SPEED = ContentKeys.key(ResourceKey.sponge("potential_max_speed"), Double.class);

    /**
     * The potion effects that are present on an {@link Entity}
     * <p>or applied by an {@link AreaEffectCloud} or {@link ArrowLike}</p>
     * <p>or stored on an {@link ItemStack}.</p>
     */
    public static final Key<ListValue<PotionEffect>> POTION_EFFECTS = ContentKeys.listKey(ResourceKey.sponge("potion_effects"), PotionEffect.class);

    /**
     * The potion type of an {@link ItemStack}.
     */
    public static final Key<Value<PotionType>> POTION_TYPE = ContentKeys.key(ResourceKey.sponge("potion_type"), PotionType.class);

    /**
     * The {@link ItemType decoration} for a {@link DecoratedPot}.
     *
     * @see <a href="https://minecraft.wiki/w/Pottery_Sherd">Pottery Sherd</a>
     */
    public static final Key<Value<ItemType>> POT_BACK_DECORATION = ContentKeys.key(ResourceKey.sponge("pot_back_decoration"), ItemType.class);

    /**
     * The {@link ItemType decoration} for a {@link DecoratedPot}.
     *
     * @see <a href="https://minecraft.wiki/w/Pottery_Sherd">Pottery Sherd</a>
     */
    public static final Key<Value<ItemType>> POT_FRONT_DECORATION = ContentKeys.key(ResourceKey.sponge("pot_front_decoration"), ItemType.class);

    /**
     * The {@link ItemType decoration} for a {@link DecoratedPot}.
     *
     * @see <a href="https://minecraft.wiki/w/Pottery_Sherd">Pottery Sherd</a>
     */
    public static final Key<Value<ItemType>> POT_LEFT_DECORATION = ContentKeys.key(ResourceKey.sponge("pot_left_decoration"), ItemType.class);

    /**
     * The {@link ItemType decoration} for a {@link DecoratedPot}.
     *
     * @see <a href="https://minecraft.wiki/w/Pottery_Sherd">Pottery Sherd</a>
     */
    public static final Key<Value<ItemType>> POT_RIGHT_DECORATION = ContentKeys.key(ResourceKey.sponge("pot_right_decoration"), ItemType.class);

    /**
     * The signal power of a {@link BlockState}.
     *
     * <p>Applies to blocks that may emit a Redstone signal of variable
     * strength, such as {@code BlockTypes#REDSTONE_WIRE},
     * {@code BlockTypes#DAYLIGHT_DETECTOR},
     * {@code BlockTypes#LIGHT_WEIGHTED_PRESSURE_PLATE} etc.</p>
     */
    public static final Key<Value<Integer>> POWER = ContentKeys.key(ResourceKey.sponge("power"), Integer.class);

    /**
     * The default {@link Precipitation} type of a {@link Biome}. Readonly.
     */
    public static final Key<Value<Precipitation>> PRECIPITATION = ContentKeys.key(ResourceKey.sponge("precipitation"), Precipitation.class);

    /**
     * The previous {@link GameMode} of a {@link ServerPlayer}. Readonly.
     */
    public static final Key<Value<GameMode>> PREVIOUS_GAME_MODE = ContentKeys.key(ResourceKey.sponge("previous_game_mode"), GameMode.class);

    /**
     * A {@link Beacon}'s primary effect.
     */
    public static final Key<Value<PotionEffectType>> PRIMARY_POTION_EFFECT_TYPE = ContentKeys.key(ResourceKey.sponge("primary_potion_effect_type"), PotionEffectType.class);

    /**
     * The {@link Villager} or {@link ZombieVillager}'s {@link ProfessionType} level.
     */
    public static final Key<Value<Integer>> PROFESSION_LEVEL = ContentKeys.key(ResourceKey.sponge("profession_level"), Integer.class);

    /**
     * The {@link Villager} or {@link ZombieVillager}'s {@link ProfessionType}.
     */
    public static final Key<Value<ProfessionType>> PROFESSION_TYPE = ContentKeys.key(ResourceKey.sponge("profession_type"), ProfessionType.class);

    /**
     * The "puffiness" state of a {@link Pufferfish}, ranges from 0 to 2 per
     * the <a href="https://minecraft.wiki/w/Pufferfish#Entity_data">Minecraft Wiki</a>.
     */
    public static final Key<Value<Integer>> PUFFER_FISH_PUFFINESS_STATE = ContentKeys.key(ResourceKey.sponge("puffer_fish_size"), Integer.class);

    /**
     * The {@link Entity} or {@link BlockState} push reaction when a {@link Piston} pushes it.
     * Readonly
     */
    public static final Key<Value<PushReaction>> PUSH_REACTION = ContentKeys.key(ResourceKey.sponge("push_reaction"), PushReaction.class);

    /**
     * Whether pvp combat is enabled in a world of a {@link World} or {@link ServerWorldProperties}
     * Readonly
     */
    public static final Key<Value<Boolean>> PVP = ContentKeys.key(ResourceKey.sponge("pvp"), Boolean.class);

    /**
     * The type of a {@link Rabbit}.
     */
    public static final Key<Value<RabbitType>> RABBIT_TYPE = ContentKeys.key(ResourceKey.sponge("rabbit_type"), RabbitType.class);

    /**
     * The radius of an {@link AreaEffectCloud}.
     */
    public static final Key<Value<Double>> RADIUS = ContentKeys.key(ResourceKey.sponge("radius"), Double.class);

    /**
     * The amount the radius of an
     * {@link AreaEffectCloud} grows or shrinks each time it applies its
     * effect.
     */
    public static final Key<Value<Double>> RADIUS_ON_USE = ContentKeys.key(ResourceKey.sponge("radius_on_use"), Double.class);

    /**
     * The amount the radius of an
     * {@link AreaEffectCloud} grows or shrinks per tick.
     */
    public static final Key<Value<Double>> RADIUS_PER_TICK = ContentKeys.key(ResourceKey.sponge("radius_per_tick"), Double.class);

    /**
     * The wave number of a raid a {@link Raider} is in.
     * Readonly but mutable
     */
    public static final Key<Value<RaidWave>> RAID_WAVE = ContentKeys.key(ResourceKey.sponge("raid_wave"), RaidWave.class);

    /**
     * The {@link RailDirection} of a {@link BlockState}.
     */
    public static final Key<Value<RailDirection>> RAIL_DIRECTION = ContentKeys.key(ResourceKey.sponge("rail_direction"), RailDirection.class);

    /**
     * The delay (in ticks) after which an
     * {@link AreaEffectCloud} will reapply its effect on a previously
     * affected {@link Entity}.
     */
    public static final Key<Value<Ticks>> REAPPLICATION_DELAY = ContentKeys.key(ResourceKey.sponge("reapplication_delay"), Ticks.class);

    /**
     * The redstone delay on a {@code BlockTypes#REPEATER} {@link BlockState}.
     */
    public static final Key<Value<Integer>> REDSTONE_DELAY = ContentKeys.key(ResourceKey.sponge("redstone_delay"), Integer.class);

    /**
     * The remaining amount of ticks the current brewing
     * process of a {@link BrewingStand} will take.
     *
     * <p>If nothing is being brewed, the remaining brew time will be 0.</p>
     */
    public static final Key<Value<Ticks>> REMAINING_BREW_TIME = ContentKeys.key(ResourceKey.sponge("remaining_brew_time"), Ticks.class);

    /**
     * Represents the {@link Key} for the remaining number of ticks to pass
     * before another attempt to spawn entities is made by a {@link MobSpawner}
     * or {@link TrialSpawner}
     */
    public static final Key<Value<Ticks>> REMAINING_SPAWN_DELAY = ContentKeys.key(ResourceKey.sponge("remaining_spawn_delay"), Ticks.class);

    /**
     * The additional experience cost required to modify an {@link ItemStack} in an {@code BlockTypes#ANVIL}.
     */
    public static final Key<Value<Integer>> REPAIR_COST = ContentKeys.key(ResourceKey.sponge("repair_cost"), Integer.class);

    /**
     * The amount of food a food {@link ItemStack} restores when eaten.
     */
    public static final Key<Value<Integer>> REPLENISHED_FOOD = ContentKeys.key(ResourceKey.sponge("replenished_food"), Integer.class);

    /**
     * The amount of saturation a food {@link ItemStack} provides when eaten.
     */
    public static final Key<Value<Double>> REPLENISHED_SATURATION = ContentKeys.key(ResourceKey.sponge("replenished_saturation"), Double.class);

    /**
     * The {@link InstrumentType} of a {@link BlockState} when placed under a {@code BlockTypes#NOTE_BLOCK}.
     * Readonly
     */
    public static final Key<Value<InstrumentType>> REPRESENTED_INSTRUMENT = ContentKeys.key(ResourceKey.sponge("represented_instrument"), InstrumentType.class);

    /**
     * How close a {@link Player} has to be around the {@link MobSpawner}
     * in order for it to attempt to spawn entities.
     */
    public static final Key<Value<Double>> REQUIRED_PLAYER_RANGE = ContentKeys.key(ResourceKey.sponge("required_player_range"), Double.class);

    /**
     * Whether a {@link WorldType} allows using {@code BlockTypes#RESPAWN_ANCHOR}s.
     * TODO check if true
     * <p>When respawn anchor usage is not allowed they will instead explode in a {@link ServerWorld world} of that type.</p>
     * <p>Also see {@link #BEDS_USABLE}</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> RESPAWN_ANCHOR_USABLE = ContentKeys.key(ResourceKey.sponge("respawn_anchor_usable"), Boolean.class);

    /**
     * The rotation of an {@link ArmorStand}'s right arm.
     */
    public static final Key<Value<Vector3d>> RIGHT_ARM_ROTATION = ContentKeys.key(ResourceKey.sponge("right_arm_rotation"), Vector3d.class);

    /**
     * The rotation of an {@link ArmorStand}'s right leg.
     */
    public static final Key<Value<Vector3d>> RIGHT_LEG_ROTATION = ContentKeys.key(ResourceKey.sponge("right_leg_rotation"), Vector3d.class);

    /**
     * The time a {@link Ravager} is roaring.
     */
    public static final Key<Value<Ticks>> ROARING_TIME = ContentKeys.key(ResourceKey.sponge("roaring_time"), Ticks.class);

    /**
     * The {@link SalmonSize} of a {@link Salmon} entity.
     */
    public static final Key<Value<SalmonSize>> SALMON_SIZE = ContentKeys.key(ResourceKey.sponge("salmon_size"), SalmonSize.class);

    /**
     * The "scale" for the size of an {@link Entity}.
     *
     * <p>Together with {@link Keys#BASE_SIZE} and {@link Keys#HEIGHT} this defines the size of an {@link Entity}.</p>
     */
    public static final Key<Value<Double>> SCALE = ContentKeys.key(ResourceKey.sponge("scale"), Double.class);

    /**
     * Whether a {@link WorldType} is considered scorching hot.
     * <p>Affects {@code BlockTypes#WATER}, {@code BlockTypes#WET_SPONGE} and flow of {@code FluidTypes#LAVA}</p>
     * Readonly
     */
    public static final Key<Value<Boolean>> SCORCHING = ContentKeys.key(ResourceKey.sponge("scorching"), Boolean.class);

    /**
     * The triggering state of a {@code BlockTypes#SCULK_SENSOR}.
     */
    public static final Key<Value<SculkSensorState>> SCULK_SENSOR_STATE = ContentKeys.key(ResourceKey.sponge("sculk_sensor_state"), SculkSensorState.class);

    /**
     * A {@link Beacon}'s secondary effect.
     */
    public static final Key<Value<PotionEffectType>> SECONDARY_POTION_EFFECT_TYPE = ContentKeys.key(ResourceKey.sponge("secondary_potion_effect_type"), PotionEffectType.class);

    /**
     * A {@link Fox fox's} second trusted {@link UUID}, usually a {@link Player}.
     */
    public static final Key<Value<UUID>> SECOND_TRUSTED = ContentKeys.key(ResourceKey.sponge("second_trusted"), UUID.class);

    /**
     * Whether {@link TextDisplay} are visible through blocks.
     */
    public static final Key<Value<Boolean>> SEE_THROUGH_BLOCKS = ContentKeys.key(ResourceKey.sponge("see_through_blocks"), Boolean.class);

    /**
     * The shadow radius of a {@link DisplayEntity}
     */
    public static final Key<Value<Double>> SHADOW_RADIUS = ContentKeys.key(ResourceKey.sponge("shadow_radius"), Double.class);

    /**
     * The shadow strength duration of a {@link DisplayEntity}
     */
    public static final Key<Value<Double>> SHADOW_STRENGTH = ContentKeys.key(ResourceKey.sponge("shadow_strength"), Double.class);

    /**
     * The {@link SoundType} played when removing an equipped {@link ItemStack} using shears.
     */
    public static final Key<Value<SoundType>> SHEARING_SOUND = ContentKeys.key(ResourceKey.sponge("shearing_sound"), SoundType.class);

    /**
     * The sound played when blocking an attack with a shield-like {@link ItemStack}.
     */
    public static final Key<Value<SoundType>> SHIELD_BLOCK_SOUND = ContentKeys.key(ResourceKey.sponge("shield_block_sound"), SoundType.class);

    /**
     * The amount of attack damage a shield-like {@link ItemStack} reduces for certain {@link DamageType}s
     */
    public static final Key<ListValue<ShieldDamageReduction<?>>> SHIELD_DAMAGE_REDUCTIONS = ContentKeys.listKey(ResourceKey.sponge("shield_damage_reductions"), new TypeToken<>() {});

    /**
     * The amount of {@link Ticks} player must use this shield-like {@link ItemStack} for to block attacks successfully.
     */
    public static final Key<Value<Ticks>> SHIELD_DEPLOY_TICKS = ContentKeys.key(ResourceKey.sponge("shield_deploy_ticks"), Ticks.class);

    /**
     * The sound played when a shield-like {@link ItemStack} is disabled.
     */
    public static final Key<Value<SoundType>> SHIELD_DISABLE_SOUND = ContentKeys.key(ResourceKey.sponge("shield_disable_sound"), SoundType.class);

    /**
     * Function for the amount of {@link ContentKeys#ITEM_DURABILITY} damage a shield-like {@link ItemStack} takes when blocking an attack.
     */
    public static final Key<Value<ShieldItemDamageFunction<?>>> SHIELD_ITEM_DAMAGE_FUNCTION = ContentKeys.key(ResourceKey.sponge("shield_item_damage_function"), new TypeToken<>() {});

    /**
     * Whether a {@link EndCrystal} should show its bottom bedrock platform.
     */
    public static final Key<Value<Boolean>> SHOW_BOTTOM = ContentKeys.key(ResourceKey.sponge("show_bottom"), Boolean.class);

    public static final Key<Value<Sign.SignText>> SIGN_BACK_TEXT = ContentKeys.key(ResourceKey.sponge("sign_back_text"), Sign.SignText.class);

    public static final Key<Value<Sign.SignText>> SIGN_FRONT_TEXT = ContentKeys.key(ResourceKey.sponge("sign_front_text"), Sign.SignText.class);

    /**
     * The lines of a {@link org.spongepowered.api.content.block.entity.Sign.SignText}.
     * When using it on {@link Sign} this refers to the {@link #SIGN_FRONT_TEXT} only.
     */
    public static final Key<ListValue<Component>> SIGN_LINES = ContentKeys.listKey(ResourceKey.sponge("sign_lines"), Component.class);

    public static final Key<Value<Boolean>> SIGN_WAXED = ContentKeys.key(ResourceKey.sponge("sign_waxed"), Boolean.class);

    /**
     * The size of a {@link Slime}.
     * or
     * The size of a {@link Phantom}. In vanilla, this ranges between 0 and 64.
     */
    public static final Key<Value<Integer>> SIZE = ContentKeys.key(ResourceKey.sponge("size"), Integer.class);

    /**
     * The "moisture" state of a {@link Dolphin}.
     *
     * <p>
     *     Vanilla sets the dolphin's skin moisture to 2400 so long as the entity
     *     is in water, being rained on, or in a bubble column. If not, the dolphin
     *     will loose 1 moisture per tick. Once this value is 0 or below, the dolphin
     *     will be damaged via {@code DamageSources#DRYOUT} with a value of 1 per tick
     *     until death.
     * </p>
     */
    public static final Key<Value<Integer>> SKIN_MOISTURE = ContentKeys.key(ResourceKey.sponge("skin_moisture"), Integer.class);

    /**
     * The color of the sky in a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<Color>> SKY_COLOR = ContentKeys.key(ResourceKey.sponge("sky_color"), Color.class);

    /**
     * The {@link SlabPortion} of a {@link BlockState}.
     */
    public static final Key<Value<SlabPortion>> SLAB_PORTION = ContentKeys.key(ResourceKey.sponge("slab_portion"), SlabPortion.class);

    /**
     * Whether a {@link Minecart} slows down when it has no {@link Keys#PASSENGERS}.
     */
    public static final Key<Value<Boolean>> SLOWS_UNOCCUPIED = ContentKeys.key(ResourceKey.sponge("slows_unoccupied"), Boolean.class);

    /**
     * The time a {@link Panda} has been sneezing (in ticks)
     */
    public static final Key<Value<Ticks>> SNEEZING_TIME = ContentKeys.key(ResourceKey.sponge("sneezing_time"), Ticks.class);

    /**
     * The list of {@link EntityArchetype}s able to be spawned by a {@link MobSpawner} or {@link TrialSpawner}
     */
    public static final Key<WeightedCollectionValue<EntityArchetype>> SPAWNABLE_ENTITIES = ContentKeys.weightedKey(ResourceKey.sponge("spawnable_entities"), EntityArchetype.class);

    /**
     * The chance for an entity to spawn in a {@link Biome} during world generation.
     * <p>Must be between 0 and 1</p>
     * <p>Also see {@link #NATURAL_SPAWNERS}</p>
     * Readonly
     */
    public static final Key<Value<Double>> SPAWN_CHANCE = ContentKeys.key(ResourceKey.sponge("spawn_chance"), Double.class);

    /**
     * How many entities a {@link MobSpawner} spawns at once.
     */
    public static final Key<Value<Integer>> SPAWN_COUNT = ContentKeys.key(ResourceKey.sponge("spawn_count"), Integer.class);

    /**
     * The light level needed to block monster spawning in a {@link WorldType}.
     */
    public static final Key<Value<Integer>> SPAWN_LIGHT_LIMIT = ContentKeys.key(ResourceKey.sponge("spawn_light_limit"), Integer.class);

    /**
     * The light level range needed to block monster spawning in a {@link WorldType}
     */
    public static final Key<Value<Range<Integer>>> SPAWN_LIGHT_RANGE = ContentKeys.key(ResourceKey.sponge("spawn_light_range"), new TypeToken<Range<Integer>>() {});

    /**
     * The spawn position in a world of a {@link World} or {@link WorldProperties}
     * Readonly
     */
    public static final Key<Value<Vector3i>> SPAWN_POSITION = ContentKeys.key(ResourceKey.sponge("spawn_position"), Vector3i.class);

    /**
     * How far away from the {@link MobSpawner} or {@link TrialSpawner}
     * the entities spawned by it may appear.
     */
    public static final Key<Value<Double>> SPAWN_RANGE = ContentKeys.key(ResourceKey.sponge("spawn_range"), Double.class);

    /**
     * The {@link StairShape} of a {@link BlockState}.
     */
    public static final Key<Value<StairShape>> STAIR_SHAPE = ContentKeys.key(ResourceKey.sponge("stair_shape"), StairShape.class);

    /**
     * The {@link Statistic}s of a {@link Player}.
     */
    public static final Key<MapValue<Statistic, Long>> STATISTICS = ContentKeys.mapKey(ResourceKey.sponge("statistics"), Statistic.class, Long.class);

    /**
     * The enchantments stored on an {@link ItemStack}.
     *
     * <p>Stored enchantments are meant to be transferred. Usually this key
     * applies to {@code ItemTypes#ENCHANTED_BOOK} {@link ItemStack}s. Enchantments
     * affecting the item stack are retrieved via {@link #APPLIED_ENCHANTMENTS}
     * instead.</p>
     */
    public static final Key<ListValue<Enchantment>> STORED_ENCHANTMENTS = ContentKeys.listKey(ResourceKey.sponge("stored_enchantments"), Enchantment.class);

    /**
     * A {@link Llama}s carrying strength. The higher the strength,
     * the more items it can carry (effectively the size of inventory).
     */
    public static final Key<Value<Integer>> STRENGTH = ContentKeys.key(ResourceKey.sponge("strength"), Integer.class);

    /**
     * The author of a structure from a {@link StructureBlock}.
     */
    public static final Key<Value<String>> STRUCTURE_AUTHOR = ContentKeys.key(ResourceKey.sponge("structure_author"), String.class);

    /**
     * Whether a {@link StructureBlock} should
     * ignore entities when saving a structure.
     */
    public static final Key<Value<Boolean>> STRUCTURE_IGNORE_ENTITIES = ContentKeys.key(ResourceKey.sponge("structure_ignore_entities"), Boolean.class);

    /**
     * The integrity of a {@link StructureBlock}.
     */
    public static final Key<Value<Double>> STRUCTURE_INTEGRITY = ContentKeys.key(ResourceKey.sponge("structure_integrity"), Double.class);

    /**
     * The mode of a {@link StructureBlock}.
     */
    public static final Key<Value<StructureMode>> STRUCTURE_MODE = ContentKeys.key(ResourceKey.sponge("structure_mode"), StructureMode.class);

    /**
     * The position of a {@link StructureBlock}.
     */
    public static final Key<Value<Vector3i>> STRUCTURE_POSITION = ContentKeys.key(ResourceKey.sponge("structure_position"), Vector3i.class);

    /**
     * Whether a {@link StructureBlock} is powered.
     */
    public static final Key<Value<Boolean>> STRUCTURE_POWERED = ContentKeys.key(ResourceKey.sponge("structure_powered"), Boolean.class);

    /**
     * The seed of a {@link StructureBlock}
     */
    public static final Key<Value<Long>> STRUCTURE_SEED = ContentKeys.key(ResourceKey.sponge("structure_seed"), Long.class);

    /**
     * Whether a
     * {@link StructureBlock} should make all {@code BlockTypes#AIR},
     * {@code BlockTypes#CAVE_AIR}, {@code BlockTypes#STRUCTURE_VOID} visible.
     */
    public static final Key<Value<Boolean>> STRUCTURE_SHOW_AIR = ContentKeys.key(ResourceKey.sponge("structure_show_air"), Boolean.class);

    /**
     * Whether a {@link StructureBlock} shows the bounding box.
     */
    public static final Key<Value<Boolean>> STRUCTURE_SHOW_BOUNDING_BOX = ContentKeys.key(ResourceKey.sponge("structure_show_bounding_box"), Boolean.class);

    /**
     * The size of a {@link StructureBlock}s structure.
     */
    public static final Key<Value<Vector3i>> STRUCTURE_SIZE = ContentKeys.key(ResourceKey.sponge("structure_size"), Vector3i.class);

    /**
     * The time (in ticks) a {@link Ravager} is stunned.
     */
    public static final Key<Value<Ticks>> STUNNED_TIME = ContentKeys.key(ResourceKey.sponge("stunned_time"), Ticks.class);

    /**
     * The amount of successful executions of a command
     * stored in a {@link CommandBlock} or {@link CommandBlockMinecart}.
     */
    public static final Key<Value<Integer>> SUCCESS_COUNT = ContentKeys.key(ResourceKey.sponge("success_count"), Integer.class);

    /**
     * Whether a {@link BlockState} is suspended.
     */
    public static final Key<Value<Boolean>> SUSPENDED = ContentKeys.key(ResourceKey.sponge("suspended"), Boolean.class);

    /**
     * A target location.
     * e.g. An {@link EyeOfEnder} target or a {@link Player}'s compass.
     */
    public static final Key<Value<Vector3d>> TARGET_LOCATION = ContentKeys.key(ResourceKey.sponge("target_location"), Vector3d.class);

    /**
     * A target block position.
     * e.g. A {@link Patroller}'s patrol target,
     * the travel position of a {@link Turtle},
     * the exit portal position of a {@link EndGateway} or
     * an {@link EndCrystal}'s beam target.
     */
    public static final Key<Value<Vector3i>> TARGET_POSITION = ContentKeys.key(ResourceKey.sponge("target_position"), Vector3i.class);

    /**
     * The teleport duration of a {@link DisplayEntity}
     */
    public static final Key<Value<Ticks>> TELEPORT_DURATION = ContentKeys.key(ResourceKey.sponge("teleport_duration"), Ticks.class);

    /**
     * The {@link TemperatureModifier} of a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<TemperatureModifier>> TEMPERATURE_MODIFIER = ContentKeys.key(ResourceKey.sponge("temperature_modifier"), TemperatureModifier.class);

    /**
     * The {@link TextAlignment} of a {@link TextDisplay}.
     */
    public static final Key<Value<TextAlignment>> TEXT_ALIGNMENT = ContentKeys.key(ResourceKey.sponge("text_alignment"), TextAlignment.class);

    /**
     * The background {@link Color} of a {@link TextDisplay}.
     */
    public static final Key<Value<Color>> TEXT_BACKGROUND_COLOR = ContentKeys.key(ResourceKey.sponge("text_background_color"), Color.class);

    /**
     * The background opacity of a {@link TextDisplay}. 0 to 255
     */
    public static final Key<Value<Byte>> TEXT_BACKGROUND_OPACITY = ContentKeys.key(ResourceKey.sponge("text_background_opacity"), Byte.class);

    /**
     * The remaining fuse time in ticks of a {@link FusedExplosive}.
     * This value may be set to an arbitrary value
     * if the explosive is not primed.
     */
    public static final Key<Value<Ticks>> TICKS_REMAINING = ContentKeys.key(ResourceKey.sponge("ticks_remaining"), Ticks.class);

    /**
     * The tilt of a {@code BlockTypes#BIG_DRIPLEAF} block, as triggered by
     * player motion.
     */
    public static final Key<Value<Tilt>> TILT = ContentKeys.key(ResourceKey.sponge("tilt"), Tilt.class);

    /**
     * For a given {@link ResourceKey}, the textures for the tooltip of an {@link ItemStack} will be looked up from the following locations in the
     * active resource packs:
     *
     * <p>Background: {@literal /assets/<namespace>/textures/gui/sprites/tooltip/<id>_background}
     * <p>Frame: {@literal /assets/<namespace>/textures/gui/sprites/tooltip/<id>_frame}
     */
    public static final Key<Value<ResourceKey>> TOOLTIP_STYLE = ContentKeys.key(ResourceKey.sponge("tooltip_style"), ResourceKey.class);

    /**
     * The {@link #ITEM_DURABILITY} damage an {@link ItemStack} tool takes per block.
     */
    public static final Key<Value<Integer>> TOOL_DAMAGE_PER_BLOCK = ContentKeys.key(ResourceKey.sponge("tool_damage_per_block"), Integer.class);

    /**
     * The {@link ToolRule rules} of an {@link ItemStack} tool.
     * See {@link #CAN_HARVEST} for a list of {@link BlockType block types}.
     */
    public static final Key<ListValue<ToolRule>> TOOL_RULES = ContentKeys.listKey(ResourceKey.sponge("tool_rules"), ToolRule.class);

    /**
     * The {@link ItemTier} of an {@link ItemStack} tool.
     * Readonly
     */
    public static final Key<Value<ItemTier>> TOOL_TYPE = ContentKeys.key(ResourceKey.sponge("tool_type"), ItemTier.class);

    /**
     * Whether a {@link CommandBlock} does track its output.
     *
     * <p>If this is set, the output of the most recent execution can be
     * retrieved using {@link #LAST_COMMAND_OUTPUT}.</p>
     */
    public static final Key<Value<Boolean>> TRACKS_OUTPUT = ContentKeys.key(ResourceKey.sponge("tracks_output"), Boolean.class);

    /**
     * The {@link TradeOffer}s offered by a {@link Merchant} or a {@link org.spongepowered.api.item.inventory.type.ViewableInventory.Custom}
     */
    public static final Key<ListValue<TradeOffer>> TRADE_OFFERS = ContentKeys.listKey(ResourceKey.sponge("trade_offers"), TradeOffer.class);

    /**
     * A {@link TropicalFish}'s shape.
     */
    public static final Key<Value<TropicalFishShape>> TROPICAL_FISH_SHAPE = ContentKeys.key(ResourceKey.sponge("tropical_fish_shape"), TropicalFishShape.class);

    /**
     * The time a {@link Panda} has been unhappy (in ticks)
     */
    public static final Key<Value<Ticks>> UNHAPPY_TIME = ContentKeys.key(ResourceKey.sponge("unhappy_time"), Ticks.class);

    /**
     * The deceleration a {@link Boat} while it does not have {@link Keys#PASSENGERS}.
     */
    public static final Key<Value<Double>> UNOCCUPIED_DECELERATION = ContentKeys.key(ResourceKey.sponge("unoccupied_deceleration"), Double.class);

    /**
     * Whether a {@code BlockTypes#TNT} {@link BlockState} is unstable.
     */
    public static final Key<Value<Boolean>> UNSTABLE = ContentKeys.key(ResourceKey.sponge("unstable"), Boolean.class);

    /**
     * Whether a {@code BlockTypes#POINTED_DRIPSTONE} is facing up or down.
     *
     * <p>Only supports {@link Direction#UP} or {@link Direction#DOWN}</p>
     */
    public static final Key<Value<Direction>> UP_OR_DOWN = ContentKeys.key(ResourceKey.sponge("up_or_down"), Direction.class);

    /**
     * The view range of a {@link DisplayEntity}
     */
    public static final Key<Value<Double>> VIEW_RANGE = ContentKeys.key(ResourceKey.sponge("view_range"), Double.class);

    /**
     * The type of a {@link Villager} or {@link ZombieVillager}.
     */
    public static final Key<Value<VillagerType>> VILLAGER_TYPE = ContentKeys.key(ResourceKey.sponge("villager_type"), VillagerType.class);

    /**
     * The duration in ticks after which an
     * {@link AreaEffectCloud} will begin to apply its effect to entities.
     */
    public static final Key<Value<Ticks>> WAIT_TIME = ContentKeys.key(ResourceKey.sponge("wait_time"), Ticks.class);

    /**
     * The connection state of a wall in all four cardinal directions (north, west, east, and south).
     * <p>See {@link BlockStateKeys#NORTH_WALL}, {@link BlockStateKeys#EAST_WALL},
     * {@link BlockStateKeys#SOUTH_WALL} or {@link BlockStateKeys#WEST_WALL} for the individual connections.
     * </p>
     */
    public static final Key<MapValue<Direction, WallConnectionState>> WALL_CONNECTION_STATES = ContentKeys.mapKey(ResourceKey.sponge("wall_connection_states"), Direction.class, WallConnectionState.class);

    /**
     * The color of water in a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<Color>> WATER_COLOR = ContentKeys.key(ResourceKey.sponge("water_color"), Color.class);

    /**
     * The color of water fog in a {@link Biome}.
     * Readonly
     */
    public static final Key<Value<Color>> WATER_FOG_COLOR = ContentKeys.key(ResourceKey.sponge("water_fog_color"), Color.class);

    /**
     * The state of whether a {@link BlockState} that is a copper block is waxed, or if a {@link CopperGolem}
     * is waxed.
     */
    public static final Key<Value<Boolean>> WAXED = ContentKeys.key(ResourceKey.sponge("waxed"), Boolean.class);

    /**
     * The {@link #ITEM_DURABILITY} damage an {@link ItemStack} takes per attack.
     */
    public static final Key<Value<Integer>> WEAPON_DAMAGE_PER_ATTACK = ContentKeys.key(ResourceKey.sponge("weapon_damage_per_attack"), Integer.class);

    /**
     * The weather of a {@link ServerWorldProperties}.
     */
    public static final Key<Value<Weather>> WEATHER = ContentKeys.key(ResourceKey.sponge("weather"), Weather.class);

    /**
     * Whether a thrown {@link EyeOfEnder} will shatter.
     */
    public static final Key<Value<Boolean>> WILL_SHATTER = ContentKeys.key(ResourceKey.sponge("will_shatter"), Boolean.class);

    /**
     * The {@link WireAttachmentType}s of a {@code BlockTypes#REDSTONE_WIRE} {@link BlockState} for its neighboring blocks.
     */
    public static final Key<MapValue<Direction, WireAttachmentType>> WIRE_ATTACHMENTS = ContentKeys.mapKey(ResourceKey.sponge("wire_attachments"), Direction.class, WireAttachmentType.class);

    /**
     * The {@link WireAttachmentType} of a {@code BlockTypes#REDSTONE_WIRE} {@link BlockState}
     * for its neighboring block to the {@link Direction#EAST}.
     */
    public static final Key<Value<WireAttachmentType>> WIRE_ATTACHMENT_EAST = ContentKeys.key(ResourceKey.sponge("wire_attachment_east"), WireAttachmentType.class);

    /**
     * The {@link WireAttachmentType} of a {@code BlockTypes#REDSTONE_WIRE} {@link BlockState}
     * for its neighboring block to the {@link Direction#NORTH}.
     */
    public static final Key<Value<WireAttachmentType>> WIRE_ATTACHMENT_NORTH = ContentKeys.key(ResourceKey.sponge("wire_attachment_north"), WireAttachmentType.class);

    /**
     * The {@link WireAttachmentType} of a {@code BlockTypes#REDSTONE_WIRE} {@link BlockState}
     * for its neighboring block to the {@link Direction#SOUTH}.
     */
    public static final Key<Value<WireAttachmentType>> WIRE_ATTACHMENT_SOUTH = ContentKeys.key(ResourceKey.sponge("wire_attachment_south"), WireAttachmentType.class);

    /**
     * The {@link WireAttachmentType} of a {@code BlockTypes#REDSTONE_WIRE} {@link BlockState}
     * for its neighboring block to the {@link Direction#WEST}.
     */
    public static final Key<Value<WireAttachmentType>> WIRE_ATTACHMENT_WEST = ContentKeys.key(ResourceKey.sponge("wire_attachment_west"), WireAttachmentType.class);

    /**
     * The entities targeted by the three {@link Wither} heads. In vanilla the wither only targets {@link Living}. {@code null} for no target entity.
     */
    public static final Key<ListValue<Entity>> WITHER_TARGETS = ContentKeys.listKey(ResourceKey.sponge("wither_targets"), Entity.class);

    /**
     * The {@link WolfSoundVariant} of a {@link Wolf}.
     *
     * @see <a href="https://minecraft.wiki/w/Wolf#Sound_variants_2">Wolves wiki</a>
     */
    public static final Key<Value<WolfSoundVariant>> WOLF_SOUND_VARIANT = ContentKeys.key(ResourceKey.sponge("wolf_sound_variant"), WolfSoundVariant.class);

    /**
     * The {@link WolfVariant} of a {@link Wolf}.
     */
    public static final Key<Value<WolfVariant>> WOLF_VARIANT = ContentKeys.key(ResourceKey.sponge("wolf_variant"), WolfVariant.class);

    /**
     * The {@link Sheep} who is being targeted by the {@code SpellTypes#WOLOLO}
     * spell being casted by an {@link Evoker}
     */
    public static final Key<Value<Sheep>> WOLOLO_TARGET = ContentKeys.key(ResourceKey.sponge("wololo_target"), Sheep.class);

    /**
     * The world border of {@link WorldProperties}
     * Readonly
     */
    public static final Key<Value<WorldBorder>> WORLD_BORDER = ContentKeys.key(ResourceKey.sponge("world_border"), WorldBorder.class);

    /**
     * The difficulty of a {@link World} or {@link WorldProperties}
     * Readonly
     */
    public static final Key<Value<Difficulty>> WORLD_DIFFICULTY = ContentKeys.key(ResourceKey.sponge("world_difficulty"), Difficulty.class);

    /**
     * The minimum {@code Y} coordinate of a {@link WorldType}
     * <p>Blocks cannot exist at a lower {@code Y} value in a {@link ServerWorld} of that type</p>
     * <p>In vanilla this is a multiple of 16 between -2032 and 2016</p>
     * <p>Also see {@link #WORLD_HEIGHT}</p>
     * Readonly
     */
    public static final Key<Value<Integer>> WORLD_FLOOR = ContentKeys.key(ResourceKey.sponge("world_floor"), Integer.class);

    /**
     * The height of a {@link WorldType}
     * <p>In vanilla this is a multiple of 16 between 16 and 4064. {@code floor+height} may not be more than 2032</p>
     * <p>Also see {@link #WORLD_FLOOR}</p>
     * Readonly
     */
    public static final Key<Value<Integer>> WORLD_HEIGHT = ContentKeys.key(ResourceKey.sponge("world_floor"), Integer.class);

    /**
     * The logical height of a {@link WorldType}
     * <p>Restricts teleportation via {@code ItemTypes#CHORUS_FRUIT} or {@link PortalLogic portal types}
     * or portal generation
     * to below the logical height.</p>
     * Readonly
     */
    public static final Key<Value<Integer>> WORLD_LOGICAL_HEIGHT = ContentKeys.key(ResourceKey.sponge("world_logical_height"), Integer.class);

    /**
     * The {@link WorldTypeEffect effect} of a {@link WorldType} that will play for a {@link ServerPlayer player}
     * in a {@link ServerWorld world} of this type.
     * Readonly
     */
    public static final Key<Value<WorldTypeEffect>> WORLD_TYPE_EFFECT = ContentKeys.key(ResourceKey.sponge("world_type_effect"), WorldTypeEffect.class);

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

    private ContentKeys() {
    }
}
