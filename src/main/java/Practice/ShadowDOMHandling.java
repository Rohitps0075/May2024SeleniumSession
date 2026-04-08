package Practice;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMHandling {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

		String jsMobile = "return document.querySelector(\"#shadow_host\").shadowRoot.querySelector(\".info\")";

		String jsLaptop = "return document.querySelector(\"#shadow_host\").shadowRoot.querySelector(\"#nested_shadow_host\").shadowRoot.querySelector(\"#nested_shadow_content > div\")";

		String jsTextField = "return document.querySelector(\"#shadow_host\").shadowRoot.querySelector(\"input[type='text']\")";

		String jsCheckBox = "return document.querySelector(\"#shadow_host\").shadowRoot.querySelector(\"input[type='checkbox']\")";

		String jsChooseFile = "return document.querySelector(\"#shadow_host\").shadowRoot.querySelector(\"input[type='file']\")";

		WebElement mobile = (WebElement) js.executeScript(jsMobile);
		WebElement laptop = (WebElement) js.executeScript(jsLaptop);
		WebElement textField = (WebElement) js.executeScript(jsTextField);
		WebElement checkBox = (WebElement) js.executeScript(jsCheckBox);
		WebElement chooseFile = (WebElement) js.executeScript(jsChooseFile);

		System.out.println(mobile.getText());
		System.out.println(laptop.getText());
		textField.sendKeys("Rohit shepur");
		checkBox.click();
		chooseFile.sendKeys("C:/Users/ShepurRo/Downloads/AutomationPractice.jpg");

	}

}
