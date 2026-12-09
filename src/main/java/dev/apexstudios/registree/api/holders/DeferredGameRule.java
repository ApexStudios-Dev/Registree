package dev.apexstudios.registree.api.holders;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;

public class DeferredGameRule<TValue> extends ApexDeferredHolder<GameRule<?>, GameRule<TValue>> {
    public DeferredGameRule(Identifier registryName) {
        super(Registries.GAME_RULE, registryName);
    }
}
