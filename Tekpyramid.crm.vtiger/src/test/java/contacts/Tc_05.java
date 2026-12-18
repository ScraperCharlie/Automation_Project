package contacts;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import objectRepo.Contact;
import objectRepo.CreateContact;
import objectRepo.Homepage;
@Listeners(genericUtility.ListenerImpliments.class)
public class Tc_05 extends BaseClass{
@Test
public void createContactWithEmail() throws Exception {
	Homepage ho = new Homepage(driver);
	ho.cont();
	
	Contact c= new Contact(driver);
	c.clickOnCreateContact();
	
	ExcelUtility eu = new ExcelUtility();
	String lastname = eu.getDataFromExcel("contact", 4, 2);
	String email = eu.getDataFromExcel("contact", 4, 3);
	String Title = eu.getDataFromExcel("contact", 4, 4);
	
	CreateContact cc= new CreateContact(driver);
	cc.creatingNewContacts( lastname, email, Title);
}
}
