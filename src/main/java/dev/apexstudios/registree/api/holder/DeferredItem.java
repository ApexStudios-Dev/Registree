package dev.apexstudios.registree.api.holder;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class DeferredItem<TItem extends Item> extends ApexDeferredHolder<Item, TItem> {
    public DeferredItem(ResourceKey<Item> registryKey) {
        super(Registries.ITEM, registryKey);
    }

    public boolean is(ItemStack stack) {
        return stack.is(this);
    }
}
