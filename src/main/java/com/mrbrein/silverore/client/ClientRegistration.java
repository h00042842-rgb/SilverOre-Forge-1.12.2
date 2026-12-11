package com.mrbrein.silverore.client;

import com.mrbrein.silverore.SilverOre;
import com.mrbrein.silverore.registry.ModItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = SilverOre.MODID, value = Side.CLIENT)
public final class ClientRegistration {
    private ClientRegistration() {
    }

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation(
                ModItems.SILVER_ORE,
                0,
                new ModelResourceLocation(ModItems.SILVER_ORE.getRegistryName(), "inventory")
        );
    }
}
