package fr.nilshazouard.potagercraft;

import fr.nilshazouard.potagercraft.registry.ModBlockEntities;
import fr.nilshazouard.potagercraft.registry.ModBlocks;
import fr.nilshazouard.potagercraft.registry.ModCreativeTabs;
import fr.nilshazouard.potagercraft.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PotagerCraft implements ModInitializer {
    public static final String MOD_ID = "potagercraft";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.register();
        ModBlockEntities.register();
        ModItems.register();
        ModCreativeTabs.register();
        MarmitteRecipes.register();
        LOGGER.info("PotagerCraft charge : 10 legumes, 3 fromages, 20 plats. Bon appetit !");
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
