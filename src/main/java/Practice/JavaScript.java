package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class JavaScript {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new FirefoxDriver();
		
		driver.get("https://selectorshub.com/xpath-practice-page/");
		
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		System.out.println(js.executeScript("return document.title").toString());
		System.out.println(js.executeScript("return document.URL").toString());
		System.out.println(js.executeScript("return document.documentElement.innerText").toString());
		
		Thread.sleep(3000);
		
		driver.navigate().to("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		Thread.sleep(2000);
		
		js.executeScript("history.go(-1)");
		Thread.sleep(2000);
		js.executeScript("history.go(1)");
		Thread.sleep(2000);
		js.executeScript("history.go(0)");
		Thread.sleep(2000);
		js.executeScript("history.go(-1)");
		Thread.sleep(2000);

		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(document.body.scrollHeight,0)");
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(0,document.body.scrollHeight/2)");
		Thread.sleep(2000);

		js.executeScript("arguments[0].scrollIntoView(true)",driver.findElement(By.xpath("//span[text()='Get In Touch']")));
		Thread.sleep(2000);

		js.executeScript("arguments[0].style.border='3px solid red'",driver.findElement(By.xpath("//span[text()='Get In Touch']")) );
		
		
		
		
		

		
	}

}
