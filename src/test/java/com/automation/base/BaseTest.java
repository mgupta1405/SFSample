package com.automation.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.automation.java.selenium.core.LicenseManager;

import com.automation.java.selenium.ScreenshotUtil;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected final Logger logger = LogManager.getLogger(this.getClass());
    protected final String ConsumerKey = "";
    protected final String ConsumerSecret = "";

    @BeforeMethod
    public void setUp() {
        logger.info("Initializing WebDriver");
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless=new"); // Helps to run gracefully in background
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        logger.info("WebDriver initialized successfully");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // Capture full-page screenshot on any test failure
        if (result.getStatus() == ITestResult.FAILURE) {
            logger.warn("Test '{}' FAILED — capturing full-page screenshot", result.getName());
            ScreenshotUtil.captureFullPage(driver, result.getName());
        }

        if (driver != null) {
            logger.info("Quitting WebDriver");
            LicenseManager license = new LicenseManager();
            license.stopSession(driver);
            driver.quit();
        }
    }
}
