package UITest;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;

public class orangeHRMTest extends BaseTest {

	
	@Test(priority=1)
	public void pageTitleTest()
	{
		//driver.get("https://www.orangehrm.com/en/30-day-free-trial");// for time being we are launching the url in test only.
		// now lets pass the url from xml file , since passing the url from xml file i am commuting out get method
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "30-Day Advanced Free Trial | HR Software | HRMS | OrangeHRM");
	}
	
	@Test (priority=2)
	public void getURLTest()
	{
		String actualURL=driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("30-day-free-trial"));
	
	}
	
	
	/*
	 * loginTest
	 * google test
	 * orangeHRM test 
	 * all are extending the base class
	 * and base class has before test and after test annotations
	 * 
	 * before test contains the launch browser, maximize, delete cookies and implictly wait
	 * after test contains quit method to close the browser
	 * 
	 * 
	 * for time being we are passing the url in Test methods only 
	 * 
	 * so to run each test we ned open the class and run as test ng same we have to do for all the test class
	 * 
	 * we need to run them at a time for that we need to use the runner or bundle provided the text ng
	 * 
	 * we need to create testng.xml file
	 * since it is a non java file we need to create a resourses folder and in that folder we need to create this testng.xml file
	 * src/test/java and src/main/java these folders are for witing java related codes
	 * non java files should be preseent in the resorces folder
	 * 
	 * 
	 * right click on project-->new-->source folder-->create a folder with name "src/test/resources" click ok
	 * then right click on "src/test/resources"-->new--->folder--> give folder name as "testRunner"
	 * now right click on "testRunner"-->new--->file--->file name as testng.xml
	 * 
	 * then paste the template inside the xml file.
	 */
	
}
