package darkorg.lightconfig.neoforge.platform.services;

import darkorg.lightconfig.common.network.SyncDataS2CPayload;
import darkorg.lightconfig.common.platform.services.IPacketHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.registration.NetworkRegistry;

public final class NeoForgePacketHelper implements IPacketHelper {
    @Override
    public void registerPayloadTypes() {
        // NeoForge registers payloads through RegisterPayloadHandlersEvent (NeoForgePackets).
    }

    @Override
    public void registerClientBoundRecievers() {
        // Clientbound receivers are registered with the payload types in NeoForgePackets.
    }

    @Override
    public void registerServerBoundRecievers() {
        // Serverbound receivers are registered with the payload types in NeoForgePackets.
    }

    @Override
    public boolean canSend(ServerPlayer pServerPlayer) {
        return NetworkRegistry.hasChannel(pServerPlayer.connection, SyncDataS2CPayload.TYPE.id());
    }

    @Override
    public void sendToPlayer(ServerPlayer pServerPlayer, CustomPacketPayload pCustomPacketPayload) {
        PacketDistributor.sendToPlayer(pServerPlayer, pCustomPacketPayload);
    }

    @Override
    public void sendSyncDataS2C(ServerPlayer pServerPlayer, CompoundTag pData) {
        this.sendToPlayer(pServerPlayer, new SyncDataS2CPayload(pData));
    }
}
