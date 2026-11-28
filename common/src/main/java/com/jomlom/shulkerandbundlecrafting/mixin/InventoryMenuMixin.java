package com.jomlom.shulkerandbundlecrafting.mixin;

import com.jomlom.recipebookaccess.api.RecipeBookInventoryProvider;
import com.jomlom.shulkerandbundlecrafting.container.CarriedContainers;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(InventoryMenu.class)
public abstract class InventoryMenuMixin implements RecipeBookInventoryProvider {

    @Shadow @Final private Player owner;

    @Override
    public List<Container> getInventoriesForAutofill() {
        return CarriedContainers.of(owner.getInventory());
    }
}
