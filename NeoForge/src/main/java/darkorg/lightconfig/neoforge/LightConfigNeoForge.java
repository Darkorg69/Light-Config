package darkorg.lightconfig.neoforge;

import darkorg.lightconfig.common.LightConfig;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(LightConfig.MOD_ID)
public final class LightConfigNeoForge {
    public LightConfigNeoForge(IEventBus pModEventBus, ModContainer pModContainer) {
        LightConfig.init();
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            LightConfig.initClient();
        } else {
            LightConfig.initServer();
        }
    }
}
