package com.mrbrein.silverore.world;

import com.mrbrein.silverore.config.ModConfig;
import com.mrbrein.silverore.registry.ModBlocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.fml.common.IWorldGenerator;

import java.util.Random;

public class SilverOreWorldGenerator implements IWorldGenerator {
    @Override
    public void generate(
            Random random,
            int chunkX,
            int chunkZ,
            World world,
            IChunkGenerator chunkGenerator,
            IChunkProvider chunkProvider
    ) {
        if (ModConfig.overworldOnly && world.provider.getDimension() != 0) {
            return;
        }

        if (ModConfig.veinsPerChunk <= 0) {
            return;
        }

        int minY = Math.max(0, Math.min(255, ModConfig.minHeight));
        int maxY = Math.max(minY + 1, Math.min(256, ModConfig.maxHeightExclusive));
        int minSize = Math.max(1, ModConfig.minVeinSize);
        int maxSize = Math.max(minSize, ModConfig.maxVeinSize);

        for (int attempt = 0; attempt < ModConfig.veinsPerChunk; attempt++) {
            int x = (chunkX << 4) + random.nextInt(16);
            int z = (chunkZ << 4) + random.nextInt(16);
            int y = minY + random.nextInt(maxY - minY);
            int veinSize = minSize + random.nextInt(maxSize - minSize + 1);

            WorldGenMinable generator = new WorldGenMinable(
                    ModBlocks.SILVER_ORE.getDefaultState(),
                    veinSize
            );
            generator.generate(world, random, new BlockPos(x, y, z));
        }
    }
}
