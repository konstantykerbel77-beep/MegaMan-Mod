package pl.megaman;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;

import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.*;
@Mod.EventBusSubscriber(modid="megaman") public class Hits {
 @SubscribeEvent public static void hit(ProjectileImpactEvent e){if(!(e.getProjectile() instanceof PowerShot s)||s.level().isClientSide)return;int k=s.getPersistentData().getInt("mega_kind");if(k==0)return;if(k==5)MegaSounds.play(s,"explosion");if(e.getRayTraceResult() instanceof EntityHitResult h && h.getEntity() instanceof LivingEntity t && t!=s.getOwner()){float damage=k==1?(s.getPersistentData().getBoolean("mega_charged")?10:4):7;if(t instanceof Robot r && r.kind<10){int[][] nes={{3,1,14,0,2,3,1},{2,1,1,0,10,2,1},{1,2,0,0,4,1,10},{2,2,0,0,1,4,2},{2,2,0,4,1,1,1},{1,10,4,0,2,1,1},{2,2,0,0,0,2,4},{1,1,0,0,2,2,2},{2,2,20,0,7,2,4},{1,1,0,1,0,4,1},{1,1,0,0,0,1,1}};boolean phase2=r.kind==9 && r.getHealth()<=r.getMaxHealth()/2;int row=phase2?10:r.kind;if(k<1||k>7)return;damage=nes[row][k-1]*r.getMaxHealth()/(r.kind==8?20f:r.kind==9?56f:28f);if(r.kind==9&&!phase2)damage=Math.min(damage,r.getHealth()-r.getMaxHealth()/2);if(damage<=0)return;if(Math.abs(damage-r.getHealth())<0.0001f)damage=r.getHealth();if(t.hurt(s.damageSources().thrown(s,s.getOwner()),damage))MegaSounds.play(t,"enemy_damage");return;}if(t.hurt(s.damageSources().thrown(s,s.getOwner()),damage))MegaSounds.play(t,"enemy_damage");if(k==4)t.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,80,2));if(k==6)t.setSecondsOnFire(3);if(k==7)t.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,60));} }
}
