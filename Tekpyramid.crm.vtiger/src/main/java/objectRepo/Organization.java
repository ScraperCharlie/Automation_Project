package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Organization {
@FindBy(xpath = "//img[@alt='Create Organization...']")
private WebElement CreateOrganization;
@FindBy(xpath = "//input[@class='txtBox']")
private WebElement SearchBox;
@FindBy(xpath = "//input[@value=' Search Now ' and @name='submit']")
private WebElement SearchButton;

public Organization(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getCreateOrganization() {
	return CreateOrganization;
}
public WebElement getSearchBox() {
	return SearchBox;
}
public WebElement getSearchButton() {
	return SearchButton;
}
public void ClickOnOrg() {
	getCreateOrganization().click();
}
public void search(String value) {
	getSearchBox().sendKeys(value);
}
public void clickOnSearchButton() {
	getSearchButton().click();
}
}
