package dev.apexstudios.registree.api.holders;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.Fluid;

public class DeferredFluid<TFluid extends Fluid> extends ApexDeferredHolder<Fluid, TFluid> {
    public DeferredFluid(Identifier registryName) {
        super(Registries.FLUID, registryName);
    }
}
