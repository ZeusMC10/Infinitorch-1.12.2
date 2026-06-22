package com.zeus.infinitorchmod.init;

import com.zeus.infinitorchmod.objects.items.ItemInfinitorch;
import net.minecraft.item.Item;
import java.util.ArrayList;
import java.util.List;

public class ItemInit {

    public static final List<Item> ITEMS = new ArrayList<Item>();

    public static final Item INFINITORCH = new ItemInfinitorch("infinitorch", BlockInit.BLOCK_INFINITORCH);
    static {ITEMS.add(INFINITORCH);}
}