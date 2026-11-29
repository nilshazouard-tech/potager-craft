package fr.nilshazouard.potagercraft;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import fr.nilshazouard.potagercraft.registry.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class MarmitteRecipes {
    public record MarmitteRecipe(List<Item> ingredients, ItemStack result) {
        public List<Item> sortedKey() {
            List<Item> key = new ArrayList<>(ingredients);
            key.sort((a, b) -> BuiltInRegistries.ITEM.getKey(a).toString()
                    .compareTo(BuiltInRegistries.ITEM.getKey(b).toString()));
            return key;
        }
    }

    private static final List<MarmitteRecipe> RECIPES = new ArrayList<>();

    private MarmitteRecipes() {
    }

    private static void recipe(ItemStack result, Item... ingredients) {
        RECIPES.add(new MarmitteRecipe(Arrays.asList(ingredients), result));
    }

    private static void recipe(Item result, Item... ingredients) {
        recipe(new ItemStack(result), ingredients);
    }

    public static void register() {
        if (!RECIPES.isEmpty()) {
            return;
        }

        recipe(ModItems.SOUP_LEGUMES, ModItems.TOMATE, ModItems.OIGNON, ModItems.COURGETTE);
        recipe(ModItems.SOUP_LEGUMES, ModItems.CHOU, ModItems.RADIS, ModItems.POIREAU);
        recipe(ModItems.SOUP_LEGUMES, ModItems.COURGETTE, ModItems.RADIS, ModItems.OIGNON);
        recipe(ModItems.RATATOUILLE, ModItems.AUBERGINE, ModItems.TOMATE, ModItems.COURGETTE);
        recipe(ModItems.RAGOUT_PATATE_DOUCE, ModItems.PATATE_DOUCE, ModItems.PATATE_DOUCE, ModItems.OIGNON);
        recipe(ModItems.VELOUTE_POIREAU, ModItems.POIREAU, ModItems.POIREAU, ModItems.OIGNON);
        recipe(ModItems.SALADE_CHOU, ModItems.CHOU, ModItems.CHOU, ModItems.RADIS);
        recipe(ModItems.SOUP_PIMENT, ModItems.PIMENT, ModItems.COURGETTE, ModItems.TOMATE);
        recipe(ModItems.GRATIN_ASPERGES, ModItems.ASPERGE, ModItems.ASPERGE, ModItems.FROMAGE_FRAIS);
        recipe(ModItems.PUREE_RADIS, ModItems.RADIS, ModItems.OIGNON, Items.POTATO);
        recipe(ModItems.BROCHETTE_GRILLEE, ModItems.COURGETTE, ModItems.OIGNON, ModItems.ASPERGE);
        recipe(ModItems.OMELETTE_POTAGER, ModItems.COURGETTE, ModItems.FROMAGE_FRAIS, Items.EGG);
        recipe(ModItems.TARTE_FERMIER, ModItems.PATE, ModItems.TOMATE, ModItems.CHOU);
        recipe(ModItems.CHILI_VEGETARIEN, ModItems.PIMENT, ModItems.PATATE_DOUCE, ModItems.OIGNON);
        recipe(ModItems.FONDUE_POTAGER, ModItems.FROMAGE_AFFINE, ModItems.FROMAGE_AFFINE, ModItems.OIGNON);
        recipe(ModItems.PIZZA_VEGE, ModItems.PATE, ModItems.TOMATE, ModItems.FROMAGE_AFFINE);
        recipe(ModItems.QUICHE_ASPERGES, ModItems.PATE, ModItems.ASPERGE, ModItems.FROMAGE_FRAIS);
        recipe(ModItems.CROQUE_POTAGER, ModItems.PATE, ModItems.FROMAGE_FRAIS, ModItems.COURGETTE);
        recipe(ModItems.SALADE_COMPOSEE, ModItems.RADIS, ModItems.TOMATE, ModItems.OIGNON);
        recipe(ModItems.FRITES_PATATE_DOUCE, ModItems.PATATE_DOUCE, ModItems.PATATE_DOUCE, ModItems.PIMENT);
        recipe(ModItems.SANDWICH_FERMIER, Items.BREAD, ModItems.TOMATE, ModItems.FROMAGE_FRAIS);
        recipe(ModItems.FESTIN_MOISSONS, ModItems.FROMAGE_AFFINE, ModItems.PATE, ModItems.ASPERGE);
    }

    public static Optional<MarmitteRecipe> match(List<Item> ingredients) {
        List<Item> key = new MarmitteRecipe(ingredients, ItemStack.EMPTY).sortedKey();
        return RECIPES.stream().filter(r -> r.sortedKey().equals(key)).findFirst();
    }

    public static List<MarmitteRecipe> all() {
        return RECIPES;
    }
}
