package darkorg.lightconfig.neoforge.platform.services;

import darkorg.lightconfig.common.platform.services.IPlatformHelper;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.loading.FMLPaths;

import java.nio.file.Path;

public final class NeoForgePlatformHelper implements IPlatformHelper {
    @Override
    public String getPlatformName() {
        return "NeoForge";
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return !FMLEnvironment.isProduction();
    }

    @Override
    public Path getConfigDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public Path getDefaultConfigDir() {
        return FMLPaths.GAMEDIR.get().resolve("defaultconfigs");
    }
}
