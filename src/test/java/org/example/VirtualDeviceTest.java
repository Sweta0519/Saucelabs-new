package org.example;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;
import java.net.MalformedURLException;

public class VirtualDeviceTest {

    private AppiumDriver driver;

    @BeforeEach
    public void setUp() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("platformVersion", "10");
        capabilities.setCapability("deviceName", "Samsung Galaxy S10");
        capabilities.setCapability("automationName", "UiAutomator2");
        capabilities.setCapability("deviceType", "emulator");
        // App capability will be set by SauceCTL

        String hubUrl = System.getProperty("hubUrl", "http://localhost:4723/wd/hub"); // Default for local, SauceCTL sets it
        driver = new AndroidDriver(new URL(hubUrl), capabilities);
    }

    @Test
    public void testAppLaunch() {
        // Simple test: check if app launches and find an element
        Assertions.assertNotNull(driver);
        // Example: WebElement element = driver.findElementById("someId");
        // Add assertions here
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
