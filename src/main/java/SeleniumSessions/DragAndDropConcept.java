package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropConcept {

	static WebDriver driver;
	
	public static void main(String[] args) {

		driver=new ChromeDriver();
		
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		
		By draggable=	By.id("draggable");
		By droppable=   By.id("droppable");
		
		Actions act=new Actions(driver);
		
		act.clickAndHold(driver.findElement(draggable))
			.moveToElement(driver.findElement(droppable))
				.release()
					.build()
						.perform();
		
		// we can write like this also 
		Action dragAndDrop=act.clickAndHold(driver.findElement(draggable))
		.moveToElement(driver.findElement(droppable))
			.release()
				.build();
		dragAndDrop.perform();
					
		
		// here build will combine all the actions together and perform will perform the action the elements
		// upto selenium4 it was mandatory to right build but after selenium 4 without build also we can perfrom the multiple actions.
		// because the perfrom will internall take care of build.
		
		// return type of build is Action
		// Action is a interface and Actions is a class both or not same.
		
		//Actions class is used to achive builder pattern using method chaining to perfrom various action in a sequence
		//Action is a interface will return singe or composite action which can be used for later to perform 
		
		// another way of drag and drop
		
		act.dragAndDrop(driver.findElement(draggable), driver.findElement(droppable)).perform();
		
		
		
	}

}
