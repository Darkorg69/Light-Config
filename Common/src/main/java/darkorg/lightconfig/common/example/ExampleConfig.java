package darkorg.lightconfig.common.example;

import darkorg.lightconfig.common.LightConfig;
import darkorg.lightconfig.common.api.ConfigBuilder;
import darkorg.lightconfig.common.api.ConfigRegistry;
import darkorg.lightconfig.common.api.ModConfig;
import darkorg.lightconfig.common.impl.value.*;
import org.apache.commons.lang3.tuple.Pair;

import java.util.List;

/**
 * Development-only example configs. Registered from {@link LightConfig} only when the platform
 * reports a development environment. Every value type is represented in both the server and
 * client examples.
 */
public final class ExampleConfig {
    public static final Server SERVER;
    public static final ModConfig SERVER_SPEC;
    public static final Client CLIENT;
    public static final ModConfig CLIENT_SPEC;

    static {
        Pair<Server, ModConfig> server = ConfigRegistry.configureServer(LightConfig.MOD_ID, "example", Server::new);
        SERVER = server.getLeft();
        SERVER_SPEC = server.getRight();

        Pair<Client, ModConfig> client = ConfigRegistry.configureClient(LightConfig.MOD_ID, "example", Client::new);
        CLIENT = client.getLeft();
        CLIENT_SPEC = client.getRight();
    }

    public static void registerServer() {
        LightConfig.register(SERVER_SPEC);
    }

    public static void registerClient() {
        LightConfig.register(CLIENT_SPEC);
    }

    public enum ExampleEnum {
        A, B
    }

    public static final class Server {
        public final BooleanValue exampleBoolean;
        public final IntValue exampleInt;
        public final LongValue exampleLong;
        public final FloatValue exampleFloat;
        public final DoubleValue exampleDouble;
        public final StringValue exampleString;
        public final EnumValue<ExampleEnum> exampleEnum;
        public final ListStringValue exampleList;

        public Server(ConfigBuilder pBuilder) {
            this.exampleBoolean = pBuilder.define("exampleBoolean", true, "Example server boolean value.");
            this.exampleInt = pBuilder.defineInRange("exampleInt", 123, Integer.MIN_VALUE, Integer.MAX_VALUE, "Example server integer value.");
            this.exampleLong = pBuilder.defineInRange("exampleLong", 123456789L, Long.MIN_VALUE, Long.MAX_VALUE, "Example server long value.");
            this.exampleFloat = pBuilder.defineInRange("exampleFloat", 2.71828F, -Float.MAX_VALUE, Float.MAX_VALUE, "Example server float value.");
            this.exampleDouble = pBuilder.defineInRange("exampleDouble", 3.14159D, -Double.MAX_VALUE, Double.MAX_VALUE, "Example server double value.");
            this.exampleString = pBuilder.define("exampleString", "example", "Example server string value.");
            this.exampleEnum = pBuilder.define("exampleEnum", ExampleEnum.A, "Example server enum value.");
            this.exampleList = pBuilder.defineList("exampleList", List.of("server-one", "server-two"), "Example server string list value.");
        }
    }

    public static final class Client {
        public final BooleanValue exampleBoolean;
        public final IntValue exampleInt;
        public final LongValue exampleLong;
        public final FloatValue exampleFloat;
        public final DoubleValue exampleDouble;
        public final StringValue exampleString;
        public final EnumValue<ExampleEnum> exampleEnum;
        public final ListStringValue exampleList;

        public Client(ConfigBuilder pBuilder) {
            this.exampleBoolean = pBuilder.define("exampleBoolean", false, "Example client boolean value.");
            this.exampleInt = pBuilder.defineInRange("exampleInt", 321, Integer.MIN_VALUE, Integer.MAX_VALUE, "Example client integer value.");
            this.exampleLong = pBuilder.defineInRange("exampleLong", 987654321L, Long.MIN_VALUE, Long.MAX_VALUE, "Example client long value.");
            this.exampleFloat = pBuilder.defineInRange("exampleFloat", 3.14159F, -Float.MAX_VALUE, Float.MAX_VALUE, "Example client float value.");
            this.exampleDouble = pBuilder.defineInRange("exampleDouble", 2.71828D, -Double.MAX_VALUE, Double.MAX_VALUE, "Example client double value.");
            this.exampleString = pBuilder.define("exampleString", "client-example", "Example client string value.");
            this.exampleEnum = pBuilder.define("exampleEnum", ExampleEnum.A, "Example client enum value with allowed values.");
            this.exampleList = pBuilder.defineList("exampleList", List.of("client-one", "client-two"), "Example client string list value.");
        }
    }
}
