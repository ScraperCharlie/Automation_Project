package organization;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import objectRepo.CreateOrganization;
import objectRepo.Homepage;
import objectRepo.Organization;

@Listeners(genericUtility.ListenerImpliments.class)
public class Tc_03 extends BaseClass{
@Test
public void tc_03() throws Exception {
	Homepage hp = new Homepage(driver);
	hp.org();
	Organization org= new Organization(driver);
	org.ClickOnOrg();
	ExcelUtility eu = new ExcelUtility();
	String Orgname = eu.getDataFromExcel("Org", 7, 2);
	String phno = eu.getDataFromExcel("Org", 7, 3);
	String website = eu.getDataFromExcel("Org", 7, 4);
	String rating = eu.getDataFromExcel("Org", 7, 5);
	
	CreateOrganization co= new CreateOrganization(driver);
	co.createorganization(Orgname, phno, website, rating);
}
}
