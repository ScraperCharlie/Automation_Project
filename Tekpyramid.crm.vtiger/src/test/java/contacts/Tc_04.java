package contacts;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import objectRepo.Contact;
import objectRepo.CreateContact;
import objectRepo.Homepage;
@Listeners(genericUtility.ListenerImpliments.class)
public class Tc_04 extends BaseClass {
@Test
public void createContact() throws Exception {
	Homepage hp = new Homepage(driver);
	hp.cont();
	Contact c= new Contact(driver);
	c.clickOnCreateContact();
	
	ExcelUtility eu = new ExcelUtility();
	String lastname = eu.getDataFromExcel("contact", 1, 2);
	String phno = eu.getDataFromExcel("contact", 1, 3);
	
	CreateContact cc= new CreateContact(driver);
	cc.creatingNewContacts(lastname, phno);
	
}
}
