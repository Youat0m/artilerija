package youat0m.artilerija.commands;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import youat0m.artilerija.Artilerija;
import youat0m.artilerija.Object.ArtGunStand;

public class SetUpExecutor implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (sender instanceof Player p) {
            ItemStack stack = p.getInventory().getItemInMainHand();
            if(ArtGunStand.check(stack)){
                p.sendMessage("установка артиллериии...");
                Location loc = p.getLocation();
                p.getInventory().getItemInMainHand().setAmount(0);
                Bukkit.getScheduler().runTaskLater(Artilerija.getInstance(), () -> {
                    ArtGunStand stand = ArtGunStand.fromItem(stack);
                    stand.create(loc);
                }, 160);
                return true;
            }else
                p.sendMessage("возьмите в руки установку");
        } else
            sender.sendMessage("команду может использовать только игрок");
        return false;
    }
}
