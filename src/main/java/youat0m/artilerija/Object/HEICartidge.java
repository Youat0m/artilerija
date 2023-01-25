package youat0m.artilerija.Object;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.block.Block;
import org.bukkit.entity.Damageable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.inventory.ItemStack;

public class HEICartidge extends Cartridge implements ICartridge{

    public HEICartidge(float weight, float power, float charge) {
        super(weight, power, charge);
    }

    @Override
    public void explode(Projectile projectile, Entity target) {
        if(target instanceof Damageable d) d.damage(getWeight()*5);
        explode(projectile, target.getLocation().getBlock());
    }

    @Override
    public ItemStack createItem() {
        return _createItem(Component.text("ОФ снаряд").color(NamedTextColor.AQUA), 33371502);
    }

    @Override
    public void explode(Projectile projectile, Block target) {
        target.getLocation().getWorld().createExplosion(target.getLocation(), this.getPower()/2);
        target.getLocation().getWorld().createExplosion(target.getLocation(), this.getPower()*2, false, false);
        projectile.remove();
    }
}
