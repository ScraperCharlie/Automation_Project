package contacts;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import objectRepo.Contact;
import objectRepo.CreateContact;
import objectRepo.Homepage;

@Listeners(genericUtility.ListenerImpliments.class)
public class Tc_06 extends BaseClass {
@Test(retryAnalyzer = genericUtility.RetryAnalyzer.class)
public void createCContact() throws Exception {
	Homepage hp= new Homepage(driver);
	hp.cont();
	
	Contact c = new Contact(driver);
	c.clickOnCreateContact();
	
	ExcelUtility eu = new ExcelUtility();
	String title = eu.getDataFromExcel("contact", 7, 2);
	String lastName = eu.getDataFromExcel("contact", 7, 3);
	String dob = eu.getDataFromExcel("contact", 7, 4);
	String startDate = eu.getDataFromExcel("contact", 7, 5);
	
	CreateContact cc= new CreateContact(driver);
	cc.creatingNewContacts( title, lastName, dob, startDate);
}
}
