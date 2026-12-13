package pl.megaman;
import net.minecraft.world.item.*;
import net.minecraft.world.entity.*;
public class MegaArmor extends ArmorItem {
 public MegaArmor(Type t){super(ArmorMaterials.IRON,t,new Item.Properties());}
 @Override public String getArmorTexture(ItemStack stack,Entity entity,EquipmentSlot slot,String type){return "megaman:textures/models/armor/mega_"+(stack.hasTag()?Math.max(0,Math.min(7,stack.getTag().getInt("mm_color"))):0)+"_layer_"+(slot==EquipmentSlot.LEGS?2:1)+".png";}
}
