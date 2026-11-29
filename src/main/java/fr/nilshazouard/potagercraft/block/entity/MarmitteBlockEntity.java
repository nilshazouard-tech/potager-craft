package fr.nilshazouard.potagercraft.block.entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import fr.nilshazouard.potagercraft.MarmitteRecipes;
import fr.nilshazouard.potagercraft.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class MarmitteBlockEntity extends BlockEntity implements Container {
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

    public InteractionResult useWith(ItemStack stack, Player player) {
        ItemStack output = this.items.get(OUTPUT_SLOT);
        if (!output.isEmpty()) {
            if (!player.getInventory().add(output.copy())) {
                Containers.dropItemStack(this.level, this.worldPosition.getX() + 0.5,
                        this.worldPosition.getY() + 0.5, this.worldPosition.getZ() + 0.5, output.copy());
            }
            this.items.set(OUTPUT_SLOT, ItemStack.EMPTY);
            this.setChanged();
            return InteractionResult.SUCCESS_SERVER;
        }

        if (isAcceptedIngredient(stack)) {
            for (int slot = 0; slot < INGREDIENT_SLOTS; slot++) {
                if (this.items.get(slot).isEmpty()) {
                    this.items.set(slot, stack.split(1));
                    this.setChanged();
                    return InteractionResult.SUCCESS_SERVER;
                }
            }
            return InteractionResult.PASS;
        }

        if (isFuelItem(stack) && this.items.get(FUEL_SLOT).isEmpty()) {
            this.items.set(FUEL_SLOT, stack.split(1));
            this.setChanged();
            return InteractionResult.SUCCESS_SERVER;
        }

        return InteractionResult.PASS;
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

    private static boolean isFuelItem(ItemStack stack) {
        return stack.is(Items.COAL) || stack.is(Items.CHARCOAL) || stack.is(Items.BLAZE_ROD)
                || stack.is(Items.LAVA_BUCKET) || stack.is(Items.COAL_BLOCK)
                || stack.is(net.minecraft.tags.ItemTags.PLANKS) || stack.is(net.minecraft.tags.ItemTags.LOGS);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, MarmitteBlockEntity marmitte) {
        boolean wasLit = state.getValue(BlockStateProperties.LIT);

        ItemStack output = marmitte.items.get(OUTPUT_SLOT);
        if (!output.isEmpty()) {
            if (wasLit) {
                level.setBlock(pos, state.setValue(BlockStateProperties.LIT, Boolean.FALSE), Block.UPDATE_ALL, 512);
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
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, lit), Block.UPDATE_ALL, 512);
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
    public void setChanged() {
        super.setChanged();
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.items);
        output.putInt("CookTime", this.cookTime);
        output.putInt("FuelLeft", this.fuelLeft);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.items.clear();
        ContainerHelper.loadAllItems(input, this.items);
        this.cookTime = input.getIntOr("CookTime", 0);
        this.fuelLeft = input.getIntOr("FuelLeft", 0);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        super.preRemoveSideEffects(pos, state);
        if (this.level != null) {
            for (ItemStack stack : this.items) {
                if (!stack.isEmpty()) {
                    Containers.dropItemStack(this.level, pos.getX(), pos.getY(), pos.getZ(), stack);
                }
            }
        }
    }
}
