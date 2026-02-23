package config;

import org.aeonbits.owner.ConfigFactory;

public final class ConfigFactoryProvider {

    private static final AppConfig CONFIG =
            ConfigFactory.create(AppConfig.class, System.getProperties());

    private ConfigFactoryProvider() {
    }

    public static AppConfig config() {
        return CONFIG;
    }
}