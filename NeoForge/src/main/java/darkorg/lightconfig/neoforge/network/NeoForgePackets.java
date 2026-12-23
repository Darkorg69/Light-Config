package darkorg.lightconfig.neoforge.network;

import darkorg.lightconfig.common.LightConfig;
import darkorg.lightconfig.common.network.SyncDataS2CPayload;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/**
 * Registers the common payload with NeoForge's networking layer.
 */
@EventBusSubscriber(modid = LightConfig.MOD_ID)
public final class NeoForgePackets {
    @SubscribeEvent
    public static void onRegisterPayloads(RegisterPayloadHandlersEvent pEvent) {
        pEvent.registrar("1").playToClient(
                SyncDataS2CPayload.TYPE,
                SyncDataS2CPayload.STREAM_CODEC,
                NeoForgeClientBoundPacketHandler::receiveSyncData
        );
    }
}
