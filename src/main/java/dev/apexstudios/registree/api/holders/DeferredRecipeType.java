package dev.apexstudios.registree.api.holders;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;

public class DeferredRecipeType<TRecipe extends Recipe<?>> extends ApexDeferredHolder<RecipeType<?>, RecipeType<TRecipe>> {
    public DeferredRecipeType(Identifier registryName) {
        super(Registries.RECIPE_TYPE, registryName);
    }
}
