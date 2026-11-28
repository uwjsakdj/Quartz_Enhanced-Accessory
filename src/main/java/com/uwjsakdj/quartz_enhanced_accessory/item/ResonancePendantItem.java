package com.uwjsakdj.quartz_enhanced_accessory.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;

public class ResonancePendantItem extends Item implements ICurioItem {

    // 原版自然回血要求的饥饿值下限
    private static final int VANILLA_HEAL_FOOD_THRESHOLD = 18;

    // 缓慢回血间隔：200 tick = 10 秒回 1 点生命（0.5 心）
    private static final int SLOW_HEAL_INTERVAL = 200;

    public ResonancePendantItem(Properties properties) {
        super(properties);
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        // 只处理玩家实体
        if (!(slotContext.entity() instanceof Player player)) {
            return;
        }
        // 只在服务端处理，客户端调用不做任何事
        if (player.level().isClientSide()) {
            return;
        }

        // 原版自然回血是否生效：饥饿值 >= 18 且饱和度 > 0
        boolean vanillaHealingActive =
                player.getFoodData().getFoodLevel() >= VANILLA_HEAL_FOOD_THRESHOLD
                        && player.getFoodData().getSaturationLevel() > 0.0F;

        // 原版回血失效 + 未满血，才由吊坠缓慢回血
        if (!vanillaHealingActive && player.getHealth() < player.getMaxHealth()) {
            if (player.tickCount % SLOW_HEAL_INTERVAL == 0) {
                player.heal(1.0F); // 1.0F = 0.5 颗心
            }
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable("tooltip.quartz_enhanced_accessory.resonance_pendant.desc")
                .withStyle(ChatFormatting.BLUE));
    }
}