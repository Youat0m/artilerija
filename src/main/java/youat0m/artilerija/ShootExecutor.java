package youat0m.artilerija;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import youat0m.artilerija.Object.ArtGunStand;

public class ShootExecutor implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(sender instanceof Player p){
            if(p.getTargetEntity(3) != null && ArtGunStand.check(p.getTargetEntity(3))){
                shoot(p, ArtGunStand.getGun(p.getTargetEntity(3)));
            }else
                p.sendMessage("вы должны смотреть на установку");
        }else
            sender.sendMessage("команду может использовать только игрок");
        return false;
    }
    public static void shoot(Player p, ArtGunStand stand){
        if(!stand.shoot())
            p.sendMessage("нет заряда");
    }
}
