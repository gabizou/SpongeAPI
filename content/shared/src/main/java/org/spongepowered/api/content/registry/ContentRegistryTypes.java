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
public final class ContentRegistryTypes {

    // @formatter:off

    public static final DefaultedRegistryType<Advancement> ADVANCEMENT = ContentRegistryTypes.spongeKeyInServer("advancement");

    public static final DefaultedRegistryType<AdvancementType> ADVANCEMENT_TYPE = ContentRegistryTypes.spongeKeyInGame("advancement_type");

    public static final DefaultedRegistryType<ArmorMaterial> ARMOR_MATERIAL = ContentRegistryTypes.spongeKeyInGame("armor_material");

    public static final DefaultedRegistryType<ArtType> ART_TYPE = ContentRegistryTypes.minecraftKeyInServer("painting_variant");

    public static final DefaultedRegistryType<AttachmentSurface> ATTACHMENT_SURFACE = ContentRegistryTypes.spongeKeyInGame("attachment_surface");

    public static final DefaultedRegistryType<AttributeOperation> ATTRIBUTE_OPERATION = ContentRegistryTypes.spongeKeyInGame("attribute_operation");

    public static final DefaultedRegistryType<AttributeType> ATTRIBUTE_TYPE = ContentRegistryTypes.minecraftKeyInGame("attribute");

    public static final DefaultedRegistryType<AxolotlVariant> AXOLOTL_VARIANT = ContentRegistryTypes.spongeKeyInGame("axolotl_variant");

    public static final DefaultedRegistryType<BambooLeavesType> BAMBOO_LEAVES_TYPE = ContentRegistryTypes.spongeKeyInGame("bamboo_leaves_type");

    public static final DefaultedRegistryType<BannerPatternShape> BANNER_PATTERN_SHAPE = ContentRegistryTypes.minecraftKeyInServer("banner_pattern");

    public static final DefaultedRegistryType<BellAttachmentType> BELL_ATTACHMENT_TYPE = ContentRegistryTypes.spongeKeyInGame("bell_attachment_type");

    public static final DefaultedRegistryType<BillboardType> BILLBOARD_TYPE = ContentRegistryTypes.spongeKeyInGame("billboard_type");

    public static final DefaultedRegistryType<Carver> CARVER = ContentRegistryTypes.minecraftKeyInServer("worldgen/carver");

    public static final DefaultedRegistryType<CarverType> CARVER_TYPE = ContentRegistryTypes.spongeKeyInGame("carver_type");

    public static final DefaultedRegistryType<CatType> CAT_TYPE = ContentRegistryTypes.minecraftKeyInGame("cat_variant");

    public static final DefaultedRegistryType<ChatType> CHAT_TYPE = ContentRegistryTypes.minecraftKeyInServer("chat_type");

    public static final DefaultedRegistryType<ChatVisibility> CHAT_VISIBILITY = ContentRegistryTypes.spongeKeyInGame("chat_visibility");

    public static final DefaultedRegistryType<ChestAttachmentType> CHEST_ATTACHMENT_TYPE = ContentRegistryTypes.spongeKeyInGame("chest_attachment_type");

    public static final DefaultedRegistryType<ChickenVariant> CHICKEN_VARIANT = ContentRegistryTypes.minecraftKeyInGame("chicken_variant");

    public static final DefaultedRegistryType<CollisionRule> COLLISION_RULE = ContentRegistryTypes.spongeKeyInGame("collision_rule");

    public static final DefaultedRegistryType<ComparatorMode> COMPARATOR_MODE = ContentRegistryTypes.spongeKeyInGame("comparator_mode");

    public static final DefaultedRegistryType<CopperGolemPose> COPPER_GOLEM_POSE = ContentRegistryTypes.spongeKeyInGame("copper_golem_pose");

    public static final DefaultedRegistryType<CopperOxidation> COPPER_OXIDATION = ContentRegistryTypes.spongeKeyInGame("copper_oxidation");

    public static final DefaultedRegistryType<CowVariant> COW_VARIANT = ContentRegistryTypes.minecraftKeyInServer("cow_variant");

    public static final DefaultedRegistryType<CreakingHeartState> CREAKING_HEART_STATES = ContentRegistryTypes.spongeKeyInGame("creaking_heart_state");

    public static final DefaultedRegistryType<Criterion> CRITERION = ContentRegistryTypes.spongeKeyInGame("criterion");

    public static final DefaultedRegistryType<DamageEffect> DAMAGE_EFFECT = ContentRegistryTypes.spongeKeyInGame("damage_effect");

    public static final DefaultedRegistryType<DamageScaling> DAMAGE_SCALING = ContentRegistryTypes.spongeKeyInGame("damage_scaling");

    public static final DefaultedRegistryType<DamageType> DAMAGE_TYPE = ContentRegistryTypes.minecraftKeyInServer("damage_type");

    public static final DefaultedRegistryType<DecorationStep> DECORATION_STEP = ContentRegistryTypes.spongeKeyInGame("decoration_step");

    public static final DefaultedRegistryType<DensityFunction> DENSITY_FUNCTION = ContentRegistryTypes.minecraftKeyInServer("worldgen/density_function");

    public static final DefaultedRegistryType<Difficulty> DIFFICULTY = ContentRegistryTypes.spongeKeyInGame("difficulty");

    public static final DefaultedRegistryType<DismountType> DISMOUNT_TYPE = ContentRegistryTypes.spongeKeyInGame("dismount_type");

    public static final DefaultedRegistryType<DisplaySlot> DISPLAY_SLOT = ContentRegistryTypes.spongeKeyInGame("display_slot");

    public static final DefaultedRegistryType<DoorHinge> DOOR_HINGE = ContentRegistryTypes.spongeKeyInGame("door_hinge");

    public static final DefaultedRegistryType<DragonPhaseType> DRAGON_PHASE_TYPE = ContentRegistryTypes.spongeKeyInGame("dragon_phase_type");

    public static final DefaultedRegistryType<DripstoneSegment> DRIPSTONE_SEGMENT = ContentRegistryTypes.spongeKeyInGame("dripstone_segment");

    public static final DefaultedRegistryType<DyeColor> DYE_COLOR = ContentRegistryTypes.spongeKeyInGame("dye_color");

    public static final DefaultedRegistryType<EnchantmentType> ENCHANTMENT_TYPE = ContentRegistryTypes.minecraftKeyInServer("enchantment");

    public static final DefaultedRegistryType<ExplosionBlockInteraction> EXPLOSION_BLOCK_INTERACTION = ContentRegistryTypes.spongeKeyInGame("explosion_block_interaction");

    public static final DefaultedRegistryType<Feature> FEATURE = ContentRegistryTypes.minecraftKeyInServer("worldgen/feature");

    public static final DefaultedRegistryType<FeatureType> FEATURE_TYPE = ContentRegistryTypes.spongeKeyInGame("feature_type");

    public static final DefaultedRegistryType<FireworkShape> FIREWORK_SHAPE = ContentRegistryTypes.spongeKeyInGame("firework_shape");

    public static final DefaultedRegistryType<FlatGeneratorConfig> FLAT_GENERATOR_CONFIG = ContentRegistryTypes.spongeKeyInServer("flat_generator_config");

    public static final DefaultedRegistryType<FoxType> FOX_TYPE = ContentRegistryTypes.spongeKeyInGame("fox_type");

    public static final DefaultedRegistryType<FrogType> FROG_TYPE = ContentRegistryTypes.minecraftKeyInGame("frog_variant");

    public static final DefaultedRegistryType<GameMode> GAME_MODE = ContentRegistryTypes.spongeKeyInGame("game_mode");

    public static final DefaultedRegistryType<GameRule<?>> GAME_RULE = ContentRegistryTypes.minecraftKeyInGame("game_rule");

    public static final DefaultedRegistryType<GoalExecutorType> GOAL_EXECUTOR_TYPE = ContentRegistryTypes.spongeKeyInGame("goal_executor_type");

    public static final DefaultedRegistryType<GoalType> GOAL_TYPE = ContentRegistryTypes.spongeKeyInGame("goal_type");

    public static final DefaultedRegistryType<GrassColorModifier> GRASS_COLOR_MODIFIER = ContentRegistryTypes.spongeKeyInGame("grass_color_modifier");

    public static final DefaultedRegistryType<HorseColor> HORSE_COLOR = ContentRegistryTypes.spongeKeyInGame("horse_color");

    public static final DefaultedRegistryType<HorseStyle> HORSE_STYLE = ContentRegistryTypes.spongeKeyInGame("horse_style");

    public static final DefaultedRegistryType<InstrumentType> INSTRUMENT_TYPE = ContentRegistryTypes.spongeKeyInGame("instrument_type");

    public static final DefaultedRegistryType<ItemActionType> ITEM_ACTION_TYPE = ContentRegistryTypes.minecraftKeyInGame("consume_effect_type");

    public static final DefaultedRegistryType<ItemDisplayType> ITEM_DISPLAY_TYPE = ContentRegistryTypes.spongeKeyInGame("item_display_type");

    public static final DefaultedRegistryType<ItemRarity> ITEM_RARITY = ContentRegistryTypes.spongeKeyInGame("item_rarity");

    public static final DefaultedRegistryType<ItemTier> ITEM_TIER = ContentRegistryTypes.spongeKeyInGame("item_tier");

    public static final DefaultedRegistryType<JigsawBlockOrientation> JIGSAW_BLOCK_ORIENTATION = ContentRegistryTypes.spongeKeyInGame("jigsaw_block_orientation");

    public static final DefaultedRegistryType<JigsawPool> JIGSAW_POOL = ContentRegistryTypes.minecraftKeyInServer("worldgen/template_pool");

    public static final DefaultedRegistryType<LlamaType> LLAMA_TYPE = ContentRegistryTypes.spongeKeyInGame("llama_type");

    public static final DefaultedRegistryType<MapColorType> MAP_COLOR_TYPE = ContentRegistryTypes.spongeKeyInGame("map_color_type");

    public static final DefaultedRegistryType<MapDecorationOrientation> MAP_DECORATION_ORIENTATION = ContentRegistryTypes.spongeKeyInGame("map_decoration_orientation");

    public static final DefaultedRegistryType<MapDecorationType> MAP_DECORATION_TYPE = ContentRegistryTypes.minecraftKeyInGame("map_decoration_type");

    public static final DefaultedRegistryType<MapShade> MAP_SHADE = ContentRegistryTypes.spongeKeyInGame("map_shade");

    public static final DefaultedRegistryType<MatterType> MATTER_TYPE = ContentRegistryTypes.spongeKeyInGame("matter_type");

    public static final DefaultedRegistryType<MooshroomType> MOOSHROOM_TYPE = ContentRegistryTypes.spongeKeyInGame("mooshroom_type");

    public static final DefaultedRegistryType<MovementType> MOVEMENT_TYPE = ContentRegistryTypes.spongeKeyInGame("movement_type");

    public static final DefaultedRegistryType<MusicDisc> MUSIC_DISC = ContentRegistryTypes.minecraftKeyInServer("jukebox_song");

    public static final DefaultedRegistryType<Noise> NOISE = ContentRegistryTypes.minecraftKeyInServer("worldgen/noise");

    public static final DefaultedRegistryType<NoiseConfig> NOISE_CONFIG = ContentRegistryTypes.spongeKeyInGame("noise_config");

    public static final DefaultedRegistryType<NoiseGeneratorConfig> NOISE_GENERATOR_CONFIG = ContentRegistryTypes.minecraftKeyInServer("worldgen/noise_settings");

    public static final DefaultedRegistryType<NotePitch> NOTE_PITCH = ContentRegistryTypes.spongeKeyInGame("note_pitch");

    public static final DefaultedRegistryType<ObjectiveDisplayMode> OBJECTIVE_DISPLAY_MODE = ContentRegistryTypes.spongeKeyInGame("objective_display_mode");

    public static final DefaultedRegistryType<PandaGene> PANDA_GENE = ContentRegistryTypes.spongeKeyInGame("panda_gene");

    public static final DefaultedRegistryType<ParrotType> PARROT_TYPE = ContentRegistryTypes.spongeKeyInGame("parrot_type");

    public static final DefaultedRegistryType<ParticleOption<?>> PARTICLE_OPTION = ContentRegistryTypes.spongeKeyInGame("particle_option");

    public static final DefaultedRegistryType<ParticleType> PARTICLE_TYPE = ContentRegistryTypes.minecraftKeyInGame("particle_type");

    public static final DefaultedRegistryType<PhantomPhase> PHANTOM_PHASE = ContentRegistryTypes.spongeKeyInGame("phantom_phase");

    public static final DefaultedRegistryType<PickupRule> PICKUP_RULE = ContentRegistryTypes.spongeKeyInGame("pickup_rule");

    public static final DefaultedRegistryType<PigType> PIG_TYPE = ContentRegistryTypes.minecraftKeyInGame("pig_variant");

    public static final DefaultedRegistryType<PistonType> PISTON_TYPE = ContentRegistryTypes.spongeKeyInGame("piston_type");

    public static final DefaultedRegistryType<PlacedFeature> PLACED_FEATURE = ContentRegistryTypes.minecraftKeyInServer("worldgen/placed_feature");

    public static final DefaultedRegistryType<PlacementModifierType> PLACEMENT_MODIFIER = ContentRegistryTypes.spongeKeyInGame("placement_modifier_type");

    public static final DefaultedRegistryType<PortionType> PORTION_TYPE = ContentRegistryTypes.spongeKeyInGame("portion_type");

    public static final DefaultedRegistryType<PotionEffectType> POTION_EFFECT_TYPE = ContentRegistryTypes.minecraftKeyInGame("mob_effect");

    public static final DefaultedRegistryType<PotionType> POTION_TYPE = ContentRegistryTypes.minecraftKeyInGame("potion");

    public static final DefaultedRegistryType<Precipitation> PRECIPITATION = ContentRegistryTypes.spongeKeyInGame("precipitation");

    public static final DefaultedRegistryType<ProcessorList> PROCESSOR_LIST = ContentRegistryTypes.minecraftKeyInServer("worldgen/processor_list");

    public static final DefaultedRegistryType<ProfessionType> PROFESSION_TYPE = ContentRegistryTypes.minecraftKeyInGame("villager_profession");

    public static final DefaultedRegistryType<PushReaction> PUSH_REACTION = ContentRegistryTypes.spongeKeyInGame("push_reaction");

    public static final DefaultedRegistryType<RabbitType> RABBIT_TYPE = ContentRegistryTypes.spongeKeyInGame("rabbit_type");

    public static final DefaultedRegistryType<RaidStatus> RAID_STATUS = ContentRegistryTypes.spongeKeyInGame("raid_status");

    public static final DefaultedRegistryType<RailDirection> RAIL_DIRECTION = ContentRegistryTypes.spongeKeyInGame("rail_direction");

    public static final DefaultedRegistryType<Recipe<?>> RECIPE = ContentRegistryTypes.spongeKeyInServer("recipe");

    public static final DefaultedRegistryType<RecipeType<?>> RECIPE_TYPE = ContentRegistryTypes.minecraftKeyInGame("recipe_type");

    public static final DefaultedRegistryType<SalmonSize> SALMON_SIZE = ContentRegistryTypes.spongeKeyInGame("salmon_size");

    public static final DefaultedRegistryType<SculkSensorState> SCULK_SENSOR_STATE = ContentRegistryTypes.spongeKeyInGame("sculk_sensor_state");

    public static final DefaultedRegistryType<SideChain> SIDE_CHAIN = ContentRegistryTypes.spongeKeyInGame("side_chain");

    public static final DefaultedRegistryType<SlabPortion> SLAB_PORTION = ContentRegistryTypes.spongeKeyInGame("slab_portion");

    public static final DefaultedRegistryType<SoundType> SOUND_TYPE = ContentRegistryTypes.minecraftKeyInGame("sound_event");

    public static final DefaultedRegistryType<SpellType> SPELL_TYPE = ContentRegistryTypes.spongeKeyInGame("spell_type");

    public static final DefaultedRegistryType<StairShape> STAIR_SHAPE = ContentRegistryTypes.spongeKeyInGame("stair_shape");

    public static final DefaultedRegistryType<Statistic> STATISTIC = ContentRegistryTypes.minecraftKeyInGame("custom_stat");

    public static final DefaultedRegistryType<StatisticCategory> STATISTIC_CATEGORY = ContentRegistryTypes.minecraftKeyInGame("stat_type");

    public static final DefaultedRegistryType<Structure> STRUCTURE = ContentRegistryTypes.minecraftKeyInServer("worldgen/structure");

    public static final DefaultedRegistryType<StructureMode> STRUCTURE_MODE = ContentRegistryTypes.spongeKeyInGame("structure_mode");

    public static final DefaultedRegistryType<StructureSet> STRUCTURE_SET = ContentRegistryTypes.minecraftKeyInServer("worldgen/structure_set");

    public static final DefaultedRegistryType<StructureType> STRUCTURE_TYPE = ContentRegistryTypes.minecraftKeyInGame("worldgen/structure_type");

    public static final DefaultedRegistryType<TemperatureModifier> TEMPERATURE_MODIFIER = ContentRegistryTypes.spongeKeyInGame("temperature_modifier");

    public static final DefaultedRegistryType<TestBlockMode> TEST_BLOCK_MODE = ContentRegistryTypes.spongeKeyInGame("test_block_mode");

    public static final DefaultedRegistryType<TextAlignment> TEXT_ALIGNMENT = ContentRegistryTypes.spongeKeyInGame("text_alignment");

    public static final DefaultedRegistryType<Tilt> TILT = ContentRegistryTypes.spongeKeyInGame("tilt");

    public static final DefaultedRegistryType<TrialSpawnerState> TRIAL_SPAWNER_STATE = ContentRegistryTypes.spongeKeyInGame("trial_spawner_state");

    public static final DefaultedRegistryType<Trigger<?>> TRIGGER = ContentRegistryTypes.minecraftKeyInGame("trigger_type");

    public static final DefaultedRegistryType<TrimMaterial> TRIM_MATERIAL = ContentRegistryTypes.minecraftKeyInServer("trim_material");

    public static final DefaultedRegistryType<TrimPattern> TRIM_PATTERN = ContentRegistryTypes.minecraftKeyInServer("trim_pattern");

    public static final DefaultedRegistryType<TropicalFishShape> TROPICAL_FISH_SHAPE = ContentRegistryTypes.spongeKeyInGame("tropical_fish_shape");

    public static final DefaultedRegistryType<VaultState> VAULT_STATE = ContentRegistryTypes.spongeKeyInGame("vault_state");

    public static final DefaultedRegistryType<VillagerType> VILLAGER_TYPE = ContentRegistryTypes.minecraftKeyInGame("villager_type");

    public static final DefaultedRegistryType<Visibility> VISIBILITY = ContentRegistryTypes.spongeKeyInGame("visibility");

    public static final DefaultedRegistryType<WallConnectionState> WALL_CONNECTION_STATE = ContentRegistryTypes.spongeKeyInGame("wall_connection_state");

    public static final DefaultedRegistryType<WeatherType> WEATHER_TYPE = ContentRegistryTypes.spongeKeyInGame("weather_type");

    public static final DefaultedRegistryType<WireAttachmentType> WIRE_ATTACHMENT_TYPE = ContentRegistryTypes.spongeKeyInGame("wire_attachment_type");

    public static final DefaultedRegistryType<WolfSoundVariant> WOLF_SOUND_VARIANT = ContentRegistryTypes.spongeKeyInGame("wolf_sound_variant");

    public static final DefaultedRegistryType<WolfVariant> WOLF_VARIANT = ContentRegistryTypes.minecraftKeyInServer("wolf_variant");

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
