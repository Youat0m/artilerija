package youat0m.artilerija.nms;

import net.minecraft.server.v1_16_R3.*;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_16_R3.event.CraftEventFactory;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import youat0m.artilerija.Object.ArtGunStand;
import youat0m.artilerija.Object.Cartridge;
import youat0m.artilerija.ReloadExecutor;

public class NMSEnity extends EntityArmorStand {

    private final EntityTypes<?> type;

    public NMSEnity(Location loc, EntityTypes<?> type) {

        super(((CraftWorld)loc.getWorld()).getHandle(), loc.getX(), loc.getY(), loc.getZ());
        this.type = type;
    }

    @Override
    public EntityTypes<?> getEntityType() {
        return type;
    }

    @Override
    public EnumInteractionResult a(EntityHuman entityhuman, Vec3D vec3d, EnumHand enumhand)
    {
        Player p = ((Player) CraftPlayer.getEntity(entityhuman.getWorld().getServer(), entityhuman));
        ItemStack stack = p.getInventory().getItemInMainHand();
        if(Cartridge.getProjectileFromItem(stack).isPresent()){
            ReloadExecutor.reload(p, ArtGunStand.getGun(this.getBukkitEntity()));
            return EnumInteractionResult.SUCCESS;
        }else{
            ArtGunStand.getGun(this.getBukkitEntity()).shoot();
        }
        return EnumInteractionResult.FAIL;//в теории это мало что делает
    }

    @Override
    protected boolean cW() {
        return false;
    }

    @Override
    public boolean damageEntity(DamageSource damagesource, float f) {
        if(f >= this.getHealth()) {
            ((World) this.getWorld().getWorld()).dropItem(new Location((getWorld().getWorld()), locX(), locY(), locY()),
                    new ItemStack(Material.IRON_BARS, 3));
            killEntity();
        }
        else
            this.setHealth(this.getHealth() - f);
        return false;
    }
}
