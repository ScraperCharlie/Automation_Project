package organization;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import objectRepo.CreateOrganization;
import objectRepo.Homepage;
import objectRepo.Organization;
@Listeners(genericUtility.ListenerImpliments.class)
public class TC_01 extends BaseClass {
@Test(retryAnalyzer = genericUtility.RetryAnalyzer.class)
public void tc_01() throws Exception {
	Homepage hp= new Homepage(driver);
	hp.org();
	Organization org= new Organization(driver);
	org.ClickOnOrg();
	
    ExcelUtility ex= new ExcelUtility();
  String firstname = ex.getDataFromExcel("org", 1, 2);
   String phno = ex.getDataFromExcel("org", 1, 3);
   
   CreateOrganization co= new CreateOrganization(driver);
   co.createorganization(firstname, phno);
}
}
