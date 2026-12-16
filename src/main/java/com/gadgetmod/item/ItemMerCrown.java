package com.gadgetmod.item;

import com.gadgetmod.GadgetMod;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemMerCrown extends ItemArmor {

    public ItemMerCrown(String name, ItemArmor.ArmorMaterial material) {
        super(material, 0, EntityEquipmentSlot.HEAD);
        setRegistryName(GadgetMod.MODID, name);
        setUnlocalizedName(name);
        setCreativeTab(GadgetMod.TAB);
    }

    @Override
    public void onArmorTick(World world, EntityPlayer player, ItemStack stack) {
        if (!world.isRemote && world.getTotalWorldTime() % 40L == 0L) {
            player.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE, 100, 0, true, false));
            player.addPotionEffect(new PotionEffect(MobEffects.LUCK, 100, 0, true, false));
        }
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        tooltip.add(TextFormatting.GOLD + "Shahar hokimining toji");
        tooltip.add(TextFormatting.GRAY + "Kiyilganda: Himoya I + Omad I");
    }
}
