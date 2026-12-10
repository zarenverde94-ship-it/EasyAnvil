package com.custom;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Iterator;

public class EasyAnvil extends JavaPlugin {

    @Override
    public void onEnable() {
        removeVanillaAnvilRecipe();
        addEasyAnvilRecipe();
        getLogger().info("EasyAnvil enabled! Anvils now cost 3 Iron Ingots.");
    }

    private void removeVanillaAnvilRecipe() {
        Iterator<Recipe> it = Bukkit.recipeIterator();
        while (it.hasNext()) {
            Recipe recipe = it.next();
            if (recipe != null && recipe.getResult().getType() == Material.ANVIL) {
                it.remove();
            }
        }
    }

    private void addEasyAnvilRecipe() {
        ItemStack anvil = new ItemStack(Material.ANVIL);
        NamespacedKey key = new NamespacedKey(this, "easy_anvil");
        ShapedRecipe recipe = new ShapedRecipe(key, anvil);

        // 3 Iron Ingots in a horizontal row (works in top, middle, or bottom row)
        recipe.shape("III");
        recipe.setIngredient('I', Material.IRON_INGOT);

        Bukkit.addRecipe(recipe);
    }
}
