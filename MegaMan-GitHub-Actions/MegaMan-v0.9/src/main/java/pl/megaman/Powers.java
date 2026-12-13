package pl.megaman;
import net.minecraft.world.entity.player.Player;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
public class Powers {
 static CompoundTag data(Player p){var root=p.getPersistentData();if(!root.contains(Player.PERSISTED_NBT_TAG))root.put(Player.PERSISTED_NBT_TAG,new CompoundTag());return root.getCompound(Player.PERSISTED_NBT_TAG);}
 static void syncColors(Player p){int k=selected(p);for(int i=0;i<p.getInventory().getContainerSize();i++){var stack=p.getInventory().getItem(i);if(stack.getItem() instanceof MegaArmor || stack.getItem() instanceof Buster b && b.kind==0){if(!stack.hasTag() || stack.getTag().getInt("mm_color")!=k)stack.getOrCreateTag().putInt("mm_color",k);}}}
 static int selected(Player p){return Math.max(0,Math.min(7,data(p).getInt("mm_selected")));}
 static int energy(Player p,int k){return data(p).getInt("mm_energy_"+k);}
 static void unlock(Player p,int k){var d=data(p);d.putInt("mm_unlocked",d.getInt("mm_unlocked")|(1<<k));d.putInt("mm_energy_"+k,28);MegaSounds.play(p,"unlock");p.displayClientMessage(Component.literal("Unlocked: "+MegaMod.WEAPONS[k]),false);}
 static void next(Player p){var d=data(p);int k=selected(p);do{k=(k+1)%8;}while(k!=0&&(d.getInt("mm_unlocked")&(1<<k))==0);d.putInt("mm_selected",k);syncColors(p);MegaSounds.play(p,"switch_power");show(p);}
 static void show(Player p){int k=selected(p);p.displayClientMessage(Component.literal(MegaMod.WEAPONS[k]+" | "+(k==0?"INF":energy(p,k)+"/28")),true);}
 static boolean spend(Player p,int k){if(k==0)return true;int cost=(k==2||k==4||k==7)?2:1;if(energy(p,k)<cost){data(p).putInt("mm_selected",0);syncColors(p);show(p);return false;}data(p).putInt("mm_energy_"+k,energy(p,k)-cost);show(p);return true;}
}
