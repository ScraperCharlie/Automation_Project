package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contact {
@FindBy(xpath = "//img[@title='Create Contact...']")
private WebElement CreateContact;
@FindBy (xpath = "//input[@class='txtBox']")
private WebElement SearchBox;
@FindBy(xpath = "//input[@name='submit']")
private WebElement SearchButton;

public Contact(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getCreateContact() {
	return CreateContact;
}
public WebElement getSearchBox() {
	return SearchBox;
}
public WebElement getSearchButton() {
	return SearchButton;
	
}
public void clickOnCreateContact() {
	getCreateContact().click();
}
public void search(String value) {
	getSearchBox().sendKeys(value);
}
public void clickOnSearchButton() {
	getSearchButton().click();
}  
}
