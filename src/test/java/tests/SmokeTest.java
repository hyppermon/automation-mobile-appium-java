package tests;

import driver.DriverFactory;
import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class SmokeTest {

    private AndroidDriver driver;

    @Test
    void shouldStartSession() {
        driver = DriverFactory.createAndroidDriver();
        assertNotNull(driver.getSessionId());
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}