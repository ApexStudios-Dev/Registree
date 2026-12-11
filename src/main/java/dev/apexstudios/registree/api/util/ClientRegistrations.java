package dev.apexstudios.registree.api.util;

import dev.apexstudios.registree.api.Registree;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;

public interface ClientRegistrations {
    static <TMenu extends AbstractContainerMenu, TScreen extends Screen & MenuAccess<TMenu>> ResourceKey<MenuScreens.ScreenConstructor<?, ?>> registerMenuScreen(
            Registree registree,
            DeferredHolder<MenuType<?>, MenuType<TMenu>> menuType,
            MenuScreens.ScreenConstructor<TMenu, TScreen> factory
    ) {
        return DependentRegistrations.register(
                registree,
                ClientRegistries.MENU_SCREEN,
                menuType,
                _ -> factory
        );
    }

    static <TBlockEntity extends BlockEntity, TRenderState extends BlockEntityRenderState> ResourceKey<BlockEntityRendererProvider<?, ?>> registerBlockEntityRendererProvider(
            Registree registree,
            DeferredHolder<BlockEntityType<?>, BlockEntityType<TBlockEntity>> blockEntityType,
            BlockEntityRendererProvider<TBlockEntity, TRenderState> factory
    ) {
        return DependentRegistrations.register(
                registree,
                ClientRegistries.BLOCK_ENTITY_RENDERER,
                blockEntityType,
                _ -> factory
        );
    }

    static <TEntity extends Entity> ResourceKey<EntityRendererProvider<?>> registerEntityRendererProvider(
            Registree registree,
            DeferredHolder<EntityType<?>, EntityType<TEntity>> entityType,
            EntityRendererProvider<TEntity> factory
    ) {
        return DependentRegistrations.register(
                registree,
                ClientRegistries.ENTITY_RENDERER,
                entityType,
                _ -> factory
        );
    }

    static <TParticleType extends ParticleType<TParticleOptions>, TParticleOptions extends ParticleOptions> ResourceKey<ParticleProvider<?>> registerParticleProvider(
            Registree registree,
            DeferredHolder<ParticleType<?>, TParticleType> particleType,
            ParticleProvider<TParticleOptions> factory
    ) {
        return DependentRegistrations.register(
                registree,
                ClientRegistries.PARTICLE_PROVIDER,
                particleType,
                _ -> factory
        );
    }

    static <TParticleType extends ParticleType<TParticleOptions>, TParticleOptions extends ParticleOptions> ResourceKey<ParticleProvider<?>> registerParticleProvider(
            Registree registree,
            DeferredHolder<ParticleType<?>, TParticleType> particleType,
            ParticleResources.SpriteParticleRegistration<TParticleOptions> factory
    ) {
        return DependentRegistrations.register(
                registree,
                ClientRegistries.PARTICLE_PROVIDER,
                particleType,
                _ -> ParticleResources.instantiateSpriteParticleRegistration(
                        particleType.value(),
                        factory
                )
        );
    }
}
