package Practice;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderHandling {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true)",
				driver.findElement(By.xpath("//p[contains(text(),'Date Picker 1')]")));

		driver.findElement(By.cssSelector("input#datepicker")).click();
		
		selectFutureDate("June 2027", 31);
		driver.quit();

	}

	public static void selectFutureDate(String expectedMonthandYear, int Day) {

		// to check 0 and less
		if (Day <= 0) {
			System.out.println("day selected is lessthan or equal to zreo " + Day);
			return;
		}
		if (Day > 31) {
			System.out.println("day selected is greaterthan 31 " + Day);
			return;
		}

		List<String> MonthsWith31Days = Arrays.asList("January", "March", "May", "July", "August", "October",
				"December");

		if (!MonthsWith31Days.contains(expectedMonthandYear)) {
			if (Day > 30) {
				System.out.println("This month only as 30 days " + Day);
				return;
			}
		}

		if (expectedMonthandYear.contains("February")) {
			int year = Integer.parseInt(expectedMonthandYear.split(" ")[1]);

			if (year % 4 == 0) {
				if (Day > 29) {
					System.out.println("February month does not have " + Day + " in this year " + year);
					return;
				}
			} else {
				if (Day > 28) {
					System.out.println("February month does not have " + Day + " in this year " + year);
					return;
				}
			}

		}

		String actualMonthandYear = driver.findElement(By.cssSelector("div.ui-datepicker-title")).getText();

		while (!actualMonthandYear.contains(expectedMonthandYear)) {
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			actualMonthandYear = driver.findElement(By.cssSelector("div.ui-datepicker-title")).getText();
		}
		selectDay(Day);

	}

	public static void selectDay(int Day) {
		driver.findElement(By.xpath("//a[text()='" + Day + "']")).click();
	}

}
