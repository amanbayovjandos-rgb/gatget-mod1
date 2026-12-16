package com.gadgetmod.init;

import com.gadgetmod.GadgetMod;
import com.gadgetmod.item.ItemGadget;
import com.gadgetmod.item.ItemMerCrown;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = GadgetMod.MODID)
public class ModItems {

    public static final List<Item> ALL = new ArrayList<Item>();

    public static ItemArmor.ArmorMaterial CROWN_MATERIAL;

    public static Item IPHONE_DUO;
    public static Item IPHONE_18_PRO_MAX;
    public static Item IPHONE_18_PRO;
    public static Item IPHONE_17E;
    public static Item IPHONE_17_PRO_MAX;
    public static Item IPHONE_17_PRO;
    public static Item GALAXY_S24_ULTRA;
    public static Item ROUTER_BASIC;
    public static Item ROUTER_DUAL_BAND;
    public static Item ROUTER_GAMING;
    public static Item MER_TOJI;
    public static Item ICON;

    private static Item add(Item item) {
        ALL.add(item);
        return item;
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        // helmet = last value in the reduction array (boots, leggings, chestplate, helmet)
        CROWN_MATERIAL = EnumHelper.addArmorMaterial("MER_TOJI", GadgetMod.MODID + ":mer_toji",
                33, new int[]{2, 5, 6, 3}, 25, SoundEvents.ITEM_ARMOR_EQUIP_GOLD, 2.0F);
        if (CROWN_MATERIAL != null) {
            CROWN_MATERIAL.setRepairItem(new ItemStack(Items.GOLD_INGOT));
        }

        IPHONE_DUO = add(new ItemGadget("iphone_duo", ItemGadget.Kind.PHONE, 0, "Apple - birinchi buklanadigan iPhone", "Chiqqan: 2026-yil 23-oktabr"));
        IPHONE_18_PRO_MAX = add(new ItemGadget("iphone_18_pro_max", ItemGadget.Kind.PHONE, 0, "Apple - eng yangi flagman", "Chiqqan: 2026-yil 18-sentabr"));
        IPHONE_18_PRO = add(new ItemGadget("iphone_18_pro", ItemGadget.Kind.PHONE, 0, "Apple - eng yangi Pro", "Chiqqan: 2026-yil 18-sentabr"));
        IPHONE_17E = add(new ItemGadget("iphone_17e", ItemGadget.Kind.PHONE, 0, "Apple - arzon model", "Chiqqan: 2026-yil 11-mart"));
        IPHONE_17_PRO_MAX = add(new ItemGadget("iphone_17_pro_max", ItemGadget.Kind.PHONE, 0, "Apple", "Chiqqan: 2025-yil 19-sentabr"));
        IPHONE_17_PRO = add(new ItemGadget("iphone_17_pro", ItemGadget.Kind.PHONE, 0, "Apple", "Chiqqan: 2025-yil 19-sentabr"));
        GALAXY_S24_ULTRA = add(new ItemGadget("galaxy_s24_ultra", ItemGadget.Kind.PHONE, 0, "Samsung - titan korpus, S Pen", "Chiqqan: 2024-yil yanvar"));
        ROUTER_BASIC = add(new ItemGadget("router_basic", ItemGadget.Kind.ROUTER, 0, "Oddiy Wi-Fi router", "O'ng tugma: Tezlik I (30 soniya)"));
        ROUTER_DUAL_BAND = add(new ItemGadget("router_dual_band", ItemGadget.Kind.ROUTER, 0, "Ikki chastotali router", "O'ng tugma: Tezlik I (30 soniya)"));
        ROUTER_GAMING = add(new ItemGadget("router_gaming", ItemGadget.Kind.ROUTER, 1, "Gaming router - eng kuchli signal", "O'ng tugma: Tezlik I (30 soniya)"));
        MER_TOJI = add(new ItemMerCrown("mer_toji", CROWN_MATERIAL));
        ICON = IPHONE_18_PRO_MAX;

        for (Item item : ALL) {
            event.getRegistry().register(item);
        }
    }
}
