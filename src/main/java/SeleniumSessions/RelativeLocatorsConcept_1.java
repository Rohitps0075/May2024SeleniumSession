package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.openqa.selenium.support.locators.RelativeLocator.with;
public class RelativeLocatorsConcept_1 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		WebElement below=driver.findElement(By.xpath("//label[text()='E-Mail Address']"));
		
		WebElement above=driver.findElement(By.xpath("//label[text()='Password']"));
		
		WebElement right=driver.findElement(By.xpath("//div[@class='well']/h2[text()='New Customer']"));
		
		WebElement left=driver.findElement(By.xpath("//a[text()='Address Book']"));
		
		
		
		//driver.findElement(with(By.id("input-email")).below(below)).sendKeys("Rohit Below");
		
		//driver.findElement(with(By.id("input-email")).above(above)).sendKeys("Rohit Above");
		
		//driver.findElement(with(By.id("input-email")).toLeftOf(left)).sendKeys("Rohit Left");
		
		//driver.findElement(with(By.id("input-email")).toRightOf(right)).sendKeys("Rohit Right");
		
		
		driver.findElement(with(By.id("input-email")).near(left)).sendKeys("Rohit Near By");
		
	
	
	
	
	}

}
