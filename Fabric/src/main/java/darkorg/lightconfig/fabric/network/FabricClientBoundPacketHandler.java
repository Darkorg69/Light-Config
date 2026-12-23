package darkorg.lightconfig.fabric.network;

import darkorg.lightconfig.common.network.ClientBoundPacketHandler;
import darkorg.lightconfig.common.network.SyncDataS2CPayload;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;

@Environment(EnvType.CLIENT)
public final class FabricClientBoundPacketHandler {
    public static void receiveSyncDataS2C(SyncDataS2CPayload pPayload, ClientPlayNetworking.Context pContext) {
        Minecraft minecraft = pContext.client();
        // When on (singleplayer || LAN hosted): getSingleplayerServer() != null -> The client doesn't need to sync
        // When on remote server: getSingleplayerServer() == null -> The client needs to sync values
        boolean connectedToRemoteServer = minecraft.getSingleplayerServer() == null;
        ClientBoundPacketHandler.receiveSyncDataS2CPayload(pPayload.data(), connectedToRemoteServer);
    }
}
