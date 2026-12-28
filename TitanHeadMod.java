package com.juggy.titan;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.Equippable;

public class TitanHeadMod implements ModInitializer {
    @Override
    public void onInitialize() {
        Identifier id = Identifier.fromNamespaceAndPath("titanhead", "titan_head");
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        Item head = Registry.register(BuiltInRegistries.ITEM, key, new Item(new Item.Properties().setId(key)
                .stacksTo(1).rarity(Rarity.EPIC).fireResistant()
                .component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).build())));
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath("titanhead", "tab"),
                FabricCreativeModeTab.builder()
                        .title(Component.translatable("itemGroup.titanhead"))
                        .icon(() -> new ItemStack(head))
                        .displayItems((params, output) -> output.accept(head))
                        .build());
    }
}
