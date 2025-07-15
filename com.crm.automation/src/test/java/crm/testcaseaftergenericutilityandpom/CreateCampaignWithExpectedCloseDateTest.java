package crm.testcaseaftergenericutilityandpom;

import org.openqa.selenium.WebDriver;

import com.crm.generalutilities.ConfigBaseClass;
import com.crm.pageobjectrepository.CampaignPage;
import com.crm.pageobjectrepository.HomePage;
import com.crm.pageobjectrepository.LoginPage;

import FileUtility.ExcelUtility;
import FileUtility.PropertyFileUtility;
import JavaUtility.JavaUtility;


public class CreateCampaignWithExpectedCloseDateTest extends ConfigBaseClass {

	
	String browser = pLib.readDataFromPropertiesFile("Browser");
	String url = pLib.readDataFromPropertiesFile("Url");
	String username = pLib.readDataFromPropertiesFile("Username");
	String password = pLib.readDataFromPropertiesFile("Password");
	
	ExcelUtility eLib = new ExcelUtility();
	String campName = eLib.readDataFromExcelFile("Campaign", 7, 2);
	String targetSize = eLib.readDataFromExcelFile("Campaign", 7, 3);
	JavaUtility jLib = new JavaUtility();
	int randomInt = jLib.getRandomNumber();
	String campaignName = campName + randomInt;
	
	WebDriver driver = null;if(browser.equalsIgnoreCase("CHROME"))driver=new ChromeDriver();else if(browser.equalsIgnoreCase("Edge"))driver=new EdgeDriver();else if(browser.equalsIgnoreCase("Firefox"))driver=new FirefoxDriver();else if(browser.equalsIgnoreCase("Safari"))driver=new SafariDriver();
	LoginPage lp = new LoginPage(driver);
	HomePage hp = new HomePage(driver);
	CampaignPage campaignPage = new CampaignPage(driver);
	lp.Login(url,username,password);
	// Create Campaign
	campaignPage.createCampaign(campaignName,targetSize);wLib.enterInput(driver,campaignPage.getExpectedCloseDateTF(),jLib.getRequiredDate(30));campaignPage.getCreateCampaignSubmitBtn().click();
	// Validation
	wLib.waitForVisibilityOfWebElement(driver,hp.getToastMsg());
	String msg = hp.getToastMsg()
			.getText();if(msg.contains(campaignName))System.out.println("Campaign Created");else System.out.println("Campaign Not Created");hp.getCloseToastMsg().click();
	// Logout
	hp.logout();
}}

}
