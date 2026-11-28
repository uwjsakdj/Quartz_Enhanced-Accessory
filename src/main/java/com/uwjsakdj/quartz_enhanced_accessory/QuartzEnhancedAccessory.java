package com.uwjsakdj.quartz_enhanced_accessory;

import com.mojang.logging.LogUtils;
import com.uwjsakdj.quartz_enhanced_accessory.registry.ModCreativeModeTabs;
import com.uwjsakdj.quartz_enhanced_accessory.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(QuartzEnhancedAccessory.MODID)
public class QuartzEnhancedAccessory
{
    public static final String MODID = "quartz_enhanced_accessory";
    public static final Logger LOGGER = LogUtils.getLogger();

    public QuartzEnhancedAccessory(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        ModItems.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);

        LOGGER.info("[{}] initialized", MODID);
    }
}