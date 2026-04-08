package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class iframeHandling {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//js.executeScript("window.scrollTo(0,document.body.scrollHeight/2)");
		
		Thread.sleep(3000);
		
		driver.findElement(By.cssSelector("div#imageTemplateContainer")).click();
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));
		
		driver.findElement(By.id("RESULT_TextField-1")).sendKeys("Devon");
		
		driver.findElement(By.id("RESULT_TextField-3")).sendKeys("Brow");
		
		driver.findElement(By.cssSelector("input.text_field.calendar_field.hasDatepicker")).sendKeys("01/01/2026");
		
		driver.findElement(By.id("RESULT_TextArea-5")).sendKeys("Hello i a filling the from");
		
		driver.findElement(By.cssSelector("input.file_upload")).sendKeys("C:/Users/ShepurRo/Downloads/AutomationPractice.jpg");
		
		driver.findElement(By.id("RESULT_TextField-8")).sendKeys("devon");
		
		driver.findElement(By.id("RESULT_TextField-9")).sendKeys("Brow");
		
		driver.findElement(By.id("RESULT_TextField-10")).sendKeys("801 tom Martin Dr");
		
		driver.findElement(By.id("RESULT_TextField-11")).sendKeys("Birmingham");
		
		driver.findElement(By.id("RESULT_TextField-12")).sendKeys("Birmingham");
		
		Select s=new Select(driver.findElement(By.id("RESULT_RadioButton-13")));
		
		s.selectByVisibleText("Hawaii");
		
		driver.findElement(By.id("RESULT_TextField-14")).sendKeys("35211");
		
		//driver.findElement(By.id("RESULT_TextField-15")).sendKeys("9876543211");
		
		Actions act=new Actions(driver);
		
		//act.scrollToElement(driver.findElement(By.xpath("//input[@id='RESULT_TextField-16']"))).perform();
		
		String phNumber= "9876543211";
		By Email=By.id("RESULT_TextField-15");
	
		char ch[]=phNumber.toCharArray();
		
		for(char c:ch)
		{
			act.sendKeys(driver.findElement(Email), String.valueOf(c)).pause(200).perform();
		}
		
		
		driver.findElement(By.xpath("//input[@id='RESULT_TextField-16']")).sendKeys("devon123@gmail.com");
		//driver.findElement(By.id("FSsubmit")).click();
		
		//driver.quit();
	
		
	}
}
