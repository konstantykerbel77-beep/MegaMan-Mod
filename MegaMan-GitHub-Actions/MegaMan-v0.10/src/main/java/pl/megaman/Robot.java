package pl.megaman;
import net.minecraft.world.entity.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.player.Player;

import net.minecraft.world.level.Level;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.*;
import net.minecraft.world.BossEvent;
public class Robot extends Monster {
 public final int kind;
 private final ServerBossEvent bar=new ServerBossEvent(getDisplayName(),BossEvent.BossBarColor.BLUE,BossEvent.BossBarOverlay.PROGRESS);
 public Robot(EntityType<? extends Monster> t,Level l,int k){super(t,l);kind=k;setPersistenceRequired();}
 @Override protected void registerGoals(){goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(5,new WaterAvoidingRandomStrollGoal(this,0.8));goalSelector.addGoal(6,new LookAtPlayerGoal(this,Player.class,8));targetSelector.addGoal(1,new HurtByTargetGoal(this));targetSelector.addGoal(2,new NearestAttackableTargetGoal<>(this,Player.class,true));}
 @Override public void aiStep(){super.aiStep();if(level().isClientSide)return;bar.setProgress(getHealth()/getMaxHealth());bar.setName(getDisplayName());var t=getTarget();if(t==null)return;getLookControl().setLookAt(t,30,30);int interval=new int[]{36,65,48,55,32,42,70,30,24,45}[kind];if(distanceToSqr(t)> (kind==0?16:64))getNavigation().moveTo(t,1.1);else getNavigation().stop();if(tickCount%interval!=0||distanceToSqr(t)>256||!hasLineOfSight(t))return;int power=kind<6?kind+1:kind==6?6:kind==8?0:kind==9?5:0;if((kind==0||kind==1||kind==3||kind==5)&&onGround())setDeltaMovement(getDeltaMovement().add(0,0.55,0));swing(InteractionHand.MAIN_HAND);int count=(kind==2||kind==5)?3:1;for(int i=0;i<count;i++){var shot=new PowerShot(level(),this);shot.setItem(new net.minecraft.world.item.ItemStack(MegaMod.SHOTS.get(power).get()));shot.getPersistentData().putInt("mega_kind",power+1);double dx=t.getX()-getX(),dz=t.getZ()-getZ(),dy=t.getEyeY()-shot.getY();if(kind==2)dy+=(i-1)*2.5;if(kind==5){if(i!=1){dy=(i-1)*Math.max(3,Math.hypot(dx,dz));dx*=0.35;dz*=0.35;}}if(kind==3||kind==1)dy+=2;shot.shoot(dx,dy,dz,kind==3?0.8f:1.2f,0);level().addFreshEntity(shot);}MegaSounds.play(this,MegaMod.WEAPONS[power]);}
 @Override public void startSeenByPlayer(ServerPlayer p){super.startSeenByPlayer(p);bar.addPlayer(p);}
 @Override public void stopSeenByPlayer(ServerPlayer p){super.stopSeenByPlayer(p);bar.removePlayer(p);}
 @Override protected void dropCustomDeathLoot(DamageSource s,int looting,boolean hit){super.dropCustomDeathLoot(s,looting,hit);MegaSounds.play(this,"explosion");if(kind<6 && s.getEntity() instanceof Player player) Powers.unlock(player,kind+1);}
}
