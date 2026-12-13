package pl.megaman;
import net.minecraft.core.BlockPos;import net.minecraft.server.level.ServerLevel;import net.minecraft.world.level.block.*;import net.minecraft.world.level.block.state.BlockState;import net.minecraft.world.level.block.state.BlockBehaviour;import net.minecraft.util.RandomSource;import net.minecraft.world.entity.player.Player;import net.minecraftforge.registries.*;
public class MagnetPlatform extends Block {
 public static final DeferredRegister<Block> REG=DeferredRegister.create(ForgeRegistries.BLOCKS,"megaman");
 public static final RegistryObject<Block> BEAM=REG.register("magnet_platform",MagnetPlatform::new);
 public MagnetPlatform(){super(BlockBehaviour.Properties.of().strength(-1,3600000).lightLevel(s->12).noLootTable());}
 @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState s,net.minecraft.world.level.BlockGetter l,BlockPos p,net.minecraft.world.phys.shapes.CollisionContext c){return Block.box(0,12,0,16,16,16);}
 @Override public void tick(BlockState s,ServerLevel l,BlockPos p,RandomSource random){l.removeBlock(p,false);}
 static boolean create(ServerLevel l,Player p){var d=p.getDirection();var start=p.blockPosition().below();boolean made=false;for(int i=1;i<=6;i++){var pos=start.relative(d,i);if(!l.isLoaded(pos)||!l.getBlockState(pos).isAir())break;l.setBlock(pos,BEAM.get().defaultBlockState(),3);l.scheduleTick(pos,BEAM.get(),160);made=true;}return made;}
}
