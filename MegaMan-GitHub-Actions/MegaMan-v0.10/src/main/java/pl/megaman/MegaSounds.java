package pl.megaman;
import net.minecraft.sounds.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.registries.*;
import java.util.*;
public class MegaSounds {
 public static final DeferredRegister<SoundEvent> REG=DeferredRegister.create(ForgeRegistries.SOUND_EVENTS,"megaman");
 static final Map<String,RegistryObject<SoundEvent>> EVENTS=new HashMap<>();
 static {for(String k:new String[]{"mega_buster","rolling_cutter","super_arm","ice_slasher","hyper_bomb","fire_storm","thunder_beam","charged_shot","explosion","fire_shield","energy_fill","enemy_damage","switch_power","unlock","charge","charge_ready","magnet_beam"}) EVENTS.put(k,REG.register(k,()->SoundEvent.createVariableRangeEvent(new ResourceLocation("megaman",k))));}
 static void play(Entity e,String k){if(!e.level().isClientSide)e.level().playSound(null,e.blockPosition(),EVENTS.getOrDefault(k,EVENTS.get("mega_buster")).get(),e instanceof Robot?SoundSource.HOSTILE:SoundSource.PLAYERS,1.0f,1f);}
}
