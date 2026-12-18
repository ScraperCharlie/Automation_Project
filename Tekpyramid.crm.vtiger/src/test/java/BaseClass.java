import org.junit.AfterClass;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import genericUtility.DataBaseUtility;
import genericUtility.ExcelUtility;
import genericUtility.FileUtility;

public class BaseClass {
DataBaseUtility db= new  DataBaseUtility();
ExcelUtility eu = new ExcelUtility();
FileUtility fu= new FileUtility();
public WebDriver driver;
public static WebDriver sd;

@BeforeSuite
public void bsConifg() {
	System.out.println("Database connected");
}

@BeforeTest
public void btConfig() {
	System.out.println("Before Test configuration");
}

@BeforeClass
public void bcConfig() {
	System.out.println("Driver launched");
}

@BeforeMethod
public void bmConfig() {
	System.out.println("Login successful");
}

@AfterMethod
public void amConfig() {
	System.out.println("Logout successful");
}

@AfterClass
public void acConfig() {
	System.out.println("Driver Closed");
}

@AfterTest
public void atConfig() {
	System.out.println("After Test configuration");
}

@AfterSuite
public void asConfig() {
	System.out.println("DataBase not connected");
}
}
