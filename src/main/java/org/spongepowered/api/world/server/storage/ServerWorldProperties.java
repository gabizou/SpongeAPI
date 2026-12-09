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
package org.spongepowered.api.world.server.storage;

import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.key.KeyedValue;
import net.kyori.adventure.text.Component;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.spongepowered.api.ResourceKeyed;
import org.spongepowered.api.Sponge;
import org.spongepowered.api.data.Keys;
import org.spongepowered.api.entity.living.player.gamemode.GameMode;
import org.spongepowered.api.util.Identifiable;
import org.spongepowered.api.util.MinecraftDayTime;
import org.spongepowered.api.util.Nameable;
import org.spongepowered.api.util.Ticks;
import org.spongepowered.api.world.SerializationBehavior;
import org.spongepowered.api.world.WorldType;
import org.spongepowered.api.world.difficulty.Difficulty;
import org.spongepowered.api.world.gamerule.GameRuleHolder;
import org.spongepowered.api.world.generation.config.WorldGenerationConfig;
import org.spongepowered.api.world.server.ServerWorld;
import org.spongepowered.api.world.server.WorldArchetype;
import org.spongepowered.api.world.server.WorldArchetypeType;
import org.spongepowered.api.world.storage.WorldProperties;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;

public interface ServerWorldProperties extends WorldProperties, GameRuleHolder, Nameable, Identifiable, ResourceKeyed {

    /**
     * Gets the {@link ServerWorld} that correlates to this properties, if available.
     *
     * <p>The rules are that the world must be loaded and it's {@link ServerWorld#key()} matches
     * this properties' {@link #key()}. Lastly, the properties of that world and this properties
     * must be reference equal.</p>
     *
     * @return The world or {@link Optional#empty()} otherwise
     */
    Optional<ServerWorld> world();

    /**
     * Gets the {@link Component name}.
     *
     * @return The name
     */
    default Optional<Component> displayName() {
        return this.get(Keys.DISPLAY_NAME);
    }

    /**
     * Sets the {@link Component name}.
     *
     * @param name The name
     */
    default void setDisplayName(@Nullable Component name) {
        this.offer(Keys.DISPLAY_NAME, name);
    }

    /**
     * Gets if this has been initialized.
     *
     * @return Is initialized
     */
    default boolean initialized() {
        return this.require(Keys.INITIALIZED);
    }

    /**
     * Gets whether this world will load when the server starts up.
     *
     * @return Load on startup
     */
    default boolean loadOnStartup() {
        return this.require(Keys.IS_LOAD_ON_STARTUP);
    }

    /**
     * Sets whether this should load when the server starts up.
     *
     * @param loadOnStartup Load on startup
     */
    default void setLoadOnStartup(boolean loadOnStartup) {
        this.offer(Keys.IS_LOAD_ON_STARTUP, loadOnStartup);
    }

    /**
     * Gets the {@link WorldGenerationConfig}
     * @return The world generation settings
     */
    default WorldGenerationConfig worldGenerationConfig() {
        return this.require(Keys.WORLD_GEN_CONFIG);
    }

    /**
     * Gets the {@link WorldType}.
     *
     * @return The world type
     */
    default WorldType worldType() {
        return this.require(Keys.WORLD_TYPE);
    }

    /**
     * Sets the {@link WorldType}.
     *
     * @param worldType the type
     */
    default void setWorldType(WorldType worldType) {
        this.offer(Keys.WORLD_TYPE, worldType);
    }

    /**
     * Gets the {@link SerializationBehavior}.
     *
     * @return Serialization behavior
     */
    default SerializationBehavior serializationBehavior() {
        return this.require(Keys.SERIALIZATION_BEHAVIOR);
    }

    /**
     * Sets the {@link SerializationBehavior}.
     *
     * @param behavior serialization behavior
     */
    default void setSerializationBehavior(SerializationBehavior behavior) {
        this.offer(Keys.SERIALIZATION_BEHAVIOR, behavior);
    }



    default WorldArchetypeType worldArchetypeType() {
        return this.require(Keys.WORLD_ARCHETYPE_TYPE);
    }

    default WorldArchetype worldArchetype() {
        return this.require(Keys.WORLD_ARCHETYPE);
    }

    /**
     * Customize the load process of a {@link ServerWorldProperties}.
     *
     * <p>Each {@link LoadOptions load options} can define
     * multiple operations at once that will be exhausted
     * until one of them succeeds.</p>
     *
     * <p>The operations will be consumed in the following order:</p>
     * <ul>
     *     <li>Get</li>
     *     <li>Load</li>
     *     <li>Create</li>
     * </ul>
     */
    interface LoadOptions {

        static LoadOptions.Builder builder() {
            return Sponge.game().builderProvider().provide(LoadOptions.Builder.class);
        }

        /**
         * Load a new {@link ServerWorldProperties} from disk
         * but do not attempt to use the already loaded instance
         * or to create a new one.
         *
         * <p>The operation fails if properties could not be loaded
         * from disk.</p>
         *
         * @return The load options.
         */
        static LoadOptions load() {
            return LoadOptions.builder()
                .load()
                .build();
        }

        /**
         * Load a new {@link ServerWorldProperties} from disk
         * but do not attempt to use the already loaded instance
         * or to create a new one.
         *
         * <p>The operation fails if properties could not be loaded
         * from disk.</p>
         *
         * @param loadCallback The consumer to call after successful
         *                     load operation for additional configuration.
         * @return The load options.
         */
        static LoadOptions load(Consumer<ServerWorldProperties> loadCallback) {
            return LoadOptions.builder()
                .load()
                .loadCallback(loadCallback)
                .build();
        }

        /**
         * Get the already loaded {@link ServerWorldProperties}
         * instance but do not attempt load it from the disk
         * or create it.
         *
         * <p>The operation fails if properties were not already loaded.</p>
         *
         * @return The load options.
         */
        static LoadOptions get() {
            return LoadOptions.builder()
                .get()
                .build();
        }

        /**
         * Get the already loaded {@link ServerWorldProperties}
         * instance but do not attempt load it from the disk
         * or create it.
         *
         * <p>The operation fails if properties were not already loaded.</p>
         *
         * @param getCallback The consumer to call after successful
         *                    get operation for additional configuration.
         * @return The load options.
         */
        static LoadOptions get(Consumer<ServerWorldProperties> getCallback) {
            return LoadOptions.builder()
                .get()
                .getCallback(getCallback)
                .build();
        }

        /**
         * Get the already loaded {@link ServerWorldProperties}
         * or attempt to load it from disk but do not create a new one.
         *
         * <p>The operation fails if properties were not loaded
         * nor could it be loaded from disk.</p>
         *
         * @return The load options.
         */
        static LoadOptions getOrLoad() {
            return LoadOptions.builder()
                .get()
                .load()
                .build();
        }

        /**
         * Get the already loaded {@link ServerWorldProperties}
         * or attempt to load it from disk but do not create a new one.
         *
         * <p>The operation fails if properties were not loaded
         * nor could it be loaded from disk.</p>
         *
         * @param getCallback The consumer to call after successful
         *                    get operation for additional configuration.
         * @param loadCallback The consumer to call after successful
         *                     load operation for additional configuration.
         * @return The load options.
         */
        static LoadOptions getOrLoad(Consumer<ServerWorldProperties> getCallback, Consumer<ServerWorldProperties> loadCallback) {
            return LoadOptions.builder()
                .get()
                .getCallback(getCallback)
                .load()
                .loadCallback(loadCallback)
                .build();
        }

        /**
         * Create a new {@link ServerWorldProperties} with the given
         * {@link WorldArchetype} but do not attempt to load
         * it from disk or use the already loaded instance.
         *
         * <p>The operation fails if properties could not be created.</p>
         *
         * @param worldArchetype The archetype to use.
         * @return The load options.
         */
        static LoadOptions create(WorldArchetype worldArchetype) {
            return LoadOptions.builder()
                .create(worldArchetype)
                .build();
        }

        /**
         * Create a new {@link ServerWorldProperties} with the given
         * {@link WorldArchetype} but do not attempt to load
         * it from disk or use the already loaded instance.
         *
         * <p>The operation fails if properties could not be created.</p>
         *
         * @param worldArchetype The archetype to use.
         * @param createCallback The consumer to call after successful
         *                       creation for additional configuration.
         * @return The load options.
         */
        static LoadOptions create(WorldArchetype worldArchetype, Consumer<ServerWorldProperties> createCallback) {
            return LoadOptions.builder()
                .create(worldArchetype)
                .createCallback(createCallback)
                .build();
        }

        /**
         * Gets the {@link GetOperation get operation} for this option.
         *
         * <p>If not present, the operation should fail on get.</p>
         *
         * @return The option when found, if present.
         */
        Optional<GetOperation> getOperation();

        /**
         * Gets the {@link LoadOperation load operation} for this option.
         *
         * <p>If not present, the operation should fail on load.</p>
         *
         * @return The option when found, if present.
         */
        Optional<LoadOperation> loadOperation();

        /**
         * Gets the {@link CreateOperation creation operation} for this option.
         *
         * <p>If not present, the operation should fail on creation.</p>
         *
         * @return The operation when created, if present.
         */
        Optional<CreateOperation> createOperation();

        interface GetOperation {

            Optional<Consumer<ServerWorldProperties>> getCallback();
        }

        interface LoadOperation {

            Optional<WorldArchetype> overrideWorldArchetype();

            Optional<WorldArchetype> fallbackWorldArchetype();

            Optional<Consumer<ServerWorldProperties>> loadCallback();
        }

        interface CreateOperation {

            WorldArchetype worldArchetype();

            Optional<Consumer<ServerWorldProperties>> createCallback();
        }

        /**
         * A builder to create {@link LoadOptions}.
         */
        interface Builder extends org.spongepowered.api.util.Builder<LoadOptions, Builder> {

            /**
             * Appends a get operation to this option
             * which will attempt to find an already
             * loaded instance.
             *
             * @return This builder, for chaining
             */
            Builder.GetStep get();

            /**
             * Appends a load operation to this option
             * which will attempt to load an existing
             * world from the disk.
             *
             * @return This builder, for chaining
             */
            Builder.LoadStep load();

            /**
             * Appends a create operation to this option
             * which will attempt to create a new world
             * with the given {@link WorldArchetype}.
             *
             * @param worldArchetype The archetype to use for world creation
             * @return This builder, for chaining
             */
            Builder.CreateStep create(WorldArchetype worldArchetype);

            interface GetStep extends Builder {

                GetStep getCallback(Consumer<ServerWorldProperties> getCallback);
            }

            interface LoadStep extends Builder {

                /**
                 * Sets the {@link WorldArchetype} to use instead of the
                 * one that was persisted on the disk.
                 *
                 * <p><strong>Note:</strong> This may impact world generation,
                 * causing new terrain to not blend seamlessly with existing terrain.
                 * Additionally, the world will be saved with the new {@link WorldArchetype}.</p>
                 *
                 * @param worldArchetype The new archetype
                 * @return This builder, for chaining
                 */
                LoadStep overrideWorldArchetype(WorldArchetype worldArchetype);

                /**
                 * Sets the {@link WorldArchetype} that will be used as fallback
                 * in case no valid archetype could be determined.
                 *
                 * <p><strong>Note:</strong> This may impact world generation,
                 * causing new terrain to not blend seamlessly with existing terrain.
                 * Additionally, the world will be saved with the new {@link WorldArchetype}.</p>
                 *
                 * @param worldArchetype The archetype to use as fallback
                 * @return This builder, for chaining
                 */
                LoadStep fallbackWorldArchetype(WorldArchetype worldArchetype);

                LoadStep loadCallback(Consumer<ServerWorldProperties> loadCallback);
            }

            interface CreateStep extends Builder {

                CreateStep createCallback(Consumer<ServerWorldProperties> initializeCallback);
            }
        }
    }
}
