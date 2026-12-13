package pl.megaman;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
public class PowerShot extends ThrowableItemProjectile {
 public PowerShot(EntityType<? extends PowerShot> t, Level l){super(t,l);}
 public PowerShot(Level l, LivingEntity owner){super(MegaMod.PROJECTILE.get(),owner,l);}
 @Override protected Item getDefaultItem(){return MegaMod.SHOTS.get(0).get();}
 @Override protected float getGravity(){return getPersistentData().getInt("mega_kind")==5?0.035f:0f;}
 @Override protected void onHit(HitResult h){super.onHit(h);if(!level().isClientSide)discard();}
 @Override public void tick(){super.tick();if(!level().isClientSide && tickCount>100)discard();}
}
