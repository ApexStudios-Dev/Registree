package dev.apexstudios.registree.api.holders;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.DeferredHolder;

// Simple wrapper to ensure all keys are created against the given registryType
public class ApexDeferredHolder<TRegistry, TValue extends TRegistry> extends DeferredHolder<TRegistry, TValue> {
    public ApexDeferredHolder(ResourceKey<? extends Registry<TRegistry>> registryType, Identifier registryName) {
        super(registryType, ResourceKey.create(registryType, registryName));
    }
}
