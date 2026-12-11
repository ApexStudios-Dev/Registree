package dev.apexstudios.registree.api.holder;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.fluids.FluidInstance;
import net.neoforged.neoforge.fluids.FluidStack;

public final class DeferredFluid<TFluid extends Fluid> extends ApexDeferredHolder<Fluid, TFluid> {
    public DeferredFluid(ResourceKey<Fluid> registryKey) {
        super(Registries.FLUID, registryKey);
    }

    public boolean is(FluidState fluidState) {
        return fluidState.is(value());
    }

    public boolean is(FluidStack stack) {
        return stack.is(this);
    }

    public FluidStack toStack(int amount) {
        return new FluidStack(this, amount);
    }

    public FluidStack toStack() {
        return toStack(FluidInstance.BUCKET_VOLUME);
    }
}
