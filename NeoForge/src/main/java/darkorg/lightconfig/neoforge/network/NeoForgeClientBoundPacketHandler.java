package darkorg.lightconfig.neoforge.network;

import darkorg.lightconfig.common.network.ClientBoundPacketHandler;
import darkorg.lightconfig.common.network.SyncDataS2CPayload;
import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public final class NeoForgeClientBoundPacketHandler {
    public static void receiveSyncData(SyncDataS2CPayload pPayload, IPayloadContext pContext) {
        pContext.enqueueWork(() -> {
            Minecraft minecraft = Minecraft.getInstance();

            // Singleplayer / LAN host: getSingleplayerServer() != null, the integrated server owns the config.
            // Remote server: getSingleplayerServer() == null, the client needs the synced values.
            boolean isRemoteServer = minecraft.getSingleplayerServer() == null;
            ClientBoundPacketHandler.receiveSyncDataS2CPayload(pPayload.data(), isRemoteServer);
        });
    }
}
