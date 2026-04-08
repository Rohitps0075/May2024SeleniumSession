package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsPractice_2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.bigbasket.com/");
		WebElement level1=driver.findElement(By.xpath("(//span[text()='Shop by'])[2]"));
		WebElement level2=driver.findElement(By.xpath("(//a[text()='Pharmacy & Wellness'])[2]"));
		WebElement level3=driver.findElement(By.xpath("//a[contains(text(),'RX Medicine')]"));
		WebElement level4=driver.findElement(By.xpath("//a[text()='Assorted Meds']"));
		
		
		level1.click();
		Thread.sleep(1500);
		
		Actions act=new Actions(driver);
		
		act.moveToElement(level2).perform();
		Thread.sleep(1500);
		act.moveToElement(level3).perform();
		Thread.sleep(1500);
		level4.click();
		
		
	}

}
