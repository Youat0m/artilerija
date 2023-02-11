package youat0m.artilerija;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;
import youat0m.artilerija.Object.ArtGunStand;
import youat0m.artilerija.Utils.ExstendSerializedGun;
import youat0m.artilerija.Utils.SerializedGun;
import youat0m.artilerija.commands.*;

import java.io.*;
import java.util.ArrayList;
public final class Artilerija extends JavaPlugin {

    private static Artilerija instanse;
    private File file = new File(getDataFolder() + File.separator + "arta.bin");

    public Artilerija(){
        instanse = this;
    }

    private final NamespacedKey projectileKey = new NamespacedKey(this, "projectile");
    private final NamespacedKey artKey = new NamespacedKey(this, "gunStand");


    @Override
    public void onEnable() {

        getLogger().info("шалом");
        saveDefaultConfig();


        if (file.exists()) {
            try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(file))) {
                ((ArrayList<ExstendSerializedGun>) inputStream.readObject()).forEach(ExstendSerializedGun::create);
            } catch (IOException ex) {
                ex.printStackTrace();
            } catch (ClassNotFoundException e) {
                getLogger().warning("файл arta.bin повреждён");
                e.printStackTrace();
            }
        } else
            getLogger().info("запись о установках отсутствует");

        getServer().getPluginManager().registerEvents(new ExplosionHandler(), this);
        if (getConfig().getBoolean("dummyPlugin.commands")) {
            getCommand("shoot").setExecutor(new ShootExecutor());
            getCommand("summonArt").setExecutor(new SummonManager());
            getCommand("createProjectile").setExecutor(new CreateProjectile());
            getCommand("reloadGun").setExecutor(new ReloadExecutor());
            getCommand("pointGun").setExecutor(new PointExecutor());
            getCommand("setUpArt").setExecutor(new SetUpExecutor());
            getCommand("pickUpArt").setExecutor(new ItemExecutor());
            getCommand("giveArt").setExecutor(new GiveExecutor());
        }
    }

    @Override
    public void onDisable() {
        saveConfig();
        try {
            Bukkit.removeRecipe(new NamespacedKey(this, "cartridge"));
        } catch (Exception ignored) {

        }


        ArrayList<ExstendSerializedGun> list = new ArrayList<>();
        getServer().getWorld("world").getEntities().forEach(entity -> {
            if (ArtGunStand.check(entity)) {

                list.add(new ExstendSerializedGun(ArtGunStand.getGun(entity)));
                entity.remove();
            }
        });

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(file))) {
            outputStream.writeObject(list);
        } catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }

    }
    public static Artilerija getInstance() {
        return instanse;
    }

    public NamespacedKey getProjectileKey() {
        return projectileKey;
    }

    public NamespacedKey getArtKey() {
        return artKey;
    }
}
