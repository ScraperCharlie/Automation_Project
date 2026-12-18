package genericUtility;


import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.xml.XmlTest;

import objectRepo.Homepage;
import objectRepo.LoginPage;
@Listeners(genericUtility.ListenerImpliments.class)
public class BaseClass {
	DataBaseUtility dbu= new DataBaseUtility();
	WebDriverUtility wbu = new WebDriverUtility();
	FileUtility fu= new FileUtility();
	public static WebDriver driver;
	public static WebDriver sdriver;
	@BeforeSuite(alwaysRun = true)
	public void bsConfig() throws Exception {
		
//	dbu.getDataFromDB();
		System.out.println("DataBase connected");
	}
	
@BeforeClass(alwaysRun = true)
public void bcConfig(XmlTest test) throws Exception {

    String browser = test.getParameter("browser");
    if(browser == null) {
        browser = "chrome";
    }

	if(browser.equalsIgnoreCase("chrome")) {
		driver= new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("edge")){
		 driver= new EdgeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		driver= new FirefoxDriver();
	}
	else{
		driver= new ChromeDriver();
	}
	Threadlocal.setDriver(driver);
	wbu.maximizeWindow(driver);
	wbu.implicitWait(driver);
	String url = fu.getDataFromProperties("url");
	wbu.launchUrl(driver, url);
	System.out.println("Browser and url launched");
	Assert.assertEquals(driver.getCurrentUrl(),url,"Url is not launched");
}


@BeforeMethod(alwaysRun = true)
public void bmConfig() throws Exception {
	LoginPage lp= new LoginPage(driver);
	String userName = fu.getDataFromProperties("userName");
	String passWord=fu.getDataFromProperties("passWord");
	lp.giveusername(userName, passWord);
	
	System.out.println("Login successful");
	Assert.assertEquals(driver.getCurrentUrl().contains("Home"),driver.getTitle().contains("ACOE"),"Login unsuccessful");
}

@AfterMethod(alwaysRun = true  )
public void amConfig() {
	Homepage hp= new Homepage(driver);
	hp.logout(driver);
	System.out.println("Logout successful");
}


@AfterClass(alwaysRun = true)
public void acConfig() {
	 if(driver != null) {
	        wbu.closeBrowser(driver);
	 }
	System.out.println("Browser closed");
}

@AfterSuite(alwaysRun = true)
public void asConfig() throws SQLException {
//	dbu.closeDatabase();
	System.out.println("DataBase is closed");
}
}

