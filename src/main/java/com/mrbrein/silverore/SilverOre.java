package com.mrbrein.silverore;

import com.mrbrein.silverore.config.ModConfig;
import com.mrbrein.silverore.compat.SilverOreCompat;
import com.mrbrein.silverore.world.SilverOreWorldGenerator;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
        modid = SilverOre.MODID,
        name = SilverOre.NAME,
        version = SilverOre.VERSION,
        acceptedMinecraftVersions = "[1.12.2]",
        dependencies = "before:ic2"
)
public class SilverOre {
    public static final String MODID = "silverore";
    public static final String NAME = "Silver Ore";
    public static final String VERSION = "1.0.0";

    public static final Logger LOGGER = LogManager.getLogger(MODID);

    @Mod.Instance(MODID)
    public static SilverOre INSTANCE;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        ModConfig.load(event.getSuggestedConfigurationFile());
        GameRegistry.registerWorldGenerator(new SilverOreWorldGenerator(), 0);
        LOGGER.info("Silver Ore initialized for Minecraft 1.12.2.");
    }

    @Mod.EventHandler
    public void loadComplete(FMLLoadCompleteEvent event) {
        SilverOreCompat.registerFurnaceSmelting();
    }
}
