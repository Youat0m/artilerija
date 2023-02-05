package youat0m.artilerija.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import youat0m.artilerija.Object.ArtGunStand;

public class PointExecutor implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (sender instanceof Player p) {
            if (args.length > 1) {
                if(p.getTargetEntity(3) != null && ArtGunStand.check(p.getTargetEntity(3))){
                    ArtGunStand gun = ArtGunStand.getGun(p.getTargetEntity(3));
                    try {
                        gun.point(Float.parseFloat(args[0]), Float.parseFloat(args[1]));
                        return true;
                    }catch (NumberFormatException e){
                        p.sendMessage("числа указаны не верно");
                        p.sendMessage(e.getMessage());
                    }
                }else
                    sender.sendMessage("вы должны смотреть на установку");
            } else
                sender.sendMessage("неверное количество аргументов");
        } else
            sender.sendMessage("команду может использовать только игрок");
        return false;
    }
}
