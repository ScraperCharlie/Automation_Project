package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrganization {
@FindBy(xpath = "//input[@name='accountname']")
private WebElement OrganizationName;
@FindBy(xpath = "//input[@name='website']")
private WebElement Website;
@FindBy(xpath = "//input[@id='phone']")
private WebElement PhoneNumber;
@FindBy(xpath = "//select[@name='industry']")
private WebElement Industry;
@FindBy(xpath = "//select[@name='accounttype']")
private WebElement AccountType;
@FindBy(xpath = "//input[@value='T']")
private WebElement GroupRadioButton;
@FindBy(xpath = "//select[@name='assigned_user_id']")
private WebElement AssignedToDropDown;
@FindBy(xpath = "//input[@id='email1']")
private WebElement Email;
@FindBy(xpath = "//select[@name='rating']")
private WebElement Rating;
@FindBy(xpath = "//input[@title='Save [Alt+S]']")
private WebElement SaveButton;
@FindBy(xpath = "//input[@title='Cancel [Alt+X]']")
private WebElement CancelButton;

public CreateOrganization(WebDriver driver) {
	
	PageFactory.initElements(driver,this);
}

public WebElement getOrganization() {
	return OrganizationName;
}
public WebElement getWebsite() {
	return Website;
}
public WebElement getPhoneNumber() {
	return PhoneNumber;
}
public WebElement getIndustry() {
	return Industry;
}
public WebElement getAccountType() {
	return AccountType;
}
public WebElement getGroupRadioButton() {
	return GroupRadioButton;
}
public WebElement getAssignedToDropDown() {
	return AssignedToDropDown;
}
public WebElement getEmail() {
	return Email;
}
public WebElement getRating() {
	return Rating;
}
public WebElement getSaveButton() {
	return SaveButton;
}
public WebElement getCancelButton() {
	return CancelButton;
}
public void createorganization(String Orgname,String acType) {
	getOrganization().sendKeys(Orgname);
	getAccountType().sendKeys(acType);
}
public void createorganization(String Orgname,String email,String industry) {
	getOrganization().sendKeys(Orgname);
	getEmail().sendKeys(email);
	getIndustry().sendKeys(industry);
}
public void createorganization(String Orgname,String phNo,String web,String rating) {
	getOrganization().sendKeys(Orgname);
	getPhoneNumber().sendKeys(phNo);
	getWebsite().sendKeys(web);
	getRating().sendKeys(rating);
}
}
