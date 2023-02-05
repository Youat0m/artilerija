package youat0m.artilerija.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import youat0m.artilerija.Object.ArtGunStand;

public class SummonManager implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(sender instanceof Player p){
            if (args.length > 3) {
                ArtGunStand gun = null;
                try {
                    gun = new ArtGunStand(Float.parseFloat(args[0]),
                            Float.parseFloat(args[1]), args[2], Short.parseShort(args[3]));
                } catch (NumberFormatException e) {
                    p.sendMessage("числа указаны не верно");
                    p.sendMessage(e.getMessage());
                    return false;
                }
                if(args.length > 4) {
                    try {
                        gun.create(p.getLocation(), args[4]);
                    } catch (NullPointerException e) {
                        sender.sendMessage("тип указан не верно");
                        return false;
                    }
                }
                else
                    gun.create(p.getLocation());
                return true;
            } else
                sender.sendMessage("неверное количество аргументов");
        }else
            sender.sendMessage("команду может использовать только игрок");
        return false;
    }
}
