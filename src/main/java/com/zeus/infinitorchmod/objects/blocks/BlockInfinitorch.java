package com.zeus.infinitorchmod.objects.blocks;

import com.zeus.infinitorchmod.Main;
import com.zeus.infinitorchmod.util.interfaces.IHasModel;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

import java.util.Collections;
import java.util.List;

public class BlockInfinitorch extends BlockTorch implements IHasModel {

    public BlockInfinitorch(String name) {
        setRegistryName(name);
        setUnlocalizedName(name);
        setLightLevel(0.9375F);
    }

    @Override
    public List<ItemStack> getDrops(IBlockAccess world, BlockPos pos,
                                    IBlockState state, int fortune) {
        return Collections.emptyList();
    }

    @Override
    public void registerModels() {
        Main.proxy.registerItemRenderer(Item.getItemFromBlock(this), 0, "inventory");
    }

}
