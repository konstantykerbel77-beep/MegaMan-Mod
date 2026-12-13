package pl.megaman;
import net.minecraft.world.*;import net.minecraft.world.item.*;import net.minecraft.world.entity.player.Player;import net.minecraft.world.level.Level;
public class MagnetModule extends Item {public MagnetModule(){super(new Item.Properties().stacksTo(1));} @Override public InteractionResultHolder<ItemStack> use(Level l,Player p,InteractionHand h){var s=p.getItemInHand(h);if(!l.isClientSide){Powers.unlock(p,7);if(!p.getAbilities().instabuild)s.shrink(1);}return InteractionResultHolder.sidedSuccess(s,l.isClientSide);}}
