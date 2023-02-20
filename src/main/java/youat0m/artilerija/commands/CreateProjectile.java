package youat0m.artilerija.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import youat0m.artilerija.Object.Cartridge;
import youat0m.artilerija.Object.HEICartidge;
import youat0m.artilerija.Object.IncendiaryCartridge;

public class CreateProjectile implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
         if (args.length >= 5) {
         Player p = Bukkit.getPlayer(args[0]);
         if(p == null) {
            sender.sendMessage("игрок не найден");
            return false;
         }
            try {
                if(args.length > 5) {
                    switch (args[4]) {
                        case "hei", "HEI" -> {
                            p.getInventory().addItem(new HEICartidge(Float.parseFloat(args[1]),
                                    Float.parseFloat(args[2]), Float.parseFloat(args[3])).createItem(Integer.parseInt(args[1])));
                            return true;
                        }
                        case "In" -> {
                            p.getInventory().addItem(new IncendiaryCartridge(Float.parseFloat(args[1]),
                                    Float.parseFloat(args[2]), Float.parseFloat(args[3])).createItem(Integer.parseInt(args[1])));
                            return true;
                        }
                    }
                }
                p.getInventory().addItem(new Cartridge(Float.parseFloat(args[1]),
                        Float.parseFloat(args[2]), Float.parseFloat(args[3])).createItem(Integer.parseInt(args[1])));
                return true;
            } catch (NumberFormatException e) {
                p.sendMessage("числа указаны не верно");
                p.sendMessage(e.getMessage());
            } catch (IllegalArgumentException e){
                if(e.getMessage().equals("вес не может быть нулём"))
                    sender.sendMessage(e.getMessage());
                else
                    e.printStackTrace();
            }
        }else
            sender.sendMessage("не верное количество аргументов");
        return false;
    }
}
