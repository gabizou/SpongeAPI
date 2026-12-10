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
import org.spongepowered.api.content.block.BlockTypes;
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
import org.spongepowered.api.content.data.type.BodyParts;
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
import org.spongepowered.api.content.data.type.PandaGenes;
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
import org.spongepowered.api.content.data.type.SpellTypes;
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
import org.spongepowered.api.content.effect.potion.PotionEffectTypes;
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
import org.spongepowered.api.content.event.cause.entity.damage.source.DamageSources;
import org.spongepowered.api.fluid.FluidStackSnapshot;
import org.spongepowered.api.content.fluid.FluidTypes;
import org.spongepowered.api.content.item.FireworkEffect;
import org.spongepowered.api.content.item.FireworkShape;
import org.spongepowered.api.content.item.ItemRarity;
import org.spongepowered.api.item.ItemType;
import org.spongepowered.api.content.item.ItemTypes;
import org.spongepowered.api.content.item.enchantment.Enchantment;
import org.spongepowered.api.content.item.enchantment.EnchantmentTypes;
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
import org.spongepowered.api.content.tag.BlockTypeTags;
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
import org.spongepowered.api.content.world.WorldTypes;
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
import org.spongepowered.api.data.Key;
import org.spongepowered.api.data.Keys;

/**
 * Content-specific entries split out of {@code Keys}: their value types live in the
 * content layer, so core cannot reference them.
 */
public final class MinecraftKeys {

    // @formatter:off

    /**
     * The remaining ticks until a {@link org.spongepowered.api.content.block.entity.PotentSulfur}
     * block entity toggles between its dormant and erupting states.
     *
     * <p>The value is absent when the block entity has not yet evaluated
     * its surroundings or when no suitable noxious source is present.</p>
     */
    public static final Key<Value<Ticks>> ERUPTION_COUNTDOWN = MinecraftKeys.key(ResourceKey.sponge("eruption_countdown"), Ticks.class);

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

    private MinecraftKeys() {
    }
}
