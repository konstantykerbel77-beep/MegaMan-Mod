package pl.megaman;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.resources.ResourceLocation;
@Mod.EventBusSubscriber(modid="megaman",bus=Mod.EventBusSubscriber.Bus.MOD,value=Dist.CLIENT) public class Client {
 @SubscribeEvent public static void render(EntityRenderersEvent.RegisterRenderers e){for(var r:MegaMod.ROBOTS)e.registerEntityRenderer(r.get(),c->new MobRenderer<Robot,HumanoidModel<Robot>>(c,new HumanoidModel<>(c.bakeLayer(ModelLayers.ZOMBIE)),0.5f){public ResourceLocation getTextureLocation(Robot x){return new ResourceLocation("megaman","textures/entity/"+MegaMod.NAMES[x.kind]+".png");}});}
}
