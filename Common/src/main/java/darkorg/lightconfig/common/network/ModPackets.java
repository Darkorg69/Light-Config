package darkorg.lightconfig.common.network;

import darkorg.lightconfig.common.LightConfig;
import net.minecraft.resources.Identifier;

public abstract class ModPackets {
    public static final Identifier SYNC_DATA_S2C = Identifier.fromNamespaceAndPath(LightConfig.MOD_ID, "sync_data_s2c");
}
