package darkorg.lightconfig.forge.network.packets;

import darkorg.lightconfig.forge.network.packets.client.SyncDataS2CForgePacket;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public final class ForgePacketHandler {
    public static void receiveSyncData(SyncDataS2CForgePacket pPacket, Supplier<NetworkEvent.Context> pContext) {
        NetworkEvent.Context context = pContext.get();
        if (context.getDirection().getReceptionSide().isClient()) {
            context.enqueueWork(() -> DistExecutor.safeRunWhenOn(Dist.CLIENT, () -> () -> ForgeClientBoundPacketHandler.receiveSyncData(pPacket)));
            context.setPacketHandled(true);
        }
    }
}
