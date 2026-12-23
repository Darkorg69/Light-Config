package darkorg.lightconfig.neoforge.event;

import darkorg.lightconfig.common.LightConfig;
import darkorg.lightconfig.common.event.ModClientEvents;
import darkorg.lightconfig.common.event.ModEvents;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;

@EventBusSubscriber(modid = LightConfig.MOD_ID, value = Dist.CLIENT)
public final class NeoForgeClientEvents {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent pEvent) {
        ModEvents.startClientWatchers(pRunnable -> Minecraft.getInstance().execute(pRunnable));
    }

    @SubscribeEvent
    public static void onDisconnect(ClientPlayerNetworkEvent.LoggingOut pEvent) {
        ModClientEvents.onDisconnect();
    }
}
