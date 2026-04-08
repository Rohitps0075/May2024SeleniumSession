package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsPractice_1 {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {


		 driver=new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");
		Thread.sleep(3000);
		
		WebElement ele1=driver.findElement(By.xpath("//a[text()='Solutions' and @class='nav-link']"));
		WebElement ele2=driver.findElement(By.xpath("//a[contains(text(),'Surveys ')]"));
		
		
		Actions act=new Actions(driver);
		act.moveToElement(ele1).perform();
		
		ele2.click();
		
				
	}

	public static void PArentChildMeanu(By Locators)
	{
		Actions act=new Actions(driver);
		act.moveToElement(driver.findElement(Locators)).perform();
	}
}
