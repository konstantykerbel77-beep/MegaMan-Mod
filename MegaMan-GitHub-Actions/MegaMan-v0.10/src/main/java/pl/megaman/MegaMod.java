package pl.megaman;
import net.minecraft.world.item.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;
import net.minecraftforge.registries.*;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import java.util.*;
@Mod("megaman") public class MegaMod {
 public static final String ID="megaman";
 public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,ID);
 public static final DeferredRegister<EntityType<?>> ENTITIES=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,ID);
 public static final DeferredRegister<CreativeModeTab> TABS=DeferredRegister.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB,ID);
 public static final String[] NAMES={"cut_man","guts_man","ice_man","bomb_man","fire_man","elec_man","yellow_devil","copy_robot","cwu_01p","wily_machine"};
 public static final String[] WEAPONS={"mega_buster","rolling_cutter","super_arm","ice_slasher","hyper_bomb","fire_storm","thunder_beam","magnet_beam"};
 public static final RegistryObject<Item> MAGNET=ITEMS.register("magnet_module",()->new MagnetModule());
 public static final RegistryObject<Item> SMALL=ITEMS.register("small_weapon_energy",()->new Energy(4));
 public static final RegistryObject<Item> LARGE=ITEMS.register("large_weapon_energy",()->new Energy(10));
 public static final RegistryObject<EntityType<PowerShot>> PROJECTILE=ENTITIES.register("power_shot",()->EntityType.Builder.<PowerShot>of(PowerShot::new,MobCategory.MISC).sized(0.35f,0.35f).clientTrackingRange(8).updateInterval(1).build(ID+":power_shot"));
 public static final RegistryObject<Item> CHARGED=ITEMS.register("shot_charged",()->new Item(new Item.Properties()));
 public static final List<RegistryObject<Item>> SHOTS=new ArrayList<>();
 public static final List<RegistryObject<Item>> GUNS=new ArrayList<>(), EGGS=new ArrayList<>();
 public static final List<RegistryObject<EntityType<Robot>>> ROBOTS=new ArrayList<>();
 public static final List<RegistryObject<Item>> ARMOR=new ArrayList<>();
 static {
 for(var type:ArmorItem.Type.values()){String n="mega_"+type.getName(); ARMOR.add(ITEMS.register(n,()->new MegaArmor(type)));}
 for(int i=0;i<WEAPONS.length;i++){ final int k=i; SHOTS.add(ITEMS.register("shot_"+WEAPONS[i],()->new Item(new Item.Properties()))); GUNS.add(ITEMS.register(WEAPONS[i],()->new Buster(k))); }
 for(int i=0;i<NAMES.length;i++){ final int k=i; String n=NAMES[i]; var r=ENTITIES.register(n,()->EntityType.Builder.<Robot>of((t,l)->new Robot(t,l,k),MobCategory.MONSTER).sized(k==6?1.8f:0.8f,k==6?2.8f:1.95f).build(ID+":"+n)); ROBOTS.add(r); EGGS.add(ITEMS.register(n+"_spawn_egg",()->new net.minecraftforge.common.ForgeSpawnEggItem(r,new int[]{0xED592B,0xEAB52A,0x449CE2,0x222222,0xB8B8B8,0xE8CE29,0xEAC32A,0x1258CF,0x4BAEDC,0x777777}[k],new int[]{0xEEEEEE,0xC62E22,0xF2FAFF,0xE98C28,0xED3821,0x171717,0xDF2222,0x42D9FF,0xEEEEEE,0xD12A2A}[k],new Item.Properties()))); }
 TABS.register("robots",()->CreativeModeTab.builder().title(Component.translatable("itemGroup.megaman")).icon(()->new ItemStack(GUNS.get(0).get())).displayItems((p,o)->{o.accept(GUNS.get(0).get());o.accept(MAGNET.get());o.accept(SMALL.get());o.accept(LARGE.get());EGGS.forEach(r->o.accept(r.get()));ARMOR.forEach(r->o.accept(r.get()));}).build());
 }
 public MegaMod(){var bus=FMLJavaModLoadingContext.get().getModEventBus(); MegaSounds.REG.register(bus);MagnetPlatform.REG.register(bus);ITEMS.register(bus);ENTITIES.register(bus);TABS.register(bus);bus.addListener(this::attributes);}
 private void attributes(EntityAttributeCreationEvent e){for(int i=0;i<ROBOTS.size();i++)e.put(ROBOTS.get(i).get(),Monster.createMonsterAttributes().add(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH,i<6?60:120).add(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED,0.27).add(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE,5).add(net.minecraft.world.entity.ai.attributes.Attributes.FOLLOW_RANGE,32).build());}
}
