package dev.apexstudios.registree.api.holders;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public class DeferredMenuType<TMenu extends AbstractContainerMenu> extends ApexDeferredHolder<MenuType<?>, MenuType<TMenu>> {
    public DeferredMenuType(Identifier registryName) {
        super(Registries.MENU, registryName);
    }
}
