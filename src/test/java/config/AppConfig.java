package config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.Key;

@Config.Sources({
        "classpath:config.properties"
})
public interface AppConfig extends Config {

    @Key("platformName")
    String platformName();

    @Key("automationName")
    String automationName();

    @Key("deviceName")
    String deviceName();

    @Key("appiumServerUrl")
    String appiumServerUrl();

    @Key("newCommandTimeout")
    int newCommandTimeout();

    @Key("udid")
    String udid();
}