package pl.megaman;
import net.minecraft.world.item.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import net.minecraft.world.level.Level;
import net.minecraft.sounds.*;
public class Buster extends Item {
 final int kind;
 public Buster(int k){super(new Item.Properties().stacksTo(1));kind=k;}
 @Override public int getUseDuration(ItemStack s){return 72000;}
 @Override public UseAnim getUseAnimation(ItemStack s){return UseAnim.BOW;}
 @Override public InteractionResultHolder<ItemStack> use(Level l,Player p,InteractionHand h){ItemStack s=p.getItemInHand(h);if(kind==0 && p.isShiftKeyDown()){if(!l.isClientSide)Powers.next(p);return InteractionResultHolder.sidedSuccess(s,l.isClientSide);}if(kind==0){p.startUsingItem(h);if(!l.isClientSide && Powers.selected(p)==0)MegaSounds.play(p,"charge");return InteractionResultHolder.consume(s);}fire(l,p,false);return InteractionResultHolder.sidedSuccess(s,l.isClientSide);}
 @Override public void onUseTick(Level l,LivingEntity e,ItemStack s,int remaining){if(!l.isClientSide && e instanceof Player p && Powers.selected(p)==0){int elapsed=getUseDuration(s)-remaining;if(elapsed==40)MegaSounds.play(p,"charge_ready");if(elapsed>=40 && elapsed%4==0 && l instanceof net.minecraft.server.level.ServerLevel sl)sl.sendParticles(net.minecraft.core.particles.ParticleTypes.ELECTRIC_SPARK,p.getX(),p.getY()+1,p.getZ(),8,0.35,0.5,0.35,0.03);}}
 @Override public void releaseUsing(ItemStack s,Level l,LivingEntity e,int remaining){if(kind==0 && e instanceof Player p)fire(l,p,getUseDuration(s)-remaining>=40);}
 private void fire(Level l,Player p,boolean charged){if(!l.isClientSide){int power=kind==0?Powers.selected(p):kind;if(power==7){if(Powers.energy(p,7)>=2 && l instanceof net.minecraft.server.level.ServerLevel sl && MagnetPlatform.create(sl,p)){Powers.spend(p,7);MegaSounds.play(p,"magnet_beam");}return;}if(!Powers.spend(p,power))return;var shot=new PowerShot(l,p);shot.setItem(new ItemStack(charged&&power==0?MegaMod.CHARGED.get():MegaMod.SHOTS.get(power).get()));shot.getPersistentData().putInt("mega_kind",power+1);shot.getPersistentData().putBoolean("mega_charged",charged&&power==0);shot.shootFromRotation(p,p.getXRot(),p.getYRot(),0,1.8f,0);l.addFreshEntity(shot);p.swing(net.minecraft.world.InteractionHand.MAIN_HAND,true);if(power==5)MegaSounds.play(p,"fire_shield");MegaSounds.play(p,charged&&power==0?"charged_shot":MegaMod.WEAPONS[power]);}p.getCooldowns().addCooldown(this,kind==0?8:18);}
}
