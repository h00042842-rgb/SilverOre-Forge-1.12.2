package com.mrbrein.silverore.config;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;

import java.io.File;

public final class ModConfig {
    private static Configuration configuration;

    public static boolean overworldOnly = true;
    public static int veinsPerChunk = 10;
    public static int minHeight = 0;
    public static int maxHeightExclusive = 64;
    public static int minVeinSize = 4;
    public static int maxVeinSize = 4;

    private ModConfig() {
    }

    public static void load(File configFile) {
        configuration = new Configuration(configFile);
        sync();
    }

    public static void sync() {
        if (configuration == null) {
            return;
        }

        configuration.load();

        overworldOnly = configuration.getBoolean(
                "overworldOnly",
                Configuration.CATEGORY_GENERAL,
                true,
                "If true, silver ore generates only in the Overworld."
        );

        Property veins = configuration.get(
                "veinsPerChunk",
                "worldgen",
                10,
                "Number of silver-ore generation attempts per chunk."
        );
        veins.setMinValue(0);
        veins.setMaxValue(64);

        Property minY = configuration.get(
                "minHeight",
                "worldgen",
                0,
                "Inclusive minimum generation height."
        );
        minY.setMinValue(0);
        minY.setMaxValue(255);
        minHeight = minY.getInt();

        Property maxY = configuration.get(
                "maxHeightExclusive",
                "worldgen",
                64,
                "Exclusive maximum generation height. A value of 64 allows Y=0 through Y=63."
        );
        maxY.setMinValue(1);
        maxY.setMaxValue(256);
        maxHeightExclusive = maxY.getInt();

        Property minSize = configuration.get(
                "minVeinSize",
                "worldgen",
                4,
                "Minimum target number of ore blocks in a vein."
        );
        minSize.setMinValue(1);
        minSize.setMaxValue(16);

        Property maxSize = configuration.get(
                "maxVeinSize",
                "worldgen",
                4,
                "Maximum target number of ore blocks in a vein."
        );
        maxSize.setMinValue(1);
        maxSize.setMaxValue(16);

        // Upgrade only the previous built-in defaults. Custom generation settings
        // are preserved.
        if ((veins.getInt() == 8 || veins.getInt() == 12)
                && minSize.getInt() == 1
                && maxSize.getInt() == 4) {
            veins.set(10);
            minSize.set(4);
        }

        veinsPerChunk = veins.getInt();
        minVeinSize = minSize.getInt();
        maxVeinSize = maxSize.getInt();

        if (maxHeightExclusive <= minHeight) {
            minHeight = 0;
            maxHeightExclusive = 64;
        }

        if (maxVeinSize < minVeinSize) {
            maxVeinSize = minVeinSize;
        }

        configuration.setCategoryComment(
                "worldgen",
                "Silver ore generation settings. Defaults are based on IC2 lead ore, with a modest frequency increase."
        );

        if (configuration.hasChanged()) {
            configuration.save();
        }
    }
}
