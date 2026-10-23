package dev.apexstudios.registree.api.util;

import dev.apexstudios.registree.api.Registree;
import dev.apexstudios.registree.api.holders.DeferredFluid;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;

public interface FluidRegistrations {
    static <TFluid extends Fluid> DeferredFluid<TFluid> register(
            Registree registree,
            String identifier,
            Function<Fluid.Properties, TFluid> factory,
            UnaryOperator<Fluid.Properties> propertiesModifier
    ) {
        return Registrations.registerForHolder(
                registree,
                Registries.FLUID,
                identifier,
                () -> factory.apply(propertiesModifier.apply(Fluid.Properties.of())),
                DeferredFluid::new
        );
    }

    static <TFluid extends Fluid> DeferredFluid<TFluid> register(
            Registree registree,
            String identifier,
            Function<Fluid.Properties, TFluid> factory
    ) {
        return register(registree, identifier, factory, UnaryOperator.identity());
    }
}
