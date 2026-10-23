package dev.apexstudios.registree.api.util;

import dev.apexstudios.registree.api.Registree;
import java.util.function.Supplier;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;

public interface ClientRegistrations {
    static <TBlockEntity extends BlockEntity, TRenderState extends BlockEntityRenderState> void registerBlockEntityRendererProvider(
            Registree registree,
            DeferredHolder<BlockEntityType<?>, BlockEntityType<TBlockEntity>> blockEntityType,
            Supplier<BlockEntityRendererProvider<TBlockEntity, TRenderState>> factory
    ) {
        Registrations.register(
                registree,
                ClientRegistries.BLOCK_ENTITY_RENDERER,
                blockEntityType.getId().getPath(),
                factory
        );
    }

    static <TEntity extends Entity> void registerEntityRendererProvider(
            Registree registree,
            DeferredHolder<EntityType<?>, EntityType<TEntity>> entityType,
            Supplier<EntityRendererProvider<TEntity>> factory
    ) {
        Registrations.register(
                registree,
                ClientRegistries.ENTITY_RENDERER,
                entityType.getId().getPath(),
                factory
        );
    }
}
