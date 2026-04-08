package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class framesHandling_2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		
		driver.findElement(By.xpath("//img[@title='Vehicle-Registration-Forms-and-Examples']")).click();
		Thread.sleep(3000);
		
		WebElement iFrame=driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]"));
		
		driver.switchTo().frame(iFrame);
		
		driver.findElement(By.id("RESULT_TextField-1")).sendKeys("David Warner");
		Thread.sleep(500);
		driver.findElement(By.id("RESULT_TextField-3")).sendKeys("Banglore");
		Thread.sleep(500);
		driver.findElement(By.id("RESULT_TextField-4")).sendKeys("01/11/2026");
		Thread.sleep(500);
		driver.findElement(By.id("RESULT_TextArea-5")).sendKeys("Hello world");
		Thread.sleep(500);
		driver.findElement(By.cssSelector(".file_upload#RESULT_FileUpload-6")).sendKeys("C:/Users/ShepurRo/Downloads/AutomationPractice.jpg");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@name='RESULT_TextField-8']")).sendKeys("David");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@name='RESULT_TextField-9']")).sendKeys("warner");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@name='RESULT_TextField-10']")).sendKeys("ABCDEFG");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@name='RESULT_TextField-11']")).sendKeys("122344462");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@name='RESULT_TextField-12']")).sendKeys("Banglore");
		Thread.sleep(500);
		WebElement Select=driver.findElement(By.id("RESULT_RadioButton-13"));
		Thread.sleep(500);
		
		Select s=new Select(Select);
		s.selectByVisibleText("Maryland");
		
		Thread.sleep(500);
		driver.findElement(By.id("RESULT_TextField-14")).sendKeys("35211");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@name='RESULT_TextField-15']")).sendKeys("989368272927");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@name='RESULT_TextField-16']")).sendKeys("abs123@gamil.com");
		Thread.sleep(500);
		driver.findElement(By.id("FSsubmit")).click();
		
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		System.out.println(driver.findElement(By.xpath("//p[contains(text(),'Interactive form loaded.')]")).getText());
	}

}
