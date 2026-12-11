package com.mrbrein.silverore.registry;

import com.mrbrein.silverore.SilverOre;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = SilverOre.MODID)
public final class ModItems {
    public static final ItemBlock SILVER_ORE = new ItemBlock(ModBlocks.SILVER_ORE);

    static {
        SILVER_ORE.setRegistryName(SilverOre.MODID, "silver_ore");
    }

    private ModItems() {
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(SILVER_ORE);

        // Publish the ore before IC2 initializes its ore-processing recipes.
        OreDictionary.registerOre("oreSilver", new ItemStack(SILVER_ORE));
    }
}
