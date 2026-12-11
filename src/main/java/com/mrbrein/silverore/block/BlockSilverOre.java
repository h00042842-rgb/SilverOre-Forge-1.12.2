package com.mrbrein.silverore.block;

import com.mrbrein.silverore.SilverOre;
import net.minecraft.block.BlockOre;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

import java.util.Set;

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

    @Override
    public boolean canHarvestBlock(IBlockAccess world, BlockPos pos, EntityPlayer player) {
        ItemStack heldTool = player.getHeldItemMainhand();

        if (!heldTool.isEmpty()) {
            ResourceLocation itemId = heldTool.getItem().getRegistryName();

            // Vanilla tools keep the iron-pickaxe requirement. Modded tools that
            // explicitly expose a Forge tool class are accepted, including
            // drills and tools that use a non-"pickaxe" tool class.
            if (itemId != null && !"minecraft".equals(itemId.getResourceDomain())) {
                Set<String> toolClasses = heldTool.getItem().getToolClasses(heldTool);
                if (toolClasses != null && !toolClasses.isEmpty()) {
                    return true;
                }
            }
        }

        return super.canHarvestBlock(world, pos, player);
    }
}
