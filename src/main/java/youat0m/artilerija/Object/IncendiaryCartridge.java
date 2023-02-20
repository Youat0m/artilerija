package youat0m.artilerija.Object;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.inventory.ItemStack;

public class IncendiaryCartridge extends Cartridge{

    public IncendiaryCartridge(float weight, float power, float charge){
        super(weight, power, charge);
    }

    @Override
    public void explode(Projectile projectile, Block target) {
        target.getLocation().createExplosion(getPower()*1.5f, true, false);
    }

    @Override
    public void explode(Projectile projectile, Entity target) {
        target.getLocation().createExplosion(getPower()*1.5f, true, false);
    }

    @Override
    public ItemStack createItem(int count) {
        return _createItem(Component.text("зажигательный снаряд").color(NamedTextColor.RED), 33371503, count);
    }
}
