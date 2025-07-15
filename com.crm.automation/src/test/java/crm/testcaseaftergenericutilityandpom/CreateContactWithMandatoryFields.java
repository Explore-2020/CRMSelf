package crm.testcaseaftergenericutilityandpom;

import org.openqa.selenium.WebElement;

import com.crm.generalutilities.ConfigBaseClass;
import com.crm.pageobjectrepository.CampaignPage;
import com.crm.pageobjectrepository.CreateContactPage;
import com.crm.pageobjectrepository.HomePage;
import com.crm.pageobjectrepository.LoginPage;
import com.crm.pageobjectrepository.SelectCampaignPage;

import FileUtility.PropertyFileUtility;
import objectrepository.ContactsPage;

public class CreateContactWithMandatoryFields extends ConfigBaseClass {

	
	String browser = pLib.readDataFromPropertiesFile("Browser");
	String url = pLib.readDataFromPropertiesFile("Url");
	String username = pLib.readDataFromPropertiesFile("Username");
	String password = pLib.readDataFromPropertiesFile("Password");

	String campName = eLib.readDataFromExcelFile("Contact", 1, 2);
	String targetSize = eLib.readDataFromExcelFile("Contact", 1, 3);
	String organization = eLib.readDataFromExcelFile("Contact", 1, 4);
	String title = eLib.readDataFromExcelFile("Contact", 1, 5);
	String contact = eLib.readDataFromExcelFile("Contact", 1, 6);
	String mobile = eLib.readDataFromExcelFile("Contact", 1, 7);
	String windowTitle = eLib.readDataFromExcelFile("Contact", 1, 8);

	int randomInt = jLib.getRandomNumber();
	String campaignName = campName + randomInt;

	if(browser.equalsIgnoreCase("CHROME"))driver=new ChromeDriver();else if(browser.equalsIgnoreCase("Edge"))driver=new EdgeDriver();else if(browser.equalsIgnoreCase("Firefox"))driver=new FirefoxDriver();else if(browser.equalsIgnoreCase("Safari"))driver=new SafariDriver();
	

	CreateContactPage createContactPage = new CreateContactPage(driver);
	SelectCampaignPage selectCampaignPage = new SelectCampaignPage(driver);lp.Login(url,username,password);
	// Create Campaign
	campaignPage.createCampaign(campaignName,targetSize);campaignPage.getCreateCampaignSubmitBtn().click();
	// Creating contact
	hp.getContactsBtn().click();wLib.waitForVisibilityOfWebElement(driver,hp.getToastMsg());hp.getCloseToastMsg().click();contactsPage.getCreateContactBtn().click();createContactPage.getOrganizationNameTF().sendKeys(organization);createContactPage.getTitleTF().sendKeys(title);createContactPage.getContactNameTF().sendKeys(contact);createContactPage.getMobileTF().sendKeys(mobile);createContactPage.getPlusBtn().click();
	String parentId = driver.getWindowHandle();wLib.switchToWindowOnTitle(driver,windowTitle);
	WebElement campaignDD = selectCampaignPage
			.getCampaignDD();wLib.select(campaignDD,1);selectCampaignPage.getSearchBar().sendKeys(campaignName);selectCampaignPage.getSelectBtn().click();driver.switchTo().window(parentId);createContactPage.getCreateContactSubmitBtn().click();
	// Validation
	wLib.waitForVisibilityOfWebElement(driver,hp.getToastMsg());
	String msg = hp.getToastMsg()
			.getText();if(msg.contains(contact))System.out.println("Contact Created");else System.out.println("Contact Not Created");hp.getCloseToastMsg().click();
	// Logout
	hp.logout();
}

}


