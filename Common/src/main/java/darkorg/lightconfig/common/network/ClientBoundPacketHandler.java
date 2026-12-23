package darkorg.lightconfig.common.network;

import darkorg.lightconfig.common.LightConfig;
import darkorg.lightconfig.common.api.ModConfig;
import darkorg.lightconfig.common.impl.ConfigSyncData;
import net.minecraft.nbt.CompoundTag;

public final class ClientBoundPacketHandler {
    /**
     * Applies a server config sync on the client.
     *
     * @param pConnectedToRemoteServer true when the client is connected to a dedicated server;
     *                        false for singleplayer and the LAN host, where the integrated
     *                        server already owns the config.
     */
    public static void receiveSyncDataS2CPayload(CompoundTag pData, boolean pConnectedToRemoteServer) {
        if (!pConnectedToRemoteServer) {
            LightConfig.LOGGER.debug("Ignoring server config sync on the integrated server");
            return;
        }

        ConfigSyncData syncData = ConfigSyncData.fromNBT(pData);
        for (ModConfig config : LightConfig.getConfigs()) {
            if (config.getModId().equals(syncData.modId()) && config.getFileName().equals(syncData.fileName())) {
                config.setSyncedValues(syncData.values());
                LightConfig.LOGGER.debug("Received synced config for mod: {} ({})", syncData.modId(), syncData.fileName());
                return;
            }
        }
        LightConfig.LOGGER.warn("No config found for mod: {} ({})", syncData.modId(), syncData.fileName());
    }
}
