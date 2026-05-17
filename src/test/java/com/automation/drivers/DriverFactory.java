package com.automation.drivers;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public class DriverFactory {

    private static AndroidDriver driver;

    public static AndroidDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
        }
        return driver;
    }

    public static AndroidDriver createDriver() {
        try {
            String appiumUrl = "http://192.168.1.16:4723/";
            String appPath = "C:\\Users\\manue\\Documents\\automation-appium-app-android\\app.apk";
            String deviceName = "samsung SM-A057G";
            String platformVersion = "15";
            int commandTimeOut = 120;
            int implicityWait = 15;

            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
            options.setDeviceName(deviceName);
            options.setPlatformVersion(platformVersion);
            options.setApp(appPath);
            options.setNewCommandTimeout(Duration.ofSeconds(commandTimeOut));
            options.setNoReset(false);
            options.setAutoGrantPermissions(true);

            driver = new AndroidDriver(URI.create(appiumUrl).toURL(), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicityWait));
        } catch (MalformedURLException e) {
            System.out.println("Error" + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("FAILED TO START APPIUM" + e.getMessage());
        }
        return driver;

    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("Driver closed successfully");
            } finally {
                driver = null;
            }
        }
    }
}
