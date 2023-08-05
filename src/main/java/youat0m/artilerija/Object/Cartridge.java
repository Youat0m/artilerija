package youat0m.artilerija.Object;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Damageable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import youat0m.artilerija.Artilerija;

import java.util.Optional;

public class Cartridge implements ICartridge {

    public Cartridge(float weight, float power, float charge) {
        if (weight == 0)
            throw new IllegalArgumentException("вес не может быть нулём");
        this.weight = weight;
        this.power = power;
        this.charge = charge;
    }

    public Cartridge(){
        this.weight = 1;
        this.power = 0;
        this.charge = 0;
    }

    private static final Artilerija plugn = Artilerija.getInstance();
    private float weight;
    private float power;
    private float charge;

    private final static Cartridge empty = new Cartridge();

    public static Cartridge getEmpty(){
        return empty;
    }

    //todo вырезать к хуям
    public ItemStack createItem(int count){
        return _createItem(Component.text("снаряд"), 33371501, count);
    }

    protected ItemStack _createItem(Component name, int customModelData, int count){
        ItemStack projectile = new ItemStack(Material.POISONOUS_POTATO);
        ItemMeta meta = projectile.getItemMeta();
        meta.setCustomModelData(customModelData);
        meta.displayName(name);
        meta.lore(Component.empty().append(Component.text("Сила взрыва: " + power)).append(Component.text("Вес снаряда: " + weight)).append(Component.text("Заряд: "+ charge)).children());
        PersistentDataContainer container = meta.getPersistentDataContainer();
        container.set(plugn.getProjectileKey(), getEmpty(), this);
        projectile.setItemMeta(meta);
        projectile.setAmount(count);
        return projectile;
    }
    //todo подумать ещё раз нужен ли здесь Optional
    public static Optional<Cartridge> getProjectileFromItem(ItemStack stack){
        if(stack.getItemMeta() != null && stack.getItemMeta().getPersistentDataContainer().has(plugn.getProjectileKey(), Cartridge.getEmpty())){
            return Optional.of(stack.getItemMeta().getPersistentDataContainer().get(plugn.getProjectileKey(), Cartridge.getEmpty()));
        }else
            return Optional.empty();
    }

    public float getPower() {
        return power;
    }

    @Override
    public float getWeight() {
        return weight;
    }
    
    @Override
    public void setWeight(float weight){
        ICartridge.super.setWeight(weight);
        this.weight = weight;
    }

    @Override
    public float getCharge() {
        return charge;
    }

    public void setPower(float power) {
        if(power < 0)
            throw new IllegalArgumentException("power is less than 0");
        this.power = power;
    }

    @Override
    public void setCharge(float charge) {
        if(charge < 0)
            throw new IllegalArgumentException("charge is less than 0");
        this.charge = charge;
    }

    @Override
    public void explode(Projectile projectile, Block target) {
        target.getLocation().createExplosion(this.getPower());
    }

    @Override
    public void explode(Projectile projectile, Entity target) {
        if(target instanceof Damageable d) d.damage(getWeight()*5);
        target.getLocation().createExplosion(this.getPower());
    }

    @Override
    public boolean equals(ICartridge o) {
        if(o instanceof Cartridge c)
            return ICartridge.super.equals(o) && this.getPower() == c.getPower();
        return false;
    }

}
