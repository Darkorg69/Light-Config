package darkorg.lightconfig.neoforge.event;

import darkorg.lightconfig.common.LightConfig;
import darkorg.lightconfig.common.event.ModEvents;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;

@EventBusSubscriber(modid = LightConfig.MOD_ID)
public final class NeoForgeEvents {
    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent pEvent) {
        ModEvents.onServerStarting(pEvent.getServer());
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent pEvent) {
        ModEvents.onServerStopping(pEvent.getServer());
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent pEvent) {
        if (pEvent.getEntity() instanceof ServerPlayer serverPlayer) {
            serverPlayer.level().getServer().execute(() -> ModEvents.sendServerConfigsTo(serverPlayer));
        }
    }
}
