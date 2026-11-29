package fr.nilshazouard.potagercraft.registry;

import fr.nilshazouard.potagercraft.PotagerCraft;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ModCreativeTabs {
    private ModCreativeTabs() {
    }

    public static final ResourceKey<CreativeModeTab> MAIN_TAB = ResourceKey
            .create(Registries.CREATIVE_MODE_TAB, PotagerCraft.id("main"));

    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, MAIN_TAB, CreativeModeTab
                .builder(CreativeModeTab.Row.TOP, 1)
                .title(Component.translatable("itemGroup.potagercraft.main"))
                .icon(() -> new ItemStack(ModItems.MARMITTE))
                .displayItems((parameters, output) -> {
                    output.accept(ModItems.MARMITTE);
                    for (Item seed : ModItems.seeds()) {
                        output.accept(seed);
                    }
                    for (Item vegetable : ModItems.vegetables()) {
                        output.accept(vegetable);
                    }
                    output.accept(ModItems.FROMAGE_FRAIS);
                    output.accept(ModItems.FROMAGE_AFFINE);
                    output.accept(ModItems.BLEU_DU_POTAGER);
                    output.accept(ModItems.PATE);
                    for (Item dish : ModItems.dishes()) {
                        output.accept(dish);
                    }
                })
                .build());
        PotagerCraft.LOGGER.info("PotagerCraft : onglet creatif enregistre");
    }
}
