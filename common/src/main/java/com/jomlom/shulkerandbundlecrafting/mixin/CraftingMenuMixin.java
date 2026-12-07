package com.jomlom.shulkerandbundlecrafting.mixin;

import com.jomlom.recipebookaccess.api.RecipeBookInventoryProvider;
import com.jomlom.shulkerandbundlecrafting.container.CarriedContainers;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingMenu;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(CraftingMenu.class)
public abstract class CraftingMenuMixin implements RecipeBookInventoryProvider {

    @Shadow @Final private Player player;

    @Override
    public List<Container> getInventoriesForAutofill() {
        return CarriedContainers.of(player.getInventory());
    }

    @Override
    public boolean persistentInventory() {
        return ((Object) this).getClass() != CraftingMenu.class;
    }
}
