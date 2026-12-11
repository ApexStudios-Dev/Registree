package dev.apexstudios.registree.api.holders;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;

public class DeferredDataComponentType<TValue> extends ApexDeferredHolder<DataComponentType<?>, DataComponentType<TValue>> {
    public DeferredDataComponentType(Identifier registryName) {
        super(Registries.DATA_COMPONENT_TYPE, registryName);
    }
}
