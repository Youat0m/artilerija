package youat0m.artilerija.Object;

import net.kyori.adventure.text.Component;
import net.minecraft.server.v1_16_R3.EntityTypes;
import org.bukkit.*;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import youat0m.artilerija.Artilerija;
import youat0m.artilerija.Utils.SerializedGun;
import youat0m.artilerija.nms.NMSEnity;

import java.io.Serializable;

public class ArtGunStand implements Serializable{

    private final static Artilerija plugin = Artilerija.getInstance();

    private final float maxCharge;
    private final float spread;
    private Cartridge cartridge = Cartridge.getEmpty();
    private transient Entity stand;
    private final String name;
    private transient EntityTypes<?> type;
    private boolean isLoading;
    private final short cooldown;

    //колхоз
    private static NamespacedKey typeKey = new NamespacedKey(plugin, "typeKey");

    /**
     *
     * @param maxCharge - максимальный заряд, который может выдержать пушка
     * @param spread - разброс (рекомендуется в пределах 0-8)
     * @param name - имя пушки (пока что arta)
     * @param cooldown - перезарядка в тиках
     */
    public ArtGunStand(float maxCharge, float spread, String name, short cooldown) {
        this.maxCharge = maxCharge;
        this.spread = spread;
        this.name = name;
        this.cooldown = cooldown;
        this.type = EntityTypes.ZOMBIE;
    }
    public ArtGunStand(float maxCharge, float spread, String name, EntityTypes<?> type, short cooldown) {
        this.maxCharge = maxCharge;
        this.spread = spread;
        this.name = name;
        this.cooldown = cooldown;
        this.type = type;
    }

    public static ArtGunStand getGun(Entity entity){
        if(!check(entity)) throw new NullPointerException();
        PersistentDataContainer container = entity.getPersistentDataContainer();
        ArtGunStand gun = container.get(plugin.getArtKey(), SerializedGun.serializedGun);
        gun.stand = entity;
        gun.type = ((CraftEntity)entity).getHandle().getEntityType();
        return gun;
    }

    /**
     * проверка сущности на причастность к пушкам
     * @param entity - сущность для проверки
     * @return - true если сущность являться пушкой
     */
    public static boolean check(Entity entity){
        if(entity == null) return false;
        PersistentDataContainer container = entity.getPersistentDataContainer();
        return container.has(plugin.getArtKey(), SerializedGun.serializedGun);
    }
    //todo перенести в класс снаряда
    public static boolean check(ItemStack stack) {
        PersistentDataContainer container = stack.getItemMeta().getPersistentDataContainer();
        return container.has(plugin.getArtKey(), SerializedGun.serializedGun) &&
                container.has(typeKey, PersistentDataType.STRING);
    }


    /**
     * создание сущности
     * @param loc - позиция в которой будет создана пушка
     * @param type - тип сущности (enderman, iron_golem и т.п)
     * @return сущность пушки
     **/

    //todo удалить 1 перегрузку метода
    public Entity create(Location loc, String type){

        NMSEnity a = null;//без этой строчки оно работать не хочет
        try {
            a = new NMSEnity(loc, EntityTypes.a("minecraft:" + type).orElseThrow());
            this.type = EntityTypes.a("minecraft:" + type).orElseThrow();
        } catch (Exception e) {
            throw new NullPointerException("тип указан неверно");
        }
        stand = a.getBukkitEntity();
        ((CraftWorld)loc.getWorld()).getHandle().addEntity(a, CreatureSpawnEvent.SpawnReason.CUSTOM);
        upDate();
        stand.setCustomNameVisible(true);
        stand.setCustomName(name);
        return this.stand;
    }


    public Entity create(Location loc) {
        return create(loc, new StringBuilder(type.f()).substring(17));
    }


    /**
     * проверка на сущность пушки
     * @return true-если сущность != null
     */
    public boolean isExist(){
        return stand != null;
    }

    /**
     * получить сущность пушки
     * @return сущность пушки
     */
    public Entity getEntity(){
        return stand;
    }

     
    public float getMaxCharge() {
        return this.maxCharge;
    }

     
    public float getSpread() {
        return this.spread;
    }


    public void point(Location loc){
        point(loc.getPitch(), loc.getYaw());
    }

     
    public void point(float pitch, float yaw){
        if(stand != null){
            Location loc = stand.getLocation();
            loc.setPitch(pitch);
            loc.setYaw(yaw);
            stand.teleport(loc);
        }
    }

     
    public void setCartridge(Cartridge cartridge1) {
        cartridge = cartridge1;
    }

     
    public EntityTypes<?> getType() {
        return type;
    }
    //todo перенести на 2 уровень
    public void blowUp(){
        getEntity().getLocation().getWorld().createExplosion(getEntity().getLocation(),
                getCartridge().getCharge());
    }
     
    public Cartridge getCartridge() {
        return cartridge;
    }

    //todo перенести на 2 уровень
    public void reload(Cartridge cartridge1, Player p){
        if(!isLoading){
            if(cooldown != 0){
                isLoading = true;
                upDate();
                Bukkit.getScheduler().runTaskLater(plugin, () -> reloadGun(cartridge1), cooldown);
            }else
                reloadGun(cartridge1);
            p.getInventory().getItemInMainHand().setAmount(p.getInventory().getItemInMainHand().getAmount() - 1);
        }
    }

    private void reloadGun(Cartridge cartridge1){
        if(cartridge1.getPower()==0 && cartridge1.getWeight() == 0 )
            this.cartridge.setCharge(cartridge1.getCharge());
        else if(!cartridge.equals(Cartridge.getEmpty())) {
            stand.getWorld().dropItem(stand.getLocation(), cartridge.createItem(1));
            this.cartridge = cartridge1;
        }else {
            this.cartridge = cartridge1;
        }
        if (isExist()) {
            stand.getLocation().getWorld().playSound(stand.getLocation(), Sound.BLOCK_ANVIL_PLACE, 10, 1);
        }
        isLoading = false;
        upDate();

    }
    public void upDate(){
        if(isExist())
            stand.getPersistentDataContainer().set(plugin.getArtKey(), SerializedGun.serializedGun, this);
    }

     public Boolean shoot(){
        if(getCartridge() != null && getCartridge().getPower() > 0 && (!isLoading)){
            if(getCartridge().getCharge() >= getMaxCharge()) blowUp();
            float speed = getCartridge().getCharge() / getCartridge().getWeight();
            Location loc = ((LivingEntity) getEntity()).getEyeLocation();
            Arrow arr = loc.getWorld().spawnArrow(loc, loc.getDirection(), speed,
                    getSpread());
            arr.setDamage(getCartridge().getPower());
            arr.setColor(Color.RED);
            arr.setGlowing(true);
            arr.setCustomName("artilerija");
            arr.getPersistentDataContainer().set(Artilerija.getInstance().getProjectileKey(), Cartridge.getEmpty(), getCartridge());
            setCartridge(Cartridge.getEmpty());
            loc.getWorld().playSound(loc, Sound.ENTITY_GENERIC_EXPLODE, 10, 1.25f);
            loc.getWorld().spawnParticle(Particle.EXPLOSION_HUGE, loc, 3);
            upDate();
            return true;
        }
        return false;
    }

    //todo 2 уровень
    public ItemStack toItem(){
        ItemStack stack = new ItemStack(Material.HEART_OF_THE_SEA, 1);
        ItemMeta meta = stack.getItemMeta();
        meta.displayName(Component.text("артиллерия в кармане"));
        PersistentDataContainer container = meta.getPersistentDataContainer();
        container.set(typeKey, PersistentDataType.STRING, new StringBuilder(type.f()).substring(17));
        container.set(plugin.getArtKey(), SerializedGun.serializedGun, this);
        stack.setItemMeta(meta);
        if(isExist()) stand.remove();
        return stack;
    }
    //todo 2 уровень
    public static ArtGunStand fromItem(ItemStack stack){
        if(check(stack)){
            PersistentDataContainer container = stack.getItemMeta().getPersistentDataContainer();
            ArtGunStand gunStand = container.get(plugin.getArtKey(), SerializedGun.serializedGun);
            gunStand.type = EntityTypes.a("minecraft:" + container.get(typeKey, PersistentDataType.STRING)).orElseThrow();
            return gunStand;
        }
        throw new IllegalArgumentException("Stack don't include arta");
    }



}
