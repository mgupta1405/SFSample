package com.automation.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.Authentication;
import com.automation.java.selenium.SFAppLauncherScreen;
import com.automation.java.selenium.SFCommon;
import com.automation.java.selenium.SFConsoleManager;
import com.automation.java.selenium.SFHomeScreen;
import com.automation.java.selenium.SFNewScreen;
import com.automation.java.selenium.SFUrl;
import com.automation.java.selenium.SFViewScreen;
import com.automation.java.selenium.UtilityMethods;

public class SampleTestFile extends BaseTest {
	
	private static final String LOGIN_URL = "https://login.salesforce.com";
    private static final String USERNAME = "";
    private static final String PASSWORD = "";
    
    
    @Test
    public void testRecordUtility() {
        Authentication auth = new Authentication(driver);
        auth.login(LOGIN_URL, USERNAME, PASSWORD);
        SFAppLauncherScreen app = new SFAppLauncherScreen(driver);
        app.selectAppOrObject("Sales Console");
        
        SFConsoleManager console = new SFConsoleManager(driver);
        console.closeAllPrimaryTabs();
        
        UtilityMethods utility = new UtilityMethods(driver);
        
        Map<String, String> accountData = new HashMap<String, String>();
        accountData.put("Account Name", "Meta");
        accountData.put("Rating", "Hot");
        accountData.put("Phone", "1878988762");
        utility.createSalesforceObjectRecord("Accounts", accountData);
        
        SFUrl url = new SFUrl(driver);
        String accountId = url.getRecordIdFromUrl();
        
        SFViewScreen accountViewScreen = new SFViewScreen(driver);
        
        // Fetch and Verify the Account Name
        String actualAccountName = accountViewScreen.getFieldValue("Account Name");
        Assert.assertEquals("Account Name", actualAccountName);
        
        // Fetch and Verify the Rating
        String actualRating = accountViewScreen.getFieldValue("Rating");
        Assert.assertEquals("Rating", actualRating);
        
        // Fetch and Verify the Phone
        String actualPhone = accountViewScreen.getFieldValue("Phone");
        Assert.assertEquals("Phone", actualPhone);
        
        // Delete the Account record
        accountViewScreen.clickTopButton("Delete");
        // Perform the Common Operations
        SFCommon commonOperations = new SFCommon(driver);
        commonOperations.waitForModalToAppear();
        commonOperations.clickModalButton("Delete");
        commonOperations.waitUntilToastAppears();
        commonOperations.closeToastMessage();
    }
    
    @Test
    public void testRecordIndividual() {
        Authentication auth = new Authentication(driver);
        auth.login(LOGIN_URL, USERNAME, PASSWORD);
        SFAppLauncherScreen app = new SFAppLauncherScreen(driver);
        app.selectAppOrObject("Sales Console");
        
        SFConsoleManager console = new SFConsoleManager(driver);
        console.closeAllPrimaryTabs();
        
        app.selectAppOrObject("Accounts");
        
        // Click New button
        SFHomeScreen accountHomeScreen = new SFHomeScreen(driver);
        accountHomeScreen.clickTopButton("New");
        
        // Fill Details on Account New Screen
        SFNewScreen accountNewScreen = new SFNewScreen(driver);
        accountNewScreen.fillField("Account Name", "Meta");
        accountNewScreen.fillField("Rating", "Hot");
        accountNewScreen.fillField("Phone", "1878988762");
        
        accountNewScreen.clickButton("Save");
        
        // Perform the Common Operations
        SFCommon commonOperations = new SFCommon(driver);
        commonOperations.waitUntilToastAppears();
        commonOperations.closeToastMessage();
        
        SFUrl url = new SFUrl(driver);
        String accountId = url.getRecordIdFromUrl();
        
        SFViewScreen accountViewScreen = new SFViewScreen(driver);
        
        // Fetch and Verify the Account Name
        String actualAccountName = accountViewScreen.getFieldValue("Account Name");
        Assert.assertEquals("Account Name", actualAccountName);
        
        // Fetch and Verify the Rating
        String actualRating = accountViewScreen.getFieldValue("Rating");
        Assert.assertEquals("Rating", actualRating);
        
        // Fetch and Verify the Phone
        String actualPhone = accountViewScreen.getFieldValue("Phone");
        Assert.assertEquals("Phone", actualPhone);
        
        // Delete the Account record
        accountViewScreen.clickTopButton("Delete");
        
        // Perform the Common Operations
        commonOperations.waitForModalToAppear();
        commonOperations.clickModalButton("Delete");
        commonOperations.waitUntilToastAppears();
        commonOperations.closeToastMessage();
    }

}
