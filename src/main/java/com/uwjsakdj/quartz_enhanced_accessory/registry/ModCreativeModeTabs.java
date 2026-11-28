package com.uwjsakdj.quartz_enhanced_accessory.registry;

import com.uwjsakdj.quartz_enhanced_accessory.QuartzEnhancedAccessory;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, QuartzEnhancedAccessory.MODID);


    public static final RegistryObject<CreativeModeTab> ACCESSORY_TAB =
            TABS.register("accessory_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + QuartzEnhancedAccessory.MODID))
                    .icon(() -> ModItems.RESONANCE_PENDANT.get().getDefaultInstance())
                    .displayItems((params, output) -> {

                        output.accept(ModItems.RESONANCE_PENDANT.get());

                    })
                    .build());

    public static void register(IEventBus modEventBus) {
        TABS.register(modEventBus);
    }
}