package dev.apexstudios.registree.api.holders;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class DeferredBlockEntityType<TBlockEntity extends BlockEntity> extends ApexDeferredHolder<BlockEntityType<?>, BlockEntityType<TBlockEntity>> {
    public DeferredBlockEntityType(Identifier registryName) {
        super(Registries.BLOCK_ENTITY_TYPE, registryName);
    }
}
