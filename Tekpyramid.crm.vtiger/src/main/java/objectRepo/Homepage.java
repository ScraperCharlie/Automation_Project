package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class Homepage {
@FindBy(xpath = "//a[text()='Organizations']")
private WebElement Organizations;
@FindBy(xpath = "//a[text()='Contacts']")
private WebElement Contacts;
@FindBy(xpath = "//a[text()='Leads']")
private WebElement Leads;
@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
private WebElement Icon;
@FindBy(xpath = "//a[text()='Sign Out']")
private WebElement SignOut;
public Homepage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public WebElement getOrganizations() {
	return Organizations;
}
public WebElement getContacts() {
	return Contacts;
}
public WebElement getLeads() {
	return Leads;
}
public WebElement getIcon() {
	return Icon;
}
public WebElement getSignOut() {
	return SignOut;
}
public void org() {
	getOrganizations().click();
}
public void cont() {
	getContacts().click();
}
public void lead() {
	getLeads().click();
}
public void logout(WebDriver driver) {
	WebDriverUtility wdu= new WebDriverUtility();
	wdu.mouseHoverActions(driver,getIcon());
	SignOut.click();
}

}
