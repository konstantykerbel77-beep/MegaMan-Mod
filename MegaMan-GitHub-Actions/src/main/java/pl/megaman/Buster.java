package pl.megaman;
import net.minecraft.world.item.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.level.Level;
public class Buster extends Item {
 final int kind;
 public Buster(int k){super(new Item.Properties().stacksTo(1));kind=k;}
 @Override public InteractionResultHolder<ItemStack> use(Level l,Player p,InteractionHand h){
 ItemStack s=p.getItemInHand(h);
 if(!l.isClientSide){var shot=new Snowball(l,p);shot.setItem(new ItemStack(Items.SNOWBALL));shot.getPersistentData().putInt("mega_kind",kind+1);shot.shootFromRotation(p,p.getXRot(),p.getYRot(),0,1.8f,0);l.addFreshEntity(shot);}
 p.getCooldowns().addCooldown(this,kind==0?8:18);return InteractionResultHolder.sidedSuccess(s,l.isClientSide);
 }
}
