package com.jomlom.shulkerandbundlecrafting.container;

import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class CarriedContainers {

    public static List<Container> of(Container inventory) {
        List<Container> containers = new ArrayList<>();
        containers.add(inventory);
        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = inventory.getItem(i);
            if (ShulkerBoxContainer.isShulkerBox(stack)) {
                containers.add(new ShulkerBoxContainer(stack));
            } else if (BundleContainer.isBundle(stack)) {
                containers.add(BundleContainer.of(stack));
            }
        }
        return containers;
    }
}
