package driver;

import config.ConfigFactoryProvider;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class DriverFactory {

    private DriverFactory() {}

    public static AndroidDriver createAndroidDriver() {
        var cfg = ConfigFactoryProvider.config();

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(cfg.deviceName())
                .setUdid(cfg.udid())
                .setNewCommandTimeout(Duration.ofSeconds(cfg.newCommandTimeout()))
                .setAppPackage("com.android.settings")
                .setAppActivity(".Settings");
        options.setUiautomator2ServerInstallTimeout(Duration.ofSeconds(120));
        options.setAdbExecTimeout(Duration.ofSeconds(120));
        options.setAutoGrantPermissions(true);
        options.setNoReset(true);

        try {
            AndroidDriver driver = new AndroidDriver(new URL(cfg.appiumServerUrl()), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
            return driver;
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium URL: " + cfg.appiumServerUrl(), e);
        }
    }
}