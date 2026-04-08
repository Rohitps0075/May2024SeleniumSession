package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class iFrameHandlingConcept {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver =new ChromeDriver();
		
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		
		By img=By.xpath("//img[contains(@title,'Vehicle-Registration-Forms-and-Examples')]");
		Actions act=new Actions(driver);
		
		act.click(driver.findElement(img)).perform();
		
		Thread.sleep(3000);
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));
		
		driver.findElement(By.cssSelector("#RESULT_TextField-1")).sendKeys("Rohit");
		

	}

}
