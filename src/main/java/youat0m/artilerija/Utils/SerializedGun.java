package youat0m.artilerija.Utils;

import org.bukkit.Location;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import org.jetbrains.annotations.NotNull;
import youat0m.artilerija.Artilerija;
import youat0m.artilerija.Object.ArtGunStand;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;

public record SerializedGun(ArtGunStand stand, String world, double x, double y, double z, String type) implements Serializable, PersistentDataType<byte[], ArtGunStand> {

    public static SerializedGun serializedGun = new SerializedGun(null, null, 0, 0, 0, null);

    public SerializedGun(ArtGunStand artGunStand){
        this(artGunStand, artGunStand.getEntity().getLocation().getWorld().getName(), artGunStand.getEntity().getLocation().getX(), artGunStand.getEntity().getLocation().getY(), artGunStand.getEntity().getLocation().getZ(), artGunStand.getType().f());
    }

    public void create(){
        stand.create(new Location(Artilerija.getInstance().getServer().getWorld(world), x, y, z), new StringBuilder(type).substring(17));

    }

    @Override
    public @NotNull Class<byte[]> getPrimitiveType() {
        return byte[].class;
    }

    @Override
    public @NotNull Class<ArtGunStand> getComplexType() {
        return ArtGunStand.class;
    }

    @Override
    public byte @NotNull [] toPrimitive(@NotNull ArtGunStand complex, @NotNull PersistentDataAdapterContext context) {
        try {
            ByteArrayOutputStream arrayOutputStream = new ByteArrayOutputStream();
            BukkitObjectOutputStream outputStream = new BukkitObjectOutputStream(arrayOutputStream);
            outputStream.writeObject(new SerializedGun(complex));
            outputStream.close();
            return arrayOutputStream.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new byte[0];
    }

    @Override
    public @NotNull ArtGunStand fromPrimitive(byte @NotNull [] primitive, @NotNull PersistentDataAdapterContext context) {
        try {
            ByteArrayInputStream arrayInputStream = new ByteArrayInputStream(primitive);
            BukkitObjectInputStream inputStream = new BukkitObjectInputStream(arrayInputStream);
            return ((SerializedGun) inputStream.readObject()).stand;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
}
