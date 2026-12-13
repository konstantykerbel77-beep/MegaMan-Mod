package pl.megaman;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
@Mod.EventBusSubscriber(modid="megaman",bus=Mod.EventBusSubscriber.Bus.MOD,value=Dist.CLIENT) public class Client {
 static ModelLayerLocation layer(int k){return new ModelLayerLocation(new ResourceLocation("megaman",MegaMod.NAMES[k]),"main");}
 @SubscribeEvent public static void setup(net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent e){e.enqueueWork(()->net.minecraft.client.renderer.item.ItemProperties.register(MegaMod.GUNS.get(0).get(),new ResourceLocation("megaman","power"),(stack,level,entity,seed)->stack.hasTag()?stack.getTag().getInt("mm_color"):0));}
 static int current;
 static void cube(PartDefinition p,String n,int u,int v,float x,float y,float z,float w,float h,float d){p.addOrReplaceChild(n,CubeListBuilder.create().texOffs(current<6?64:u,current<6?(v==16?64:0):v).addBox(x,y,z,w,h,d),PartPose.ZERO);}
 static LayerDefinition model(int k){current=k;var mesh=HumanoidModel.createMesh(CubeDeformation.NONE,0);var r=mesh.getRoot();var h=r.getChild("head");var b=r.getChild("body");var l=r.getChild("left_arm");var a=r.getChild("right_arm");
 if(k<6)return LayerDefinition.create(mesh,64,64);
 switch(k){
 case 0 -> {cube(h,"blade1",0,0,-1,-15,-4,2,7,3);cube(h,"blade2",0,0,-1,-15,1,2,7,3);}
 case 1 -> {cube(b,"chest",16,16,-7,0,-4,14,10,8);cube(l,"fist",40,16,-2,4,-3,7,7,7);cube(a,"fist",40,16,-5,4,-3,7,7,7);}
 case 2 -> cube(h,"hood",0,0,-5,-10,-5,10,2,10);
 case 3 -> {cube(b,"shell",16,16,-6,1,-4,12,10,8);cube(h,"crest",0,0,-2,-12,-3,4,4,6);}
 case 4 -> {cube(h,"flame",0,0,-2,-15,-2,4,7,4);cube(a,"nozzle",40,16,-4,3,-4,6,8,8);}
 case 5 -> {cube(h,"ear1",0,0,-6,-7,-2,2,5,4);cube(h,"ear2",0,0,4,-7,-2,2,5,4);}
 case 6 -> {cube(b,"mass",16,16,-9,-2,-5,18,14,10);cube(l,"mass",40,16,-2,0,-4,8,12,8);cube(a,"mass",40,16,-6,0,-4,8,12,8);}
 case 7 -> {cube(h,"helmet",0,0,-5,-10,-5,10,2,10);cube(a,"cannon",40,16,-4,3,-4,6,8,8);}
 case 8 -> {cube(b,"shell",16,16,-8,-2,-7,16,15,14);cube(h,"sensor",0,0,-3,-11,-3,6,3,6);}
 case 9 -> {cube(b,"machine",16,16,-10,0,-6,20,10,12);cube(l,"engine",40,16,-2,0,-4,7,10,8);cube(a,"engine",40,16,-5,0,-4,7,10,8);}
 }return LayerDefinition.create(mesh,k<6?128:64,k<6?128:64);}
 @SubscribeEvent public static void layers(EntityRenderersEvent.RegisterLayerDefinitions e){for(int i=0;i<10;i++){final int k=i;e.registerLayerDefinition(layer(k),()->model(k));}}
 @SubscribeEvent public static void render(EntityRenderersEvent.RegisterRenderers e){e.registerEntityRenderer(MegaMod.PROJECTILE.get(),c->new net.minecraft.client.renderer.entity.ThrownItemRenderer<PowerShot>(c,1.0f,true));for(int i=0;i<10;i++){final int k=i;e.registerEntityRenderer(MegaMod.ROBOTS.get(i).get(),c->new MobRenderer<Robot,HumanoidModel<Robot>>(c,new HumanoidModel<Robot>(c.bakeLayer(layer(k))){@Override public void setupAnim(Robot x,float walk,float amount,float age,float yaw,float pitch){super.setupAnim(x,walk,amount,age,yaw,pitch);if(x.swinging){rightArm.xRot=-1.55f;rightArm.yRot=0; if(k==1||k==4)leftArm.xRot=-1.35f;}}},0.5f){public ResourceLocation getTextureLocation(Robot x){return new ResourceLocation("megaman","textures/entity/"+MegaMod.NAMES[k]+".png");} protected void scale(Robot x,com.mojang.blaze3d.vertex.PoseStack s,float f){if(k==6)s.scale(1.45f,1.45f,1.45f);}});}}
}
