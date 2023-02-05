package youat0m.artilerija.commands;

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
        if(sender instanceof Player p){

            if (args.length >= 3) {
                try {
                    if(args.length > 3) {
                        switch (args[3]) {
                            case "hei", "HEI" -> {
                                p.getInventory().addItem(new HEICartidge(Float.parseFloat(args[0]),
                                        Float.parseFloat(args[1]), Float.parseFloat(args[2])).createItem());
                                return true;
                            }
                            case "In" -> {
                                p.getInventory().addItem(new IncendiaryCartridge(Float.parseFloat(args[0]),
                                        Float.parseFloat(args[1]), Float.parseFloat(args[2])).createItem());
                                return true;
                            }
                        }
                    }
                    p.getInventory().addItem(new Cartridge(Float.parseFloat(args[0]),
                            Float.parseFloat(args[1]), Float.parseFloat(args[2])).createItem());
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
        }else {
            sender.sendMessage("команду могут использовать только игроки");
        }
        return false;
    }
}
