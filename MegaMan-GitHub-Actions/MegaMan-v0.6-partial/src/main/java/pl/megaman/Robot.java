package pl.megaman;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.level.Level;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.*;
import net.minecraft.world.BossEvent;
public class Robot extends Monster {
 public final int kind;
 private final ServerBossEvent bar=new ServerBossEvent(getDisplayName(),BossEvent.BossBarColor.BLUE,BossEvent.BossBarOverlay.PROGRESS);
 public Robot(EntityType<? extends Monster> t,Level l,int k){super(t,l);kind=k;setPersistenceRequired();}
 @Override protected void registerGoals(){goalSelector.addGoal(0,new FloatGoal(this));goalSelector.addGoal(2,new MeleeAttackGoal(this,1.0,true));goalSelector.addGoal(5,new WaterAvoidingRandomStrollGoal(this,0.8));goalSelector.addGoal(6,new LookAtPlayerGoal(this,Player.class,8));targetSelector.addGoal(1,new HurtByTargetGoal(this));targetSelector.addGoal(2,new NearestAttackableTargetGoal<>(this,Player.class,true));}
 @Override public void aiStep(){super.aiStep();if(!level().isClientSide){bar.setProgress(getHealth()/getMaxHealth());bar.setName(getDisplayName());var t=getTarget();if(t!=null && tickCount%40==0 && distanceToSqr(t)<256 && hasLineOfSight(t)){var s=new Snowball(level(),this);int power=kind<6?new int[]{1,2,3,4,5,6}[kind]:0; s.setItem(new net.minecraft.world.item.ItemStack(MegaMod.SHOTS.get(power).get()));s.getPersistentData().putInt("mega_kind",power+1);s.shoot(t.getX()-getX(),t.getEyeY()-s.getY(),t.getZ()-getZ(),1.1f,0);level().addFreshEntity(s);MegaSounds.play(this,MegaMod.WEAPONS[power]);}}}
 @Override public void startSeenByPlayer(ServerPlayer p){super.startSeenByPlayer(p);bar.addPlayer(p);}
 @Override public void stopSeenByPlayer(ServerPlayer p){super.stopSeenByPlayer(p);bar.removePlayer(p);}
 @Override protected void dropCustomDeathLoot(DamageSource s,int looting,boolean hit){super.dropCustomDeathLoot(s,looting,hit);MegaSounds.play(this,"explosion");if(kind<6 && s.getEntity() instanceof Player player) Powers.unlock(player,kind+1);}
}
