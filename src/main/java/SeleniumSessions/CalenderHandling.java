package SeleniumSessions;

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

		selectFutureDate("February 2027", 29);

	}

	public static void selectFutureDate(String expectedMonthandYear, int Day) {

		/*
		 * need some check point for what if user pass the value as 0 what if user pass
		 * the value >31 for some months will have 31days what if user pass the value
		 * >30 for some months will have 30days what if the user select >29 for feb with
		 * 28days what if the user select >28 for the feb with 29 days
		 */

		List<String> monthsWith31Days = Arrays.asList("January", "March", "May", "July", "August", "October",
				"December");

		if (!monthsWith31Days.contains(expectedMonthandYear)) {
			if (Day > 30) {
				System.out.println("please pass the right date " + Day);
				return;
			}
		}
		if (expectedMonthandYear.contains("February")) {

			int year = Integer.parseInt(expectedMonthandYear.split(" ")[1]);

			boolean isLeapYear = (year % 4 == 0);

			if (isLeapYear) {
				if (Day > 29) {
					System.out.println("Invalid date. February " + year + " has only 29 days.");
					return;
				}
			} else {
				if (Day > 28) {
					System.out.println("Invalid date. February " + year + " has only 28 days.");
					return;
				}
			}
		}

		if (Day <= 0) {
			System.out.println("please pass the right date " + Day);
			return;
		}

		if (Day > 31) {
			System.out.println("please pass the right date " + Day);
			return;
		}
		String acutalMonthandYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
		System.out.println(acutalMonthandYear);
		while (!acutalMonthandYear.contains(expectedMonthandYear)) {
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			acutalMonthandYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
		}

		selectDate(Day);

	}

	public static void selectDate(int Day) {
		driver.findElement(By.xpath("//a[text()='" + Day + "']")).click();
	}
}
