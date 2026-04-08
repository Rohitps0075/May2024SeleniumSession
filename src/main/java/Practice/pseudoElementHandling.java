package Practice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class pseudoElementHandling {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String jsPath="return window.getComputedStyle(document.querySelector(\"label[for='input-password']\"),'::before').getPropertyValue('content')";
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		String astrickValue=js.executeScript(jsPath).toString();
		
	
		String[] ch=astrickValue.split("");
		
		
				System.out.println(ch[1]);
		
		
		
		
	}

}
