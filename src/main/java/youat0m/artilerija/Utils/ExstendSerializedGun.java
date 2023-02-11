package youat0m.artilerija.Utils;

import org.bukkit.Location;
import youat0m.artilerija.Artilerija;
import youat0m.artilerija.Object.ArtGunStand;

import java.io.Serializable;

public record ExstendSerializedGun(ArtGunStand stand, String world, double x, double y, double z, String type) implements Serializable {

    public static ExstendSerializedGun serializedGun = new ExstendSerializedGun(null, null, 0, 0, 0, null);

    public ExstendSerializedGun(ArtGunStand artGunStand){
        this(artGunStand, artGunStand.getEntity().getLocation().getWorld().getName(), artGunStand.getEntity().getLocation().getX(), artGunStand.getEntity().getLocation().getY(), artGunStand.getEntity().getLocation().getZ(), artGunStand.getType().f());
    }

    public void create(){
        stand.create(new Location(Artilerija.getInstance().getServer().getWorld(world), x, y, z), new StringBuilder(type).substring(17));
    }
}
