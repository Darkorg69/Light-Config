package darkorg.lightconfig.common;

import darkorg.lightconfig.common.api.ConfigRegistry;
import darkorg.lightconfig.common.api.ModConfig;
import darkorg.lightconfig.common.event.ModEvents;
import darkorg.lightconfig.common.example.ExampleConfig;
import darkorg.lightconfig.common.platform.Services;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class LightConfig {
    public static final String MOD_ID = "lightconfig";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    // Forge constructs mods in parallel. Multiple mods register configs from their constructors,
    // so this list must be safe for concurrent add/iteration.
    private static final List<ModConfig> CONFIGS = new CopyOnWriteArrayList<>();

    public static void register(ModConfig pSpec) {
        switch (pSpec.getConfigType()) {
            case CLIENT -> ConfigRegistry.registerClientConfig(pSpec);
            case SERVER -> ConfigRegistry.registerServerConfig(pSpec);
        }
        ModEvents.onConfigRegistered(pSpec);
    }

    public static void registerSpec(ModConfig pSpec) {
        for (ModConfig existingSpec : CONFIGS) {
            if (existingSpec.getConfigType() == pSpec.getConfigType() && existingSpec.getModId().equals(pSpec.getModId()) && existingSpec.getFileName().equals(pSpec.getFileName())) {
                throw new IllegalArgumentException("Duplicate config registration: mod '" + pSpec.getModId() + "' already has a " + pSpec.getConfigType() + " config named '" + pSpec.getFileName() + "'");
            }
        }
        CONFIGS.add(pSpec);
    }

    public static List<ModConfig> getConfigs() {
        return List.copyOf(CONFIGS);
    }

    public static void init() {
        LOGGER.debug("COMMON initialization started on {}! We are currently in a {} environment!", Services.PLATFORM_HELPER.getPlatformName(), Services.PLATFORM_HELPER.getEnvironmentName());
        // The payload type/codec must exist on both sides before any sync packet is sent.
        // Loader-specific implementations only register the type here; receivers are client-only.
        Services.PACKET_HELPER.registerPayloadTypes();

        if (Services.PLATFORM_HELPER.isDevelopmentEnvironment()) {
            ExampleConfig.registerServer();
        }
    }

    public static void initClient() {
        LOGGER.debug("CLIENT initialization started on {}! We are currently in a {} environment!", Services.PLATFORM_HELPER.getPlatformName(), Services.PLATFORM_HELPER.getEnvironmentName());
        Services.PACKET_HELPER.registerClientBoundRecievers();

        Services.EVENT_HELPER.initClientListeners();
        Services.EVENT_HELPER.initListeners();


        if (Services.PLATFORM_HELPER.isDevelopmentEnvironment()) {
            ExampleConfig.registerClient();
        }
    }

    public static void initServer() {
        LOGGER.debug("SERVER initialization started on {}! We are currently in a {} environment!", Services.PLATFORM_HELPER.getPlatformName(), Services.PLATFORM_HELPER.getEnvironmentName());
        Services.EVENT_HELPER.initListeners();
    }
}
