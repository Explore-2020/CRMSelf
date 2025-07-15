package com.crm.generalutilities;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.crm.pageobjectrepository.CampaignPage;
import com.crm.pageobjectrepository.HomePage;
import com.crm.pageobjectrepository.LoginPage;

import FileUtility.ExcelUtility;
import FileUtility.PropertyFileUtility;
import JavaUtility.JavaUtility;

public class ConfigBaseClass {

	public PropertyFileUtility pLib = new PropertyFileUtility();
	public WebDriver driver = null;
	public static WebDriver sdriver;
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	public CampaignPage campaignPage = new CampaignPage(driver);
	// public ContactsPage contactsPage = new ContactsPage(driver);

	@BeforeSuite
	//(groups = { "Smoke", "Regression" })
	public void beforeSuite() {
		System.out.println("Establish the database connection");
	}

	@BeforeTest
	//(groups = { "Smoke", "Regression" })
	public void beforeTest() {
		System.out.println("precondition");
	}

	//@Parameters("Browser")
	@BeforeClass
	//(groups = { "Smoke", "Regression" })
	public void beforeClass(String browser) throws IOException {

		browser = pLib.readDataFromPropertiesFile("Browser");
		if (browser.equalsIgnoreCase("CHROME"))
			driver = new ChromeDriver();
		else if (browser.equalsIgnoreCase("Edge"))
			driver = new EdgeDriver();
		else if (browser.equalsIgnoreCase("Firefox"))
			driver = new FirefoxDriver();
		else if (browser.equalsIgnoreCase("Safari"))
			driver = new SafariDriver();
		System.out.println("Launch the browser");
		sdriver=driver;
	}

	@BeforeMethod
	//(groups = { "Smoke", "Regression" })
	public void beforeMethod() throws IOException {
		String url = pLib.readDataFromPropertiesFile("Url");
		String username = pLib.readDataFromPropertiesFile("Username");
		String password = pLib.readDataFromPropertiesFile("Password");
		LoginPage lp = new LoginPage(driver);
		lp.Login(url, username, password);
		System.out.println("Login");
	}

	@AfterMethod
	//(groups = { "Smoke", "Regression" })
	public void afterMethod() {
		HomePage hp = new HomePage(driver);
		hp.logout();
		System.out.println("Logout");
	}

	@AfterClass
	//(groups = { "Smoke", "Regression" })
	public void afterClass() {
		driver.quit();
		System.out.println("Close the browser");
	}

	@AfterTest
	//(groups = { "Smoke", "Regression" })
	public void afterTest() {
		System.out.println("Post condition");
	}

	@AfterSuite
	//(groups = { "Smoke", "Regression" })
	public void afterSuite() {
		System.out.println("Close database connection");
	}
}
