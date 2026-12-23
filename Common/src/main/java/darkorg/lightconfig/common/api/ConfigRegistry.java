package darkorg.lightconfig.common.api;

import darkorg.lightconfig.common.LightConfig;
import darkorg.lightconfig.common.impl.AbstractModConfig;
import darkorg.lightconfig.common.impl.ClientConfig;
import darkorg.lightconfig.common.impl.ServerConfig;
import darkorg.lightconfig.common.platform.Services;
import org.apache.commons.lang3.tuple.Pair;

import java.util.function.Consumer;
import java.util.function.Function;

public final class ConfigRegistry {
    public static ModConfig createClientConfig(String pModId, String pFileName, Consumer<ConfigBuilder> pBuilder) {
        ConfigBuilder builder = new ConfigBuilder();
        pBuilder.accept(builder);
        String finalFileName = ensureSuffix(pFileName, "client");
        return new ClientConfig(pModId, finalFileName, builder.getValues());
    }

    public static <T> Pair<T, ModConfig> configureClient(String pModId, String pFileName, Function<ConfigBuilder, T> pFactory) {
        ConfigBuilder builder = new ConfigBuilder();
        T holder = pFactory.apply(builder);
        String finalFileName = ensureSuffix(pFileName, "client");
        return Pair.of(holder, new ClientConfig(pModId, finalFileName, builder.getValues()));
    }

    public static ModConfig createServerConfig(String pModId, String pFileName, Consumer<ConfigBuilder> pBuilder) {
        ConfigBuilder builder = new ConfigBuilder();
        pBuilder.accept(builder);
        String finalFileName = ensureSuffix(pFileName, "server");
        return new ServerConfig(pModId, finalFileName, builder.getValues());
    }

    public static <T> Pair<T, ModConfig> configureServer(String pModId, String pFileName, Function<ConfigBuilder, T> pFactory) {
        ConfigBuilder builder = new ConfigBuilder();
        T holder = pFactory.apply(builder);
        String finalFileName = ensureSuffix(pFileName, "server");
        return Pair.of(holder, new ServerConfig(pModId, finalFileName, builder.getValues()));
    }

    public static void registerClientConfig(ModConfig pSpec) {
        if (pSpec.getConfigType() != ConfigType.CLIENT) {
            throw new IllegalArgumentException("Expected CLIENT config type, got: " + pSpec.getConfigType());
        }
        if (pSpec instanceof AbstractModConfig baseSpec) {
            baseSpec.setConfigPath(Services.PLATFORM_HELPER.getConfigDir().resolve(pSpec.getModId()).resolve(pSpec.getFileName() + ".toml"));
        }
        pSpec.load();
        LightConfig.registerSpec(pSpec);
        LightConfig.LOGGER.debug("Registered client config: {}", pSpec.getFileName());
    }

    public static void registerServerConfig(ModConfig pSpec) {
        if (pSpec.getConfigType() != ConfigType.SERVER) {
            throw new IllegalArgumentException("Expected SERVER config type, got: " + pSpec.getConfigType());
        }
        LightConfig.registerSpec(pSpec);
        LightConfig.LOGGER.debug("Registered server config: {}", pSpec.getFileName());
    }

    private static String ensureSuffix(String pFileName, String pSuffix) {
        if (pFileName.endsWith("-" + pSuffix) || pFileName.endsWith("_" + pSuffix)) {
            return pFileName;
        }
        return pFileName + "-" + pSuffix;
    }
}
