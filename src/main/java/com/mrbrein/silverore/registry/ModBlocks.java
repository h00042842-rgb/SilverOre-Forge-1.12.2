package com.mrbrein.silverore.registry;

import com.mrbrein.silverore.SilverOre;
import com.mrbrein.silverore.block.BlockSilverOre;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = SilverOre.MODID)
public final class ModBlocks {
    public static final BlockSilverOre SILVER_ORE = new BlockSilverOre();

    private ModBlocks() {
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().register(SILVER_ORE);
    }
}
