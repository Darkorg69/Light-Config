package darkorg.lightconfig.fabric.network;

import darkorg.lightconfig.common.network.SyncDataS2CPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public class FabricPackets {
    public static void registerPayloadTypes() {
        PayloadTypeRegistry.clientboundPlay().register(SyncDataS2CPayload.TYPE, SyncDataS2CPayload.STREAM_CODEC);
    }

    public static void registerS2CPackets() {
        ClientPlayNetworking.registerGlobalReceiver(SyncDataS2CPayload.TYPE, FabricClientBoundPacketHandler::receiveSyncDataS2C);
    }

    public static void registerC2SPackets() {
        //Example usage: (do not remove)
        //ServerPlayNetworking.registerGlobalReceiver(CustomC2SPayload.TYPE, FabricServerBoundPacketHandler::receiveCustomPayloadC2S);
    }
}
