package youat0m.artilerija.nms;

import net.minecraft.server.v1_16_R3.EntityArmorStand;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import net.minecraft.server.v1_16_R3.EntityTypes;

public class NMSEnity extends EntityArmorStand {

    private EntityTypes<?> type;

    public NMSEnity(Location loc, EntityTypes<?> type) {
        super(((CraftWorld)loc.getWorld()).getHandle(), loc.getX(), loc.getY(), loc.getZ());
        this.type = type;
    }

    @Override
    public EntityTypes<?> getEntityType() {
        return type;
    }
}
