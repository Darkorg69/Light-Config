package darkorg.lightconfig.forge.network.packets;

import darkorg.lightconfig.common.network.ClientBoundPacketHandler;
import darkorg.lightconfig.forge.network.packets.client.SyncDataS2CForgePacket;
import net.minecraft.client.Minecraft;

public final class ForgeClientBoundPacketHandler {
    public static void receiveSyncData(SyncDataS2CForgePacket pPacket) {
        boolean apply = Minecraft.getInstance().getSingleplayerServer() == null;
        ClientBoundPacketHandler.receiveSyncDataS2CPacket(pPacket.data, apply);
    }
}
