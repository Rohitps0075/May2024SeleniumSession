package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class HeadLessConcept {

	
	public static void main(String[] args) {
		
		
		ChromeOptions co=new ChromeOptions();
		//co.addArguments("--headless");
		co.addArguments("--incognito");
		
		FirefoxOptions fo=new FirefoxOptions();
		//fo.addArguments("--headless");
		fo.addArguments("--incognito");
		
		EdgeOptions eo=new EdgeOptions();
		//eo.addArguments("--headless");
		eo.addArguments("--inprivate");
		
		// for safari headless will not applicable.
		
//		WebDriver driver=new ChromeDriver(co);
//		WebDriver driver=new FirefoxDriver(fo);
		WebDriver driver=new EdgeDriver(eo);
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
//		System.out.println("Browser Launched in Headless Mode");
		System.out.println("Browser Launched in Incognito Mode");
		System.out.println(driver.getTitle());
		driver.quit();
		
		
		// headless mode
		// browser will not be visiable.
		// testing will happens behind the scene
		// this approach bit faster because browser is not visable.
		// this is not a recommended one because end user will not use the application in headless mode, 
		
		
		
		// for headless we use the argument as --headless
		// for incognito we uses the argument as --incognito (chrome and firefox) --inprivate(Edge)
		
		// --headless and --incognito/--inprivate these arguments are called as switches.
		
		
		// lets develop this code in our frame work.
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
}
