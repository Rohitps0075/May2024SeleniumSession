package Practice;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderHandling_concept {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true)",
				driver.findElement(By.xpath("//p[contains(text(),'Date Picker 1')]")));

		driver.findElement(By.cssSelector("input#datepicker")).click();

		// selectDate(30);
		selectFutureDate("February 2026", 31);
	}

	public static void selectFutureDate(String expectedMonthAndYear, int Date) {
		// here we nee to add check point date<=0, date>31, months with only 30days, feb
		// months with 28 and 29 days

//		String year = expectedMonthAndYear.split(" ")[1];

		if (expectedMonthAndYear.contains("February")) {
			int year = Integer.parseInt(expectedMonthAndYear.split(" ")[1]);

			if (year % 4 == 0) {
				if (Date > 29) {
					System.out.println("this year february has only 29 days");
					return;
				}
			} else {
				if (Date > 28) {
					System.out.println("This year february has only 29 days");
					return;
				}
			}

		}

		List<String> MonthsWith_31_Days = Arrays.asList("January", "March", "May", "July", "August", "October",
				"December");

		if (!MonthsWith_31_Days.contains(expectedMonthAndYear)) {
			if (Date > 30) {
				System.out.println("This months only has 30 days");
				return;
			}

		}

		if (Date > 31) {
			System.out.println("can't select the date which is greaterThan 31  " + Date);
			return;
		}

		if (Date <= 0) {
			System.out.println("can't select the date which is lessthan or equal=0 " + Date);
			return;
		}

		String actualMonthAndYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();

		while (!actualMonthAndYear.contains(expectedMonthAndYear)) {
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			actualMonthAndYear = driver.findElement(By.cssSelector(".ui-datepicker-title")).getText();

		}

		selectDate(Date);

	}

	public static void selectDate(int Date) {
		driver.findElement(By.xpath("//a[text()='" + Date + "']")).click();
	}

}
