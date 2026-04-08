package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDragDrop {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/drag_and_drop");
		
		WebElement a=driver.findElement(By.id("column-a"));
		WebElement b=driver.findElement(By.id("column-b"));
	
		Thread.sleep(3000);
		Actions act=new Actions(driver);
		
		act.clickAndHold(a).moveToElement(b).release().build().perform();
		// build is used to combime all the actions together and perform will perform the action on the element
		//but at selenium4 it is mantody to write build . perform will take care of it.
		
		
		//another way
		Thread.sleep(3000);
		act.dragAndDrop(b, a).perform();
		
		
	}
}
