package fr.nilshazouard.potagercraft.registry;

import java.util.function.Function;

import fr.nilshazouard.potagercraft.PotagerCraft;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public final class ModItems {
    private ModItems() {
    }

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, PotagerCraft.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
    }

    private static Item register(String name, Item.Properties properties) {
        return register(name, Item::new, properties);
    }

    private static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
    }

    private static Consumable consumable(MobEffectInstance... effects) {
        Consumable.Builder builder = Consumable.builder();
        for (MobEffectInstance effect : effects) {
            builder.onConsume(new ApplyStatusEffectsConsumeEffect(effect));
        }
        return builder.build();
    }

    private static Item edible(String name, int nutrition, float saturation, MobEffectInstance... effects) {
        if (effects.length == 0) {
            return register(name, new Item.Properties().food(food(nutrition, saturation)));
        }
        return register(name, new Item.Properties().food(food(nutrition, saturation), consumable(effects)));
    }

    public static final Item TOMATE = edible("tomate", 2, 0.3F, new MobEffectInstance(MobEffects.REGENERATION, 100, 0));
    public static final Item OIGNON = edible("oignon", 2, 0.6F);
    public static final Item AUBERGINE = edible("aubergine", 2, 0.8F);
    public static final Item COURGETTE = edible("courgette", 2, 0.3F, new MobEffectInstance(MobEffects.SPEED, 100, 0));
    public static final Item POIREAU = edible("poireau", 2, 0.3F, new MobEffectInstance(MobEffects.ABSORPTION, 300, 0));
    public static final Item RADIS = edible("radis", 2, 0.3F, new MobEffectInstance(MobEffects.HASTE, 200, 0));
    public static final Item CHOU = edible("chou", 2, 0.3F, new MobEffectInstance(MobEffects.RESISTANCE, 100, 0));
    public static final Item PIMENT = edible("piment", 2, 0.2F, new MobEffectInstance(MobEffects.STRENGTH, 200, 0));
    public static final Item PATATE_DOUCE = edible("patate_douce", 3, 0.6F, new MobEffectInstance(MobEffects.REGENERATION, 100, 0));
    public static final Item ASPERGE = edible("asperge", 2, 0.3F, new MobEffectInstance(MobEffects.JUMP_BOOST, 200, 0));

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

    public static final Item FROMAGE_FRAIS = edible("fromage_frais", 4, 0.6F);
    public static final Item FROMAGE_AFFINE = edible("fromage_affine", 6, 0.8F, new MobEffectInstance(MobEffects.ABSORPTION, 600, 0));
    public static final Item BLEU_DU_POTAGER = register("bleu_du_potager", new Item.Properties()
            .food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.8F).alwaysEdible().build(),
                    consumable(new MobEffectInstance(MobEffects.REGENERATION, 400, 0))));

    public static final Item PATE = register("pate", new Item.Properties());

    public static final Item SOUP_LEGUMES = edible("soupe_legumes", 6, 0.6F, new MobEffectInstance(MobEffects.REGENERATION, 600, 0));
    public static final Item RATATOUILLE = edible("ratatouille", 8, 0.8F);
    public static final Item RAGOUT_PATATE_DOUCE = edible("ragout_patate_douce", 8, 0.8F, new MobEffectInstance(MobEffects.ABSORPTION, 600, 1));
    public static final Item VELOUTE_POIREAU = edible("veloute_poireau", 7, 0.7F, new MobEffectInstance(MobEffects.RESISTANCE, 400, 0));
    public static final Item SALADE_CHOU = edible("salade_chou", 6, 0.6F, new MobEffectInstance(MobEffects.SPEED, 600, 0));
    public static final Item SOUP_PIMENT = edible("soupe_piment", 6, 0.6F, new MobEffectInstance(MobEffects.STRENGTH, 600, 1));
    public static final Item GRATIN_ASPERGES = edible("gratin_asperges", 8, 0.8F, new MobEffectInstance(MobEffects.JUMP_BOOST, 1200, 0));
    public static final Item PUREE_RADIS = edible("puree_radis", 7, 0.7F, new MobEffectInstance(MobEffects.HASTE, 1200, 0));
    public static final Item BROCHETTE_GRILLEE = edible("brochette_grillee", 8, 0.8F,
            new MobEffectInstance(MobEffects.SPEED, 200, 0), new MobEffectInstance(MobEffects.REGENERATION, 200, 0));
    public static final Item OMELETTE_POTAGER = edible("omelette_potager", 8, 0.8F);
    public static final Item TARTE_FERMIER = edible("tarte_fermier", 10, 0.8F, new MobEffectInstance(MobEffects.REGENERATION, 400, 1));
    public static final Item CHILI_VEGETARIEN = edible("chili_vegetarien", 9, 0.9F,
            new MobEffectInstance(MobEffects.STRENGTH, 600, 0), new MobEffectInstance(MobEffects.REGENERATION, 600, 0));
    public static final Item FONDUE_POTAGER = edible("fondue_potager", 9, 0.9F, new MobEffectInstance(MobEffects.RESISTANCE, 600, 1));
    public static final Item PIZZA_VEGE = edible("pizza_vege", 10, 0.9F, new MobEffectInstance(MobEffects.REGENERATION, 400, 0));
    public static final Item QUICHE_ASPERGES = edible("quiche_asperges", 9, 0.8F, new MobEffectInstance(MobEffects.ABSORPTION, 600, 1));
    public static final Item CROQUE_POTAGER = edible("croque_potager", 8, 0.7F, new MobEffectInstance(MobEffects.SPEED, 400, 0));
    public static final Item SALADE_COMPOSEE = edible("salade_composee", 5, 0.5F);
    public static final Item FRITES_PATATE_DOUCE = edible("frites_patate_douce", 7, 0.6F, new MobEffectInstance(MobEffects.SPEED, 300, 0));
    public static final Item SANDWICH_FERMIER = edible("sandwich_fermier", 8, 0.8F);
    public static final Item FESTIN_MOISSONS = edible("festin_moissons", 12, 1.0F,
            new MobEffectInstance(MobEffects.REGENERATION, 600, 1), new MobEffectInstance(MobEffects.STRENGTH, 600, 0),
            new MobEffectInstance(MobEffects.SPEED, 600, 0), new MobEffectInstance(MobEffects.ABSORPTION, 600, 1));

    public static final Item MARMITTE = registerBlockItem("marmitte", ModBlocks.MARMITTE);

    private static Item registerBlockItem(String name, net.minecraft.world.level.block.Block block) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, PotagerCraft.id(name));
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
