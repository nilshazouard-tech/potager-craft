package fr.nilshazouard.potagercraft.block.entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import fr.nilshazouard.potagercraft.MarmitteRecipes;
import fr.nilshazouard.potagercraft.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class MarmitteBlockEntity extends BlockEntity {
    public static final int COOK_TIME_TOTAL = 100;
    public static final int FUEL_BURN_TIME = 200;
    public static final int INGREDIENT_SLOTS = 3;
    public static final int FUEL_SLOT = 3;
    public static final int OUTPUT_SLOT = 4;

    private static Set<Item> acceptedIngredients;

    private final NonNullList<ItemStack> items = NonNullList.withSize(5, ItemStack.EMPTY);
    private int cookTime;
    private int fuelLeft;

    public MarmitteBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MARMITTE, pos, state);
    }

    public ItemInteractionResult useWith(ItemStack stack, Player player, InteractionHand hand) {
        ItemStack output = this.items.get(OUTPUT_SLOT);
        if (!output.isEmpty()) {
            if (!player.getInventory().add(output.copy())) {
                ItemEntity dropped = new ItemEntity(this.level, this.worldPosition.getX() + 0.5,
                        this.worldPosition.getY() + 0.5, this.worldPosition.getZ() + 0.5, output.copy());
                this.level.addFreshEntity(dropped);
            }
            this.items.set(OUTPUT_SLOT, ItemStack.EMPTY);
            this.setChanged();
            player.displayClientMessage(Component.translatable("message.potagercraft.marmitte.recupere",
                    output.getHoverName()), true);
            return ItemInteractionResult.sidedSuccess(this.level.isClientSide);
        }

        if (isAcceptedIngredient(stack)) {
            for (int slot = 0; slot < INGREDIENT_SLOTS; slot++) {
                if (this.items.get(slot).isEmpty()) {
                    this.items.set(slot, stack.split(1));
                    this.setChanged();
                    return ItemInteractionResult.sidedSuccess(this.level.isClientSide);
                }
            }
            player.displayClientMessage(Component.translatable("message.potagercraft.marmitte.pleine"), true);
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity.isFuel(stack)
                && this.items.get(FUEL_SLOT).isEmpty()) {
            this.items.set(FUEL_SLOT, stack.split(1));
            this.setChanged();
            return ItemInteractionResult.sidedSuccess(this.level.isClientSide);
        }

        if (stack.is(Items.BOWL)) {
            player.displayClientMessage(Component.translatable("message.potagercraft.marmitte.aucun_plat"), true);
            return ItemInteractionResult.CONSUME;
        }

        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    private static boolean isAcceptedIngredient(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        if (acceptedIngredients == null) {
            acceptedIngredients = new HashSet<>();
            for (MarmitteRecipes.MarmitteRecipe recipe : MarmitteRecipes.all()) {
                acceptedIngredients.addAll(recipe.ingredients());
            }
        }
        return acceptedIngredients.contains(stack.getItem());
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, MarmitteBlockEntity marmitte) {
        boolean wasLit = state.getValue(BlockStateProperties.LIT);

        ItemStack output = marmitte.items.get(OUTPUT_SLOT);
        if (!output.isEmpty()) {
            if (wasLit) {
                level.setBlock(pos, state.setValue(BlockStateProperties.LIT, Boolean.FALSE), Block.UPDATE_ALL);
            }
            return;
        }

        List<Item> ingredients = new ArrayList<>();
        boolean full = true;
        for (int slot = 0; slot < INGREDIENT_SLOTS; slot++) {
            ItemStack slotStack = marmitte.items.get(slot);
            if (slotStack.isEmpty()) {
                full = false;
                break;
            }
            ingredients.add(slotStack.getItem());
        }

        boolean canCook = full && MarmitteRecipes.match(ingredients).isPresent();

        if (canCook && marmitte.fuelLeft <= 0 && !marmitte.items.get(FUEL_SLOT).isEmpty()) {
            marmitte.items.set(FUEL_SLOT, ItemStack.EMPTY);
            marmitte.fuelLeft = FUEL_BURN_TIME;
            marmitte.setChanged();
        }

        boolean lit = false;
        if (canCook && marmitte.fuelLeft > 0) {
            lit = true;
            marmitte.cookTime++;
            marmitte.fuelLeft--;
            if (marmitte.cookTime >= COOK_TIME_TOTAL) {
                MarmitteRecipes.MarmitteRecipe recipe = MarmitteRecipes.match(ingredients).orElseThrow();
                marmitte.items.set(OUTPUT_SLOT, recipe.result().copy());
                for (int slot = 0; slot < INGREDIENT_SLOTS; slot++) {
                    marmitte.items.set(slot, ItemStack.EMPTY);
                }
                marmitte.cookTime = 0;
            }
            marmitte.setChanged();
        } else if (marmitte.cookTime != 0) {
            marmitte.cookTime = 0;
            marmitte.setChanged();
        }

        if (lit != wasLit) {
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, lit), Block.UPDATE_ALL);
        }
    }

    @Override
    public int getContainerSize() {
        return this.items.size();
    }

    @Override
    public boolean isEmpty() {
        for (ItemStack stack : this.items) {
            if (!stack.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack getItem(int slot) {
        return this.items.get(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        ItemStack result = ContainerHelper.removeItem(this.items, slot, amount);
        if (!result.isEmpty()) {
            this.setChanged();
        }
        return result;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(this.items, slot);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        this.items.set(slot, stack);
        if (stack.getCount() > this.getMaxStackSize()) {
            stack.setCount(this.getMaxStackSize());
        }
        this.setChanged();
    }

    @Override
    public void clearContent() {
        this.items.clear();
        this.setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return this.level != null
                && player.distanceToSqr(this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.5,
                        this.worldPosition.getZ() + 0.5) <= 64.0;
    }

    @Override
    protected void setChanged() {
        super.setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        ContainerHelper.saveAllItems(tag, this.items, true);
        tag.putInt("CookTime", this.cookTime);
        tag.putInt("FuelLeft", this.fuelLeft);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.items.clear();
        ContainerHelper.loadAllItems(tag, this.items);
        this.cookTime = tag.getInt("CookTime");
        this.fuelLeft = tag.getInt("FuelLeft");
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        if (this.level != null) {
            for (ItemStack stack : this.items) {
                if (!stack.isEmpty()) {
                    Containers.dropItemStack(this.level, this.worldPosition.getX(), this.worldPosition.getY(),
                            this.worldPosition.getZ(), stack);
                }
            }
        }
    }
}
