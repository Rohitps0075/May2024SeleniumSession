package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Fill_all_details_register_page_Sendkeys_Click_gneric_Mehd {

	public static void main(String[] args) {
		BrowserUtil butil=new BrowserUtil();
		WebDriver driver=butil.initilizeBrowser("edge");
		
		butil.luanchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		By Firstname=By.id("input-firstname");
		By Lastname=By.id("input-lastname");
		By Email=By.name("email");
		By Telephone=By.id("input-telephone");
		By password=By.name("password");
		By confirmpassword=By.name("confirm");
		By Agree=By.name("agree");
		By continuebutton=By.xpath("//*[@id=\"content\"]/form/div/div/input[2]");
		
		Elementutil eutil=new Elementutil(driver);
		
		eutil.dosendKeys(Firstname, "Rohit");
		eutil.dosendKeys(Lastname, "Shepur");
		eutil.dosendKeys(Email, "rohit12345@gmail.com");
		eutil.dosendKeys(Telephone, "9876543210");
		eutil.dosendKeys(password, "qwerty");
		eutil.dosendKeys(confirmpassword, "qwerty");
		eutil.doClick(Agree);
		eutil.doClick(continuebutton);
		
		System.out.println(driver.findElement(By.tagName("h1")).getText());
		
		butil.quitBrowser();
		
		
		
		

	}

}
