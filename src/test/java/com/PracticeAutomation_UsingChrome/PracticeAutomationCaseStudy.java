package com.PracticeAutomation_UsingChrome;
   
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.support.PageFactory;
	import org.testng.annotations.Test;

import com.AutomationLogin.AutomationLoginCredentials;

import library.Reuseability;
	import utility.Helper;
	public class PracticeAutomationCaseStudy {
		public WebDriver driver;
		@Test
		public void CheckValidUser() {
			WebDriver driver=Helper.startBrowser("Chrome", "https://practicetestautomation.com/practice-test-login/");
			
			Reuseability.capturedScreenShot(driver, "Step 1. Login To TestAutomation Application");
			AutomationLoginCredentials loginPage=PageFactory.initElements(driver, AutomationLoginCredentials.class);
			loginPage.login_EasyCal("student", "Password123");
			
			Reuseability.capturedScreenShot(driver, "Step 2. Logout of the Application");
		}
	}

