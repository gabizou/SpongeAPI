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
package org.spongepowered.api.content.registry;

import org.spongepowered.api.ResourceKey;
import org.spongepowered.api.Sponge;
import org.spongepowered.api.content.advancement.Advancement;
import org.spongepowered.api.content.advancement.AdvancementType;
import org.spongepowered.api.content.advancement.criteria.trigger.Trigger;
import org.spongepowered.api.content.adventure.ChatType;
import org.spongepowered.api.adventure.ResolveOperation;
import org.spongepowered.api.block.BlockType;
import org.spongepowered.api.block.entity.BlockEntityType;
import org.spongepowered.api.block.transaction.Operation;
import org.spongepowered.api.command.parameter.managed.ValueParameter;
import org.spongepowered.api.command.parameter.managed.clientcompletion.ClientCompletionType;
import org.spongepowered.api.command.parameter.managed.operator.Operator;
import org.spongepowered.api.command.registrar.CommandRegistrarType;
import org.spongepowered.api.command.registrar.tree.CommandCompletionProvider;
import org.spongepowered.api.command.registrar.tree.CommandTreeNodeType;
import org.spongepowered.api.command.selector.SelectorSortAlgorithm;
import org.spongepowered.api.command.selector.SelectorType;
import org.spongepowered.api.data.persistence.DataFormat;
import org.spongepowered.api.content.data.type.ArmorMaterial;
import org.spongepowered.api.content.data.type.ArtType;
import org.spongepowered.api.content.data.type.AttachmentSurface;
import org.spongepowered.api.content.data.type.AxolotlVariant;
import org.spongepowered.api.content.data.type.BambooLeavesType;
import org.spongepowered.api.content.data.type.BannerPatternShape;
import org.spongepowered.api.content.data.type.BellAttachmentType;
import org.spongepowered.api.data.type.BodyPart;
import org.spongepowered.api.content.data.type.CatType;
import org.spongepowered.api.content.data.type.ChestAttachmentType;
import org.spongepowered.api.content.data.type.ChickenVariant;
import org.spongepowered.api.content.data.type.ComparatorMode;
import org.spongepowered.api.content.data.type.CopperGolemPose;
import org.spongepowered.api.content.data.type.CopperOxidation;
import org.spongepowered.api.content.data.type.CowVariant;
import org.spongepowered.api.content.data.type.CreakingHeartState;
import org.spongepowered.api.content.data.type.DoorHinge;
import org.spongepowered.api.content.data.type.DripstoneSegment;
import org.spongepowered.api.content.data.type.DyeColor;
import org.spongepowered.api.content.data.type.FoxType;
import org.spongepowered.api.content.data.type.FrogType;
import org.spongepowered.api.data.type.HandPreference;
import org.spongepowered.api.data.type.HandType;
import org.spongepowered.api.content.data.type.HorseColor;
import org.spongepowered.api.content.data.type.HorseStyle;
import org.spongepowered.api.content.data.type.InstrumentType;
import org.spongepowered.api.content.data.type.ItemActionType;
import org.spongepowered.api.content.data.type.ItemTier;
import org.spongepowered.api.content.data.type.JigsawBlockOrientation;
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
import org.spongepowered.api.content.data.type.PotentSulfurState;
import org.spongepowered.api.content.data.type.ProfessionType;
import org.spongepowered.api.content.data.type.PushReaction;
import org.spongepowered.api.content.data.type.RabbitType;
import org.spongepowered.api.content.data.type.RaidStatus;
import org.spongepowered.api.content.data.type.RailDirection;
import org.spongepowered.api.content.data.type.SalmonSize;
import org.spongepowered.api.content.data.type.SculkSensorState;
import org.spongepowered.api.content.data.type.SideChain;
import org.spongepowered.api.data.type.SkinPart;
import org.spongepowered.api.content.data.type.SlabPortion;
import org.spongepowered.api.content.data.type.SpellType;
import org.spongepowered.api.content.data.type.StairShape;
import org.spongepowered.api.content.data.type.StructureMode;
import org.spongepowered.api.content.data.type.TestBlockMode;
import org.spongepowered.api.content.data.type.Tilt;
import org.spongepowered.api.content.data.type.TrialSpawnerState;
import org.spongepowered.api.content.data.type.TropicalFishShape;
import org.spongepowered.api.content.data.type.VaultState;
import org.spongepowered.api.content.data.type.VillagerType;
import org.spongepowered.api.content.data.type.WallConnectionState;
import org.spongepowered.api.content.data.type.WireAttachmentType;
import org.spongepowered.api.content.data.type.WolfSoundVariant;
import org.spongepowered.api.content.data.type.WolfVariant;
import org.spongepowered.api.content.effect.particle.ParticleOption;
import org.spongepowered.api.content.effect.particle.ParticleType;
import org.spongepowered.api.content.effect.potion.PotionEffectType;
import org.spongepowered.api.content.effect.sound.SoundType;
import org.spongepowered.api.content.effect.sound.music.MusicDisc;
import org.spongepowered.api.entity.EntityCategory;
import org.spongepowered.api.entity.EntityType;
import org.spongepowered.api.content.entity.ai.goal.GoalExecutorType;
import org.spongepowered.api.content.entity.ai.goal.GoalType;
import org.spongepowered.api.content.entity.attribute.AttributeOperation;
import org.spongepowered.api.content.entity.attribute.type.AttributeType;
import org.spongepowered.api.content.entity.display.BillboardType;
import org.spongepowered.api.content.entity.display.ItemDisplayType;
import org.spongepowered.api.content.entity.display.TextAlignment;
import org.spongepowered.api.content.entity.living.monster.boss.dragon.phase.DragonPhaseType;
import org.spongepowered.api.content.entity.living.player.chat.ChatVisibility;
import org.spongepowered.api.content.entity.living.player.gamemode.GameMode;
import org.spongepowered.api.content.event.cause.entity.DismountType;
import org.spongepowered.api.content.event.cause.entity.MovementType;
import org.spongepowered.api.event.cause.entity.SpawnType;
import org.spongepowered.api.content.event.cause.entity.damage.DamageEffect;
import org.spongepowered.api.content.event.cause.entity.damage.DamageScaling;
import org.spongepowered.api.event.cause.entity.damage.DamageStepType;
import org.spongepowered.api.content.event.cause.entity.damage.DamageType;
import org.spongepowered.api.fluid.FluidType;
import org.spongepowered.api.content.item.FireworkShape;
import org.spongepowered.api.content.item.ItemRarity;
import org.spongepowered.api.item.ItemType;
import org.spongepowered.api.content.item.enchantment.EnchantmentType;
import org.spongepowered.api.item.inventory.ContainerType;
import org.spongepowered.api.item.inventory.equipment.EquipmentCondition;
import org.spongepowered.api.item.inventory.equipment.EquipmentGroup;
import org.spongepowered.api.item.inventory.equipment.EquipmentType;
import org.spongepowered.api.item.inventory.menu.ClickType;
import org.spongepowered.api.item.inventory.query.QueryType;
import org.spongepowered.api.content.item.potion.PotionType;
import org.spongepowered.api.content.item.recipe.Recipe;
import org.spongepowered.api.content.item.recipe.RecipeType;
import org.spongepowered.api.content.item.recipe.smithing.TrimMaterial;
import org.spongepowered.api.content.item.recipe.smithing.TrimPattern;
import org.spongepowered.api.content.map.color.MapColorType;
import org.spongepowered.api.content.map.color.MapShade;
import org.spongepowered.api.content.map.decoration.MapDecorationType;
import org.spongepowered.api.content.map.decoration.orientation.MapDecorationOrientation;
import org.spongepowered.api.placeholder.PlaceholderParser;
import org.spongepowered.api.scheduler.TaskPriority;
import org.spongepowered.api.content.scoreboard.CollisionRule;
import org.spongepowered.api.content.scoreboard.Visibility;
import org.spongepowered.api.content.scoreboard.criteria.Criterion;
import org.spongepowered.api.content.scoreboard.displayslot.DisplaySlot;
import org.spongepowered.api.content.scoreboard.objective.displaymode.ObjectiveDisplayMode;
import org.spongepowered.api.service.ban.BanType;
import org.spongepowered.api.service.economy.Currency;
import org.spongepowered.api.service.economy.account.AccountDeletionResultType;
import org.spongepowered.api.service.economy.transaction.TransactionType;
import org.spongepowered.api.content.statistic.Statistic;
import org.spongepowered.api.content.statistic.StatisticCategory;
import org.spongepowered.api.util.mirror.Mirror;
import org.spongepowered.api.util.orientation.Orientation;
import org.spongepowered.api.util.rotation.Rotation;
import org.spongepowered.api.world.ChunkRegenerateFlag;
import org.spongepowered.api.world.HeightType;
import org.spongepowered.api.world.LightType;
import org.spongepowered.api.world.SignalType;
import org.spongepowered.api.world.WorldType;
import org.spongepowered.api.world.biome.Biome;
import org.spongepowered.api.content.world.biome.climate.GrassColorModifier;
import org.spongepowered.api.content.world.biome.climate.Precipitation;
import org.spongepowered.api.content.world.biome.climate.TemperatureModifier;
import org.spongepowered.api.world.chunk.ChunkState;
import org.spongepowered.api.content.world.difficulty.Difficulty;
import org.spongepowered.api.content.world.explosion.ExplosionBlockInteraction;
import org.spongepowered.api.content.world.gamerule.GameRule;
import org.spongepowered.api.content.world.generation.carver.Carver;
import org.spongepowered.api.content.world.generation.carver.CarverType;
import org.spongepowered.api.content.world.generation.config.flat.FlatGeneratorConfig;
import org.spongepowered.api.content.world.generation.config.noise.DensityFunction;
import org.spongepowered.api.content.world.generation.config.noise.Noise;
import org.spongepowered.api.content.world.generation.config.noise.NoiseConfig;
import org.spongepowered.api.content.world.generation.config.noise.NoiseGeneratorConfig;
import org.spongepowered.api.content.world.generation.feature.DecorationStep;
import org.spongepowered.api.content.world.generation.feature.Feature;
import org.spongepowered.api.content.world.generation.feature.FeatureType;
import org.spongepowered.api.content.world.generation.feature.PlacedFeature;
import org.spongepowered.api.content.world.generation.feature.PlacementModifierType;
import org.spongepowered.api.content.world.generation.structure.Structure;
import org.spongepowered.api.content.world.generation.structure.StructureSet;
import org.spongepowered.api.content.world.generation.structure.StructureType;
import org.spongepowered.api.content.world.generation.structure.jigsaw.JigsawPool;
import org.spongepowered.api.content.world.generation.structure.jigsaw.ProcessorList;
import org.spongepowered.api.world.schematic.PaletteType;
import org.spongepowered.api.world.server.TicketType;
import org.spongepowered.api.world.server.WorldArchetypeType;
import org.spongepowered.api.world.teleport.TeleportHelperFilter;
import org.spongepowered.api.content.world.weather.WeatherType;
import java.util.Objects;
import org.spongepowered.api.registry.DefaultedRegistryType;
import org.spongepowered.api.registry.RegistryRoots;
import org.spongepowered.api.registry.RegistryType;
import org.spongepowered.api.registry.RegistryTypes;

/**
 * Content-specific entries split out of {@code RegistryTypes}: their value types live in the
 * content layer, so core cannot reference them.
 */
public final class MinecraftRegistryTypes {

    // @formatter:off

    public static final DefaultedRegistryType<PotentSulfurState> POTENT_SULFUR_STATE = MinecraftRegistryTypes.spongeKeyInGame("potent_sulfur_state");

    // @formatter:on

    private static <V> DefaultedRegistryType<V> minecraftKeyInGame(final String key) {
        return RegistryType.of(RegistryRoots.MINECRAFT, ResourceKey.minecraft(Objects.requireNonNull(key, "key"))).asDefaultedType(Sponge::game);
    }

    private static <V> DefaultedRegistryType<V> minecraftKeyInServer(final String key) {
        return RegistryType.of(RegistryRoots.MINECRAFT, ResourceKey.minecraft(Objects.requireNonNull(key, "key"))).asScopedType();
    }

    private static <V> DefaultedRegistryType<V> spongeKeyInGame(final String key) {
        return RegistryType.of(RegistryRoots.SPONGE, ResourceKey.sponge(Objects.requireNonNull(key, "key"))).asDefaultedType(Sponge::game);
    }

    private static <V> DefaultedRegistryType<V> spongeKeyInServer(final String key) {
        return RegistryType.of(RegistryRoots.SPONGE, ResourceKey.sponge(Objects.requireNonNull(key, "key"))).asScopedType();
    }
}
