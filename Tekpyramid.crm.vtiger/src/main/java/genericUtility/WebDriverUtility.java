package genericUtility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class WebDriverUtility {
	
public void maximizeWindow(WebDriver driver) {
	driver.manage().window().maximize();
}

public void implicitWait(WebDriver driver) {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
}
public void launchUrl(WebDriver driver,String url) {
	driver.get(url);
}
public void refreshWebPage(WebDriver driver) {
	driver.navigate().refresh();
	
}
public void closeBrowser(WebDriver driver) {
	driver.quit();
}
public void selectOptionByValue(WebElement ele,String value) {
	Select s  = new Select(ele);
	s.selectByValue(value);
}
public void selectOptionByIndex(WebElement ele,int index) {
	Select s  = new Select(ele);
	s.selectByIndex(index);
}
public void mouseHoverActions(WebDriver driver,WebElement ele) {
	Actions a = new Actions(driver);
	a.moveToElement(ele).perform();
}
public void rightClick(WebDriver driver,WebElement ele) {
	Actions a = new Actions(driver);
	a.contextClick(ele).perform();
}
public void scrollWebpage(WebDriver driver,WebElement ele) {
	Actions a= new Actions(driver);
	a.scrollToElement(ele).perform();
}
public void acceptAlert(WebDriver driver) {
	driver.switchTo().alert().accept();
}
public void cancelAlert(WebDriver driver) {
	driver.switchTo().alert().dismiss();
}
public void switchToFrameUsingIndex(WebDriver driver,int index) {
	driver.switchTo().frame(index);
}
public void switchToFrameUsingNameOrId(WebDriver driver,String NmaeorId) {
	driver.switchTo().frame(NmaeorId);
}
public void switchToAnotherTab(WebDriver driver) {
	String parentWindowId = driver.getWindowHandle();
	Set<String> allWindowId = driver.getWindowHandles();
	for(String window:allWindowId) {
		if(!window.equals(parentWindowId)){
			driver.switchTo().window(window);
		}
	}
	driver.switchTo().window(parentWindowId);
}
public String takeScreenshotOfWebpage(WebDriver driver) throws Exception {
	TakesScreenshot ts = (TakesScreenshot)Threadlocal.getDriver();
	String src = ts.getScreenshotAs(OutputType.BASE64);
	return src;
}

}
