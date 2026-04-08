package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionsUseOFTab {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver=new ChromeDriver();
		
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
	By Fn=	By.id("input-firstname");
		
		Actions act=new Actions(driver);
		
		Action registerpage=act.sendKeys(driver.findElement(Fn), "Rohit")
			.sendKeys(Keys.TAB)
				.sendKeys("Shepur")
					.sendKeys(Keys.TAB)
						.sendKeys("Rohitrohit@gmail.com")
						.sendKeys(Keys.TAB)
						.sendKeys("1527393930")
						.sendKeys(Keys.TAB)
						.sendKeys("ABCDEF")
						.sendKeys(Keys.TAB)
						.sendKeys("ABCDEF")
						.sendKeys(Keys.TAB).pause(200)
						.sendKeys(Keys.TAB).pause(200)
						.sendKeys(Keys.TAB).pause(200)
						.sendKeys(Keys.SPACE)
						.sendKeys(Keys.TAB).pause(200)
						.sendKeys(Keys.ENTER)
						.build();
		
		registerpage.perform();
		
//		Thread.sleep(1500);
//		
//		act.sendKeys(Keys.TAB).perform();
//		
//		act.sendKeys("Shepur").perform();
//		
//		Thread.sleep(1500);
//		
//		act.sendKeys(Keys.TAB).perform();
//		
//		act.sendKeys("Rohitrohit@gmail.com").perform();
//	
//		Thread.sleep(1500);
//		
//		act.sendKeys(Keys.TAB).perform();
//		
//		act.sendKeys("1527393930").perform();
//		
//		Thread.sleep(1500);
//		act.sendKeys(Keys.TAB).perform();
//		
//		act.sendKeys("ABCDEF").perform();
//		Thread.sleep(1500);
//		act.sendKeys(Keys.TAB).perform();
//		act.sendKeys("ABCDEF").perform();
//		
//		act.sendKeys(Keys.TAB).perform();
//		Thread.sleep(1000);
//		act.sendKeys(Keys.TAB).perform();
//		Thread.sleep(1000);
//		act.sendKeys(Keys.TAB).perform();
//		act.sendKeys(Keys.SPACE).perform();
//		Thread.sleep(1000);
//		act.sendKeys(Keys.TAB).perform();
//		act.sendKeys(Keys.ENTER).perform();
		
		
	}

}
