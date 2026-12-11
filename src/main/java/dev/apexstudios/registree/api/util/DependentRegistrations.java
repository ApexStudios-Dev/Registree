package dev.apexstudios.registree.api.util;

import dev.apexstudios.registree.api.RegistrationFactory;
import dev.apexstudios.registree.api.Registree;
import java.util.function.Function;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.DeferredHolder;

public interface DependentRegistrations {
    static String getDependentId(Holder<?> required) {
        if(required instanceof DeferredHolder<?, ?> deferred) {
            return deferred.getId().getPath();
        }

        return required.key().identifier().getPath();
    }

    static <TRequired, TRegistry, TValue extends TRegistry> ResourceKey<TRegistry> register(
            Registree registree,
            ResourceKey<? extends Registry<TRegistry>> registryType,
            Holder<TRequired> required,
            RegistrationFactory<TRegistry, TValue> factory
    ) {
        return Registrations.register(
                registree,
                registryType,
                getDependentId(required),
                factory
        );
    }

    static <TRequired, TRegistry, TValue extends TRegistry, THolder extends DeferredHolder<TRegistry, TValue>> THolder registerForHolder(
            Registree registree,
            ResourceKey<? extends Registry<TRegistry>> registryType,
            Holder<TRequired> required,
            RegistrationFactory<TRegistry, TValue> factory,
            Function<Identifier, THolder> holderFactory
    ) {
        return holderFactory.apply(register(registree, registryType, required, factory).identifier());
    }

    static <TRequired, TRegistry, TValue extends TRegistry> DeferredHolder<TRegistry, TValue> registerForHolder(
            Registree registree,
            ResourceKey<? extends Registry<TRegistry>> registryType,
            Holder<TRequired> required,
            RegistrationFactory<TRegistry, TValue> factory
    ) {
        return registerForHolder(
                registree,
                registryType,
                required,
                factory,
                registryName -> DeferredHolder.create(registryType, registryName)
        );
    }
}
