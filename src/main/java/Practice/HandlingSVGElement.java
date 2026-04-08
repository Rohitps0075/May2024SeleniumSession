package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingSVGElement {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://petdiseasealerts.org/forecast-map#/");
		Thread.sleep(3000);
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'map-instance')]")));

		List<WebElement> usStates = driver.findElements(By.xpath(
				"//*[local-name()='svg' and @id='map-svg']//*[name()='g' and @id='features']//*[name()='g' and @id='regions']//*[name()='path']"));

		System.out.println(usStates.size());

		for (WebElement e : usStates) {
			String statesList = e.getAttribute("name");
			System.out.println(statesList);

			if(statesList.equals("Texas"))
			{
				e.click();
				break;
			}
			
		}

	}

}
