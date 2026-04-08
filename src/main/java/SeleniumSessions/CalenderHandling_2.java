package SeleniumSessions;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CalenderHandling_2 {

	static WebDriver driver;
	

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://seleniumpractise.blogspot.com/2016/08/");

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)",
				driver.findElement(By.xpath("//h1[contains(text(),'Calendar Handle')]")));
		driver.findElement(By.cssSelector("input#datepicker")).click();
		// selectDate(30);

		selectFutureDate("February 2026", 29);

	}

	public static void selectFutureDate(String expectedMonthandYear, int Day) {

		if (Day <= 0) {
			System.out.println("you have selected the date that is lessthan or equal to zreo " + "=" + Day);
			return;
		}

		if (Day > 31) {
			System.out.println("you have selected the date that is greaterthan 31 " + "=" + Day);
			return;
		}

		List<String> monthsWithDay31 = Arrays.asList("January", "March", "May", "July", "August", "October",
				"December");

		if (!monthsWithDay31.contains(expectedMonthandYear)) {
			if (Day > 30) {
				System.out.println(
						"you have selected the date that is greaterthan or equal to 31 for this particualr month "
								+ monthsWithDay31 + "=" + Day);
				return;
			}
		}

		if (expectedMonthandYear.contains("February")) {
			int year = Integer.parseInt(expectedMonthandYear.split(" ")[1]);

			if (year % 4 == 0) {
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

		String actualMonthandYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();

		while (!actualMonthandYear.contains(expectedMonthandYear)) {
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			actualMonthandYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();
		}

		selectDate(Day);

	}

	public static void selectDate(int Day) {
		driver.findElement(By.xpath("//a[text()='" + Day + "']")).click();
	}

}
