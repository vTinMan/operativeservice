package petpro.operativeservice.boot;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class InitializerFactory {
    private InitializerFactory() {}

    private static Initializer global;

    public static Initializer prepareGlobal() throws IOException {
        if (global != null) { throw new RuntimeException("Global initializer must be prepared only one time"); }

        String propPath = System.getenv().getOrDefault("GLOBAL_PROPERTIES_PATH", "./boot.properties");
        var properties = new Properties();
        properties.load(new FileInputStream(propPath));
        global = build(properties);
        return global;
    }

    public static Initializer getGlobal() {
        if (global == null) { throw new RuntimeException("Global initializer must be prepared before access"); }
        return global;
    }

    public static Initializer build(Properties properties) {
        return new Initializer(properties);
    }
}
