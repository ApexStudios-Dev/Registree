package dev.apexstudios.registree.api.holders;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.display.RecipeDisplay;

public class DeferredRecipeDisplay<TDisplay extends RecipeDisplay> extends ApexDeferredHolder<RecipeDisplay.Type<?>, RecipeDisplay.Type<TDisplay>> {
    public DeferredRecipeDisplay(Identifier registryName) {
        super(Registries.RECIPE_DISPLAY, registryName);
    }
}
