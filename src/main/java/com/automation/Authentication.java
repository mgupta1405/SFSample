package com.automation;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Authentication {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final Logger logger = LogManager.getLogger(Authentication.class);
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(20);

    // ──────────────────────────────────────────────
    // Locators
    // ──────────────────────────────────────────────

    private final By USERNAME_FIELD = By.id("username");
    private final By PASSWORD_FIELD = By.id("password");
    private final By VERIFICATIONTOKEN_FIELD = By.id("tc");
    private final By LOGIN_BUTTON   = By.id("Login");
    private final By VERIFY_BUTTON   = By.xpath("//input[@title='Verify']");
    private final By USER_NAV_ITEM  = By.xpath("//div[contains(@class,'userNav') or contains(@class,'slds-global-header')]");

    // ──────────────────────────────────────────────
    // Constructor
    // ──────────────────────────────────────────────

    /**
     * Constructs an Authentication page object.
     *
     * @param driver The {@link WebDriver} instance to be used for browser interaction.
     */
    public Authentication(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
    }

    // ──────────────────────────────────────────────
    // Public API Methods
    // ──────────────────────────────────────────────

    /**
     * Navigates to the specified Salesforce login URL and performs the full login sequence.
     *
     * @param loginUrl The target URL (e.g., https://login.salesforce.com).
     * @param username The Salesforce username credential.
     * @param password The Salesforce password credential.
     * @throws org.openqa.selenium.TimeoutException if elements are not found within the default timeout.
     */
    public void login(String loginUrl, String username, String password) {
        logger.info("Navigating to Salesforce login page: '{}'", loginUrl);
        driver.get(loginUrl);
        performLogin(username, password);
    }

    /**
     * Performs the login and identity verification process on the current page.
     *
     * @param username The Salesforce username credential.
     * @param password The Salesforce password credential.
     */
    public void performLogin(String username, String password) {
        logger.info("Logging in as user: '{}'", username);
        try {
            // Wait for and enter username
            wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_FIELD))
                    .sendKeys(username);
            logger.info("Username entered");

            // Enter password
            driver.findElement(PASSWORD_FIELD).sendKeys(password);
            logger.info("Password entered");

            // Submit login
            driver.findElement(LOGIN_BUTTON).click();
            logger.info("Login button clicked — handling verification");
            
            // Handle Identity Verification Token
            wait.until(ExpectedConditions.visibilityOfElementLocated(VERIFICATIONTOKEN_FIELD))
                    .sendKeys("");
            
            driver.findElement(VERIFY_BUTTON).click();
            logger.info("Verification submitted — waiting for landing page");

            // Confirm successful landing by checking for core navigation elements
            wait.until(ExpectedConditions.visibilityOfElementLocated(USER_NAV_ITEM));
            logger.info("Login successful for user: '{}'", username);

        } catch (Exception e) {
            logger.error("Login failed for user: '{}'", username, e);
            throw e;
        }
    }
}