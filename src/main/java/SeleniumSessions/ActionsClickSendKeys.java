package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClickSendKeys {
static WebDriver driver;

public static void main(String[] args) {
	
	driver=new ChromeDriver();
	
	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	
	By firstName=By.id("input-firstname");
	By ContinueButton=By.xpath("//input[@class='btn btn-primary']");
	
	Actions act=new Actions(driver);
	
	// we have 2 overloaded sendkeys method
	//1) act.sendKeys(CharSequence...keys)--->when we land on the page where ever the cursor is there in that place the text/value will be entered.
	//2)act.sendKeys(WebElement target, CharSequence...keys)---> for the method we have to specify the where exactly the text/value should be enetered by provideing element location
	// generally we use option2
	
	act.sendKeys(driver.findElement(firstName), "Rohit Shepur Nirmala").perform();
	
	// similarelly in click() we have 2
	//act.click()--->when we land on the page this method will click where ever the cursor is presenet.
	//act.click(WebElement)---> this method will clcim on the specifi element where we have to provide the location of the element
	// we use option 2
	
	act.click(driver.findElement(ContinueButton)).perform();
	
	
	/*difference b/w Webelemnet sendkeys and actions-sendekys
	 * 
	 * W-s-->will directly send the value
	 * a-s-->move--click--send keys(this will first click on the element then it will enter the value.)
	 * 
	 * W-s--> will not return any value
	 * a-s--> will return action
	 * 
	 * 
	 * 
	 * 
	 */


}
public static void doActionsClick(By Locators)
{
	Actions act=new Actions(driver);
	act.click(driver.findElement(Locators)).perform();
}

public static void doActionsSendkeys(By Locators,String value)
{
	Actions act=new Actions(driver);
	act.sendKeys(getElement(Locators), value).perform();
}
public static WebElement getElement(By Locators)
{
	return driver.findElement(Locators);
}

}
