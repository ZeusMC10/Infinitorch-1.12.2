package com.zeus.infinitorchmod.objects.items;

import com.zeus.infinitorchmod.Main;
import com.zeus.infinitorchmod.util.interfaces.IHasModel;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ItemInfinitorch extends ItemBlock implements IHasModel {

    public ItemInfinitorch(String name, Block block) {
        super(block);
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

        EnumActionResult result = super.onItemUse(
                player, world, pos, hand,
                facing, hitX, hitY, hitZ
        );

        if (result == EnumActionResult.SUCCESS
                && !player.capabilities.isCreativeMode) {

            player.setHeldItem(hand, new ItemStack(this));
        }

        return result;
    }

    @Override
    public void registerModels() {
        Main.proxy.registerItemRenderer(this, 0, "inventory");
    }
}