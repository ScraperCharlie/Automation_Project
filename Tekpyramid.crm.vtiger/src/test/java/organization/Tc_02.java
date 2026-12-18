package organization;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import objectRepo.CreateOrganization;
import objectRepo.Homepage;
import objectRepo.Organization;
@Listeners(genericUtility.ListenerImpliments.class)
public class Tc_02 extends BaseClass{

	
	@Test
	public void tc_02() throws Exception {
		Homepage hp= new Homepage(driver);
		hp.org();
		Organization org= new Organization(driver);
		org.ClickOnOrg();
		
		ExcelUtility eu = new ExcelUtility();
		String Orgname = eu.getDataFromExcel("Org", 4, 2);
		String email = eu.getDataFromExcel("Org", 4, 3);
		String industry = eu.getDataFromExcel("Org", 4, 4);
		CreateOrganization co = new CreateOrganization(driver);
		co.createorganization(Orgname, email, industry);
	}
}
