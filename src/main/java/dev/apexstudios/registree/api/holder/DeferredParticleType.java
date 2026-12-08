package dev.apexstudios.registree.api.holder;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;

public final class DeferredParticleType<TParticle extends ParticleOptions, TParticleType extends ParticleType<TParticle>> extends ApexDeferredHolder<ParticleType<?>, TParticleType> {
    public DeferredParticleType(ResourceKey<ParticleType<?>> registryKey) {
        super(Registries.PARTICLE_TYPE, registryKey);
    }
}
