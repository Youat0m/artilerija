package youat0m.artilerija.nms;

import net.minecraft.server.v1_16_R3.EntityArmorStand;
import net.minecraft.server.v1_16_R3.EntityTypes;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;

public class NMSEnity extends EntityArmorStand {

    private final EntityTypes<?> type;

    public NMSEnity(Location loc, EntityTypes<?> type) {
        super(((CraftWorld)loc.getWorld()).getHandle(), loc.getX(), loc.getY(), loc.getZ());
        this.type = type;
    }

    @Override
    public EntityTypes<?> getEntityType() {
        return type;
    }

}
