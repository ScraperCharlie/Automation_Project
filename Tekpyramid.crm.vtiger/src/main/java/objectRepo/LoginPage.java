package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
@FindBy (xpath = "//input[@name='user_name']")
private WebElement UserName;

@FindBy(xpath = "//input[@name='user_password']")
private WebElement PassWord;

@FindBy(xpath = "//input[@value='Login' and @id='submitButton']")
private WebElement Login;

public LoginPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getUserName() {
	return UserName;
}
public WebElement getPassWord() {
	return PassWord;
}
public WebElement getLogin() {
	return Login;
}
public void giveusername(String userName,String passWord) {
	getUserName().sendKeys(userName);
	getPassWord().sendKeys(passWord);
	getLogin().click();
}

}
