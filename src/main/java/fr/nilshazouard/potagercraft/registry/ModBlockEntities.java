package fr.nilshazouard.potagercraft.registry;

import java.util.Set;

import fr.nilshazouard.potagercraft.PotagerCraft;
import fr.nilshazouard.potagercraft.block.entity.MarmitteBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class ModBlockEntities {
    private ModBlockEntities() {
    }

    public static final BlockEntityType<MarmitteBlockEntity> MARMITTE = new BlockEntityType<>(
            MarmitteBlockEntity::new, Set.of(ModBlocks.MARMITTE));

    public static void register() {
        Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, PotagerCraft.id("marmitte"), MARMITTE);
        PotagerCraft.LOGGER.info("PotagerCraft : block entities enregistres");
    }
}
