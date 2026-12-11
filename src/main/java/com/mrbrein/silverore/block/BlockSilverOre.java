package com.mrbrein.silverore.block;

import com.mrbrein.silverore.SilverOre;
import net.minecraft.block.BlockOre;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;

public class BlockSilverOre extends BlockOre {
    public BlockSilverOre() {
        setRegistryName(SilverOre.MODID, "silver_ore");
        setUnlocalizedName(SilverOre.MODID + ".silver_ore");
        setHardness(3.0F);
        setResistance(5.0F);
        setSoundType(SoundType.STONE);
        setHarvestLevel("pickaxe", 2);
        setCreativeTab(CreativeTabs.BUILDING_BLOCKS);
    }
}
