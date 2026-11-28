package com.uwjsakdj.quartz_enhanced_accessory;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = QuartzEnhancedAccessory.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    // 后续在这里 define 配置项

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}