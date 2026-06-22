package com.zeus.infinitorchmod.init;

import com.zeus.infinitorchmod.objects.blocks.BlockInfinitorch;
import net.minecraft.block.Block;

import java.util.ArrayList;
import java.util.List;

public class BlockInit {

    public static final List<Block> BLOCKS = new ArrayList<Block>();

    public static final Block BLOCK_INFINITORCH = new BlockInfinitorch("block_infinitorch");
    static {BLOCKS.add(BLOCK_INFINITORCH);}

}