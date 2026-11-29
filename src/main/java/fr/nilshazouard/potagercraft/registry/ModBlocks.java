package fr.nilshazouard.potagercraft.registry;

import fr.nilshazouard.potagercraft.PotagerCraft;
import fr.nilshazouard.potagercraft.block.MarmitteBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.RegistryKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {
    private ModBlocks() {
    }

    private static Block register(String name, BlockBehaviour.Properties properties) {
        RegistryKey<Block> key = RegistryKey.create(Registries.BLOCK, PotagerCraft.id(name));
        return Registry.register(BuiltInRegistries.BLOCK, key, new MarmitteBlock(properties.setId(key)));
    }

    public static final Block MARMITTE = register("marmitte",
            BlockBehaviour.Properties.of().strength(3.5F, 6.0F).sound(SoundType.METAL)
                    .requiresCorrectToolForDrops());

    public static void register() {
        PotagerCraft.LOGGER.info("PotagerCraft : blocs enregistres");
    }
}
