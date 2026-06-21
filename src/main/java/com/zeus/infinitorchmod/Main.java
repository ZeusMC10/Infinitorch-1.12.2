package com.zeus.infinitorchmod;

import com.zeus.infinitorchmod.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = Main.MOD_ID, name = Main.NAME, version = Main.VERSION)
public class Main
{
    public static final String MOD_ID = "infinitorchmod";
    public static final String NAME = "Infinitorch";
    public static final String VERSION = "1.0";
    public static final String CLIENT_PROXY_CLASS = "com.zeus.infinitorchmod.proxy.ClientProxy";
    public static final String COMMON_PROXY_CLASS = "com.zeus.infinitorchmod.proxy.CommonProxy";

    @Instance
    public static Main instance;

    @SidedProxy(clientSide = Main.CLIENT_PROXY_CLASS, serverSide = Main.COMMON_PROXY_CLASS)
    public static CommonProxy proxy;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {

    }

    @EventHandler
    public void init(FMLInitializationEvent event) {

    }

    @EventHandler
    public void postInit(FMLPostInitializationEvent event) {

    }
}