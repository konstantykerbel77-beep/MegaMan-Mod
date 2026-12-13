package pl.megaman;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.*;
@Mod.EventBusSubscriber(modid="megaman") public class Hits {
 @SubscribeEvent public static void hit(ProjectileImpactEvent e){if(!(e.getProjectile() instanceof Snowball s)||s.level().isClientSide)return;int k=s.getPersistentData().getInt("mega_kind");if(k==0)return;if(k==5)MegaSounds.play(s,"explosion");if(e.getRayTraceResult() instanceof EntityHitResult h && h.getEntity() instanceof LivingEntity t && t!=s.getOwner()){float damage=k==1?(s.getPersistentData().getBoolean("mega_charged")?10:4):7;if(t instanceof Robot r && r.kind<6){int[] weak={3,2,7,6,4,2};if(k==weak[r.kind])damage*=2;}if(t.hurt(s.damageSources().thrown(s,s.getOwner()),damage))MegaSounds.play(t,"enemy_damage");if(k==4)t.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,80,2));if(k==6)t.setSecondsOnFire(3);if(k==7)t.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,60));} }
}
