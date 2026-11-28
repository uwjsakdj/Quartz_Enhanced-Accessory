package com.uwjsakdj.quartz_enhanced_accessory.registry;

import com.uwjsakdj.quartz_enhanced_accessory.QuartzEnhancedAccessory;
import com.uwjsakdj.quartz_enhanced_accessory.item.*;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, QuartzEnhancedAccessory.MODID);

    public static final RegistryObject<Item> RESONANCE_PENDANT =
            ITEMS.register("resonance_pendant",
                    () -> new ResonancePendantItem(new Item.Properties().stacksTo(1)));

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}