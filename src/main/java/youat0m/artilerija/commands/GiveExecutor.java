package youat0m.artilerija.commands;

import net.minecraft.server.v1_16_R3.EntityTypes;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import youat0m.artilerija.Object.ArtGunStand;

public class GiveExecutor implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length > 5) {
            Player p = Bukkit.getPlayer(args[5]);
            if(p == null) {
                sender.sendMessage("игрок не найден");
                return false;
            }
            ArtGunStand gun = null;
            try {
                gun = new ArtGunStand(Float.parseFloat(args[0]),
                        Float.parseFloat(args[1]), args[2], EntityTypes.a("minecraft:" + args[4]).orElseThrow(), Short.parseShort(args[3]));
            } catch (NumberFormatException e) {
                sender.sendMessage("числа указаны не верно");
                sender.sendMessage(e.getMessage());
                return false;
            } catch (NullPointerException e){
                sender.sendMessage("тип указан не верно");
                return false;
            }
            p.getInventory().addItem(gun.toItem());
            return true;
        } else
            sender.sendMessage("неверное количество аргументов");
        return false;
    }
}
