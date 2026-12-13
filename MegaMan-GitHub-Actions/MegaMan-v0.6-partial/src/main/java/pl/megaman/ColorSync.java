package pl.megaman;
@net.minecraftforge.fml.common.Mod.EventBusSubscriber(modid="megaman")
public class ColorSync {
 @net.minecraftforge.eventbus.api.SubscribeEvent public static void tick(net.minecraftforge.event.TickEvent.PlayerTickEvent e){if(e.phase==net.minecraftforge.event.TickEvent.Phase.END && !e.player.level().isClientSide)Powers.syncColors(e.player);}
}
