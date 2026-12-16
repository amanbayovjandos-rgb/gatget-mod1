package com.gadgetmod.item;

import com.gadgetmod.GadgetMod;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemGadget extends Item {

    public enum Kind { PHONE, ROUTER }

    private final Kind kind;
    private final int level;
    private final String[] info;

    public ItemGadget(String name, Kind kind, int level, String... info) {
        this.kind = kind;
        this.level = level;
        this.info = info;
        setRegistryName(GadgetMod.MODID, name);
        setUnlocalizedName(name);
        setCreativeTab(GadgetMod.TAB);
        setMaxStackSize(1);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        if (!world.isRemote) {
            if (kind == Kind.PHONE) {
                world.playSound(null, player.posX, player.posY, player.posZ,
                        SoundEvents.BLOCK_NOTE_PLING, SoundCategory.PLAYERS, 1.0F, 1.5F);
                player.sendStatusMessage(new TextComponentString(
                        TextFormatting.AQUA + stack.getDisplayName() + TextFormatting.WHITE + ": qo'ng'iroq qilinmoqda..."), true);
            } else {
                player.addPotionEffect(new PotionEffect(MobEffects.SPEED, 20 * 30, level));
                world.playSound(null, player.posX, player.posY, player.posZ,
                        SoundEvents.BLOCK_NOTE_CHIME, SoundCategory.PLAYERS, 1.0F, 1.2F);
                player.sendStatusMessage(new TextComponentString(
                        TextFormatting.GREEN + "Wi-Fi signal: kuchli! " + TextFormatting.WHITE + "Tezlik berildi."), true);
            }
        }
        player.getCooldownTracker().setCooldown(this, kind == Kind.PHONE ? 40 : 600);
        return new ActionResult<ItemStack>(EnumActionResult.SUCCESS, stack);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        for (String line : info) {
            tooltip.add(TextFormatting.GRAY + line);
        }
    }
}
