package dev.apexstudios.registree.api.holders;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class DeferredRecipeSerializer<TRecipe extends Recipe<?>> extends ApexDeferredHolder<RecipeSerializer<?>, RecipeSerializer<TRecipe>> {
    public DeferredRecipeSerializer(Identifier registryName) {
        super(Registries.RECIPE_SERIALIZER, registryName);
    }
}
