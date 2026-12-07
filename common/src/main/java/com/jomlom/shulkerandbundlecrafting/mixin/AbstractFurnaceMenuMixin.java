package com.jomlom.shulkerandbundlecrafting.mixin;

import com.jomlom.recipebookaccess.api.RecipeBookInventoryProvider;
import com.jomlom.shulkerandbundlecrafting.container.CarriedContainers;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AbstractFurnaceMenu;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

@Mixin(AbstractFurnaceMenu.class)
public abstract class AbstractFurnaceMenuMixin implements RecipeBookInventoryProvider {

    private static final int PLAYER_INVENTORY_START = 3;

    @Override
    public List<Container> getInventoriesForAutofill() {
        return CarriedContainers.of(((AbstractContainerMenu) (Object) this).getSlot(PLAYER_INVENTORY_START).container);
    }

    @Override
    public boolean persistentInventory() {
        return true;
    }
}
