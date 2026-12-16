package com.gadgetmod;

import com.gadgetmod.init.ModItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = GadgetMod.MODID, name = GadgetMod.NAME, version = GadgetMod.VERSION, acceptedMinecraftVersions = "[1.12.2]")
public class GadgetMod {
    public static final String MODID = "gadgetmod";
    public static final String NAME = "Gadget Mod";
    public static final String VERSION = "1.0.0";

    public static final CreativeTabs TAB = new CreativeTabs(MODID) {
        @Override
        public ItemStack getTabIconItem() {
            if (ModItems.ICON != null) {
                return new ItemStack(ModItems.ICON);
            }
            return new ItemStack(Items.DIAMOND);
        }
    };
}
