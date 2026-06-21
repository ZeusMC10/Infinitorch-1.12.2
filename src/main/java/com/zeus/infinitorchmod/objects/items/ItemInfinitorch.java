package com.zeus.infinitorchmod.objects.items;

import com.zeus.infinitorchmod.Main;
import com.zeus.infinitorchmod.util.interfaces.IHasModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemInfinitorch extends Item implements IHasModel {

    public ItemInfinitorch(String name) {
        setUnlocalizedName(name);
        setRegistryName(name);
        setMaxStackSize(1);
        setCreativeTab(CreativeTabs.MISC);
    }

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World world,
                                      BlockPos pos, EnumHand hand,
                                      EnumFacing facing,
                                      float hitX, float hitY, float hitZ) {

        ItemStack torchStack = new ItemStack(Item.getItemFromBlock(Blocks.TORCH));

        EnumActionResult result = torchStack.getItem().onItemUse(
                player, world, pos, hand, facing, hitX, hitY, hitZ
        );

        return result;
    }

    @Override
    public void registerModels() {
        Main.proxy.registerItemRenderer(this, 0, "inventory");
    }
}