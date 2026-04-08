package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class isdisplayed_enabled_Selected_using_generic_methods {

	public static void main(String[] args) {

		BrowserUtil butil=new BrowserUtil();
		WebDriver driver=butil.initilizeBrowser("chrome");
		butil.luanchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		Elementutil eutil=new Elementutil(driver);
		
		
		By Firtname=By.id("input-firstname");
		By Firtname2=By.id("input-firstname11");//wrong value
		
		By Lastname=By.id("input-lastname");
		By Lastname2=By.id("input-lastname11");//wrong value
	
		
		By CheckBox=By.name("agree");
		
		By CheckBox2=By.name("agree22");//wrong value
		
		
		boolean b1=eutil.isElementDisplayed(Firtname);
		System.out.println(b1);
		
		boolean b4=eutil.isElementDisplayed(Firtname2);
		System.out.println("wrong locator "+b4);
		
		
		
		boolean b2=eutil.isElementEnabled(Lastname);
		System.out.println(b2);
		boolean b5=eutil.isElementEnabled(Lastname2);
		System.out.println("wrong locator "+b5);
		
		
		driver.findElement(CheckBox).click();
		
		boolean b3=eutil.isElementSelected(CheckBox);
		System.out.println(b3);
		
		boolean b6=eutil.isElementSelected(CheckBox2);
		System.out.println("wrong locator "+b6);
		
		driver.quit();
		
		
		
		
		
	}

}
