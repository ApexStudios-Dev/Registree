package dev.apexstudios.registree.api.util;

import dev.apexstudios.registree.api.RegistrationFactory;
import dev.apexstudios.registree.api.Registree;
import dev.apexstudios.registree.core.RegistreeImpl;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.DeferredHolder;

public interface Registrations {
    static <TRegistry> ResourceKey<TRegistry> register(
            Registree registree,
            ResourceKey<? extends Registry<TRegistry>> registryType,
            String identifier,
            RegistrationFactory<TRegistry, ? extends TRegistry> factory
    ) {
        RegistreeImpl.register(registree, registryType, identifier, factory);
        return registree.registryKey(registryType, identifier);
    }

    static <TRegistry, TValue extends TRegistry, THolder extends DeferredHolder<TRegistry, TValue>> THolder registerForHolder(
            Registree registree,
            ResourceKey<? extends Registry<TRegistry>> registryType,
            String identifier,
            RegistrationFactory<TRegistry, TValue> factory,
            Function<Identifier, THolder> holderFactory
    ) {
        return holderFactory.apply(register(registree, registryType, identifier, factory).identifier());
    }

    static <TRegistry, TValue extends TRegistry> DeferredHolder<TRegistry, TValue> registerForHolder(
            Registree registree,
            ResourceKey<? extends Registry<TRegistry>> registryType,
            String identifier,
            RegistrationFactory<TRegistry, TValue> factory
    ) {
        return Registrations.registerForHolder(registree, registryType, identifier, factory, registryKey -> DeferredHolder.create(registryType, registryKey));
    }
}
