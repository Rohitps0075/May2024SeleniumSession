package Practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitForElements {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		By links = By.cssSelector("footer a");

		List<WebElement> allLinks = waitforvisibilityofElements(10, links);

		int count = allLinks.size();
		System.out.println(count);

		By pageLinks = By.cssSelector("header div");
		List<WebElement> page_links = waitforElementsPresence(10, pageLinks);
		System.out.println(page_links.size());
	}

	public static List<WebElement> waitforvisibilityofElements(int timeouts, By Locators) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeouts));

		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(Locators));

		// this method will retun list<webElement>
		// the visibility of all element located by method will check all the elements
		// are present on the web page.

	}

	public static List<WebElement> waitforElementsPresence(int timeouts, By Locators) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeouts));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(Locators));

		
		// presence of all element located method will check at least one element is present on the webpage
	}

}
