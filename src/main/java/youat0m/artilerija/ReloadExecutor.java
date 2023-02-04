package youat0m.artilerija;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import youat0m.artilerija.Object.ArtGunStand;
import youat0m.artilerija.Object.Cartridge;

public class ReloadExecutor implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (sender instanceof Player p) {
            Entity stand = p.getTargetEntity(3);
            if(ArtGunStand.check(stand)){
                reload(p, ArtGunStand.getGun(stand));
                return true;
            }else
                sender.sendMessage("вы должны смотреть на установку");
        } else
            sender.sendMessage("команду может использовать только игрок");
        return false;
    }

    public static void reload(Player p, ArtGunStand stand){
        Cartridge.getProjectileFromItem(p.getInventory().getItemInMainHand()).ifPresent((Cartridge c) -> {
            stand.reload(c);
            p.getInventory().getItemInMainHand().setAmount(p.getInventory().getItemInMainHand().getAmount() - 1);
        });
    }

}
