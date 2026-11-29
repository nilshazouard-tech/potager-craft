package fr.nilshazouard.potagercraft.registry;

import java.util.function.Function;

import fr.nilshazouard.potagercraft.PotagerCraft;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.RegistryKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public final class ModItems {
    private ModItems() {
    }

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        RegistryKey<Item> key = RegistryKey.create(Registries.ITEM, PotagerCraft.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
    }

    private static Item register(String name, Item.Properties properties) {
        return register(name, Item::new, properties);
    }

    private static FoodProperties food(int nutrition, float saturation, MobEffectInstance effect) {
        FoodProperties.Builder builder = new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation);
        if (effect != null) {
            builder.effect(() -> effect, 1.0F);
        }
        return builder.build();
    }

    private static Item vegetable(String name, int nutrition, float saturation, MobEffectInstance effect) {
        return register(name, new Item.Properties().food(food(nutrition, saturation, effect)));
    }

    private static Item dish(String name, int nutrition, float saturation, MobEffectInstance... effects) {
        FoodProperties.Builder builder = new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation);
        for (MobEffectInstance effect : effects) {
            builder.effect(() -> effect, 1.0F);
        }
        return register(name, new Item.Properties().food(builder.build()));
    }

    public static final Item TOMATE = vegetable("tomate", 2, 0.3F,
            new MobEffectInstance(MobEffects.REGENERATION, 100, 0));
    public static final Item OIGNON = vegetable("oignon", 2, 0.6F, null);
    public static final Item AUBERGINE = vegetable("aubergine", 2, 0.8F, null);
    public static final Item COURGETTE = vegetable("courgette", 2, 0.3F,
            new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0));
    public static final Item POIREAU = vegetable("poireau", 2, 0.3F,
            new MobEffectInstance(MobEffects.ABSORPTION, 300, 0));
    public static final Item RADIS = vegetable("radis", 2, 0.3F,
            new MobEffectInstance(MobEffects.DIG_SPEED, 200, 0));
    public static final Item CHOU = vegetable("chou", 2, 0.3F,
            new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 0));
    public static final Item PIMENT = vegetable("piment", 2, 0.2F,
            new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 0));
    public static final Item PATATE_DOUCE = vegetable("patate_douce", 3, 0.6F,
            new MobEffectInstance(MobEffects.REGENERATION, 100, 0));
    public static final Item ASPERGE = vegetable("asperge", 2, 0.3F,
            new MobEffectInstance(MobEffects.JUMP, 200, 0));

    public static final Item GRAINE_TOMATE = register("graine_tomate", new Item.Properties());
    public static final Item GRAINE_OIGNON = register("graine_oignon", new Item.Properties());
    public static final Item GRAINE_AUBERGINE = register("graine_aubergine", new Item.Properties());
    public static final Item GRAINE_COURGETTE = register("graine_courgette", new Item.Properties());
    public static final Item GRAINE_POIREAU = register("graine_poireau", new Item.Properties());
    public static final Item GRAINE_RADIS = register("graine_radis", new Item.Properties());
    public static final Item GRAINE_CHOU = register("graine_chou", new Item.Properties());
    public static final Item GRAINE_PIMENT = register("graine_piment", new Item.Properties());
    public static final Item GRAINE_PATATE_DOUCE = register("graine_patate_douce", new Item.Properties());
    public static final Item GRAINE_ASPERGE = register("graine_asperge", new Item.Properties());

    public static final Item FROMAGE_FRAIS = register("fromage_frais", new Item.Properties()
            .food(food(4, 0.6F, null)));
    public static final Item FROMAGE_AFFINE = register("fromage_affine", new Item.Properties()
            .food(food(6, 0.8F, new MobEffectInstance(MobEffects.ABSORPTION, 600, 0))));
    public static final Item BLEU_DU_POTAGER = register("bleu_du_potager", new Item.Properties()
            .food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.8F)
                    .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 400, 0), 1.0F)
                    .alwaysEdible()
                    .build()));

    public static final Item PATE = register("pate", new Item.Properties());

    public static final Item SOUP_LEGUMES = dish("soupe_legumes", 6, 0.6F,
            new MobEffectInstance(MobEffects.REGENERATION, 600, 0));
    public static final Item RATATOUILLE = dish("ratatouille", 8, 0.8F);
    public static final Item RAGOUT_PATATE_DOUCE = dish("ragout_patate_douce", 8, 0.8F,
            new MobEffectInstance(MobEffects.ABSORPTION, 600, 1));
    public static final Item VELOUTE_POIREAU = dish("veloute_poireau", 7, 0.7F,
            new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 400, 0));
    public static final Item SALADE_CHOU = dish("salade_chou", 6, 0.6F,
            new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0));
    public static final Item SOUP_PIMENT = dish("soupe_piment", 6, 0.6F,
            new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 1));
    public static final Item GRATIN_ASPERGES = dish("gratin_asperges", 8, 0.8F,
            new MobEffectInstance(MobEffects.JUMP, 1200, 0));
    public static final Item PUREE_RADIS = dish("puree_radis", 7, 0.7F,
            new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 0));
    public static final Item BROCHETTE_GRILLEE = dish("brochette_grillee", 8, 0.8F,
            new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 0),
            new MobEffectInstance(MobEffects.REGENERATION, 200, 0));
    public static final Item OMELETTE_POTAGER = dish("omelette_potager", 8, 0.8F);
    public static final Item TARTE_FERMIER = dish("tarte_fermier", 10, 0.8F,
            new MobEffectInstance(MobEffects.REGENERATION, 400, 1));
    public static final Item CHILI_VEGETARIEN = dish("chili_vegetarien", 9, 0.9F,
            new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0),
            new MobEffectInstance(MobEffects.REGENERATION, 600, 0));
    public static final Item FONDUE_POTAGER = dish("fondue_potager", 9, 0.9F,
            new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 1));
    public static final Item PIZZA_VEGE = dish("pizza_vege", 10, 0.9F,
            new MobEffectInstance(MobEffects.REGENERATION, 400, 0));
    public static final Item QUICHE_ASPERGES = dish("quiche_asperges", 9, 0.8F,
            new MobEffectInstance(MobEffects.ABSORPTION, 600, 1));
    public static final Item CROQUE_POTAGER = dish("croque_potager", 8, 0.7F,
            new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 400, 0));
    public static final Item SALADE_COMPOSEE = dish("salade_composee", 5, 0.5F);
    public static final Item FRITES_PATATE_DOUCE = dish("frites_patate_douce", 7, 0.6F,
            new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 0));
    public static final Item SANDWICH_FERMIER = dish("sandwich_fermier", 8, 0.8F);
    public static final Item FESTIN_MOISSONS = dish("festin_moissons", 12, 1.0F,
            new MobEffectInstance(MobEffects.REGENERATION, 600, 1),
            new MobEffectInstance(MobEffects.DAMAGE_BOOST, 600, 0),
            new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0),
            new MobEffectInstance(MobEffects.ABSORPTION, 600, 1));

    public static final Item MARMITTE = registerBlockItem("marmitte", ModBlocks.MARMITTE);

    private static Item registerBlockItem(String name, net.minecraft.world.level.block.Block block) {
        RegistryKey<Item> key = RegistryKey.create(Registries.ITEM, PotagerCraft.id(name));
        BlockItem item = new BlockItem(block, new Item.Properties().setId(key).useBlockDescriptionPrefix());
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void register() {
        PotagerCraft.LOGGER.info("PotagerCraft : items enregistres");
    }

    public static Item[] vegetables() {
        return new Item[] { TOMATE, OIGNON, AUBERGINE, COURGETTE, POIREAU, RADIS, CHOU, PIMENT, PATATE_DOUCE, ASPERGE };
    }

    public static Item[] seeds() {
        return new Item[] { GRAINE_TOMATE, GRAINE_OIGNON, GRAINE_AUBERGINE, GRAINE_COURGETTE, GRAINE_POIREAU,
                GRAINE_RADIS, GRAINE_CHOU, GRAINE_PIMENT, GRAINE_PATATE_DOUCE, GRAINE_ASPERGE };
    }

    public static Item[] dishes() {
        return new Item[] { SOUP_LEGUMES, RATATOUILLE, RAGOUT_PATATE_DOUCE, VELOUTE_POIREAU, SALADE_CHOU,
                SOUP_PIMENT, GRATIN_ASPERGES, PUREE_RADIS, BROCHETTE_GRILLEE, OMELETTE_POTAGER, TARTE_FERMIER,
                CHILI_VEGETARIEN, FONDUE_POTAGER, PIZZA_VEGE, QUICHE_ASPERGES, CROQUE_POTAGER, SALADE_COMPOSEE,
                FRITES_PATATE_DOUCE, SANDWICH_FERMIER, FESTIN_MOISSONS };
    }
}
