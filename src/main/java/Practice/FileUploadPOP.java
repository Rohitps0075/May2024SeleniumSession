package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUploadPOP {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://omayo.blogspot.com/search?q=");
		
		WebElement chooseFile=driver.findElement(By.id("uploadfile"));
		Actions act=new Actions(driver);
		act.scrollToElement(chooseFile).perform();
		
		chooseFile.sendKeys("C:/Users/ShepurRo/Downloads/AutomationPractice.jpg");

		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.qaplayground.com/practice/upload-download");
		driver.findElement(By.id("file-Upload")).sendKeys("C:/Users/ShepurRo/Downloads/AutomationPractice.jpg");
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://practice.expandtesting.com/upload");
		driver.findElement(By.id("fileInput")).sendKeys("C:/Users/ShepurRo/Downloads/AutomationPractice.jpg");
		
	}

}
