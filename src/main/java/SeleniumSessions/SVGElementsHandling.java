package SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SVGElementsHandling {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		
		driver.get("https://petdiseasealerts.org/forecast-map#/");
		Thread.sleep(4000);
		/*
		 * 
		 * SVG elements we can't handle them using normal xpath we need to handles using a special xpath
		 * see below example
		 * automate to get all the states in USA.
		 */
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'map-instance')]")));
		
		
		String allStates="//*[local-name()='svg' and @id='map-svg']//*[name()='g' and @id='regions']//*[name()='g'and @class='region']//*[name()='path']";
		
		List<WebElement> listofStates=driver.findElements(By.xpath(allStates));
		
		int totalstate=listofStates.size();
		System.out.println(totalstate);
		
		Actions act=new Actions(driver);
		
		for(WebElement e: listofStates)
		{
			//act.moveToElement(e).perform();
			String nameAttr=e.getAttribute("name");
			System.out.println(nameAttr);
			
			if(nameAttr.contains("Montana"))
			{
				act.click(e).perform();
				break;
			}
			Thread.sleep(500);
		}
		
		
		/*
		 * for svg element we write the xpath like below
		 * 
		 * 
		 *//*[local-name()='svg']//*[name()='tagname']
		 *first we write for parent then follwoed by child.
		 *css will not work we need to write special type of xpath.
		 */
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
