package com.mrbrein.silverore.compat;

import com.mrbrein.silverore.SilverOre;
import com.mrbrein.silverore.registry.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.oredict.OreDictionary;

import java.util.List;

public final class SilverOreCompat {
    private SilverOreCompat() {
    }

    public static void registerFurnaceSmelting() {
        ItemStack input = new ItemStack(ModItems.SILVER_ORE);
        if (!FurnaceRecipes.instance().getSmeltingResult(input).isEmpty()) {
            return;
        }

        ItemStack silverIngot = findSilverIngot();
        if (silverIngot.isEmpty()) {
            SilverOre.LOGGER.info(
                    "No ingotSilver Ore Dictionary entry was found; furnace smelting was not added."
            );
            return;
        }

        FurnaceRecipes.instance().addSmeltingRecipe(input, silverIngot, 0.7F);
        SilverOre.LOGGER.info(
                "Registered silver-ore furnace smelting to {}.",
                silverIngot.getItem().getRegistryName()
        );
    }

    private static ItemStack findSilverIngot() {
        List<ItemStack> ingots = OreDictionary.getOres("ingotSilver");

        if (Loader.isModLoaded("ic2")) {
            for (ItemStack candidate : ingots) {
                if (candidate.isEmpty()) {
                    continue;
                }

                ResourceLocation registryName = candidate.getItem().getRegistryName();
                if (registryName != null && "ic2".equals(registryName.getResourceDomain())) {
                    return candidate.copy();
                }
            }
        }

        for (ItemStack candidate : ingots) {
            if (!candidate.isEmpty()) {
                return candidate.copy();
            }
        }

        return ItemStack.EMPTY;
    }
}
