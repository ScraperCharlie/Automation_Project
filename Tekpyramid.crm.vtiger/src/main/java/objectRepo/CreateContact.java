package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class CreateContact {
@FindBy(xpath = "//input[@name='firstname']")private WebElement FirstName;
@FindBy(xpath = "//input[@name='lastname']")private WebElement LastName;
@FindBy(xpath = "//input[@name='mobile']")private WebElement MobileNumber;
//@FindBy(xpath = "//input[@name='account_name']")private WebElement AcName;
@FindBy(xpath = "//tbody/tr[5]/td[2]/img[1]")private WebElement AddButton;
@FindBy(xpath = "//input[@name='email']")private WebElement Email;
@FindBy(xpath = "//input[@name='birthday']")private WebElement D_O_B;
@FindBy(xpath = "//input[@name='support_start_date']")private WebElement StartDate;
@FindBy(xpath = "//input[@id='title']") private WebElement Title;
//@FindBy(id = "search_txt")private WebElement SearchBox;
//@FindBy(xpath = "//input[@name='search']")private WebElement SearchButton;


public CreateContact(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getFirstName() {
	return FirstName;
}
public WebElement getLastName() {
	return LastName;
}
public WebElement getMobileNumber() {
	return MobileNumber;
}
//public WebElement getAcName() {
//	return AcName;
//}
public WebElement getAddButton() {
	return AddButton;
}
public WebElement getEmail() {
	return Email;
}
public WebElement getD_O_B() {
	return D_O_B;
}
public WebElement getStartDate() {
	return StartDate;
}

public WebElement getTitle() {
	return Title;
}
//public WebElement getSearchBox() {
//	return SearchBox;
//}
//public WebElement getSearchButton() {
//	return SearchButton;
//	
//}
public void creatingNewContacts(String lastName,String phNo) {
	getLastName().sendKeys(lastName);
	getMobileNumber().sendKeys(phNo);
}

public void creatingNewContacts(String lastName,String email,String Title) throws InterruptedException {
	getLastName().sendKeys(lastName);
	getEmail().sendKeys(email);
	getTitle().sendKeys(Title);
	
	getAddButton().click();
	
}

public void creatingNewContacts(String Title,String lastName,String dob,String startdate) {

	getLastName().sendKeys(lastName);
	getTitle().sendKeys(Title);
	getD_O_B().sendKeys(dob);
	getStartDate().sendKeys(startdate);
}

}
