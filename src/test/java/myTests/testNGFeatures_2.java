package myTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testNGFeatures_2 {

	/*
	 * 1:-it does not matter we can have multiple before and after methods, but this will create a confusion and also the excution will be done based on alphabetical order
	 * 
	 * 2:- there is no rule we should have all the annotaions we can run without suite, test class or method--try by commenting the below methods
	 * 
	 * 3:- so we can run only @Test method also and execution will follow alphabetical order
	 * 
	 * 4:- what happens if we run without @test methods ---comment the test methods and run the script
	 * obsuly the script will run but will see a error message like No tests found. Nothing was run
	 */
	
	@BeforeSuite
	public void connecttoDB()
	{
		System.out.println("connect to DB");
		System.out.println("connect to API");//1:-insted of write seperate suite include connection of API in one method only so there will no no confusions
	}
//	@BeforeSuite
//	public void connecttoAPI()
//	{
//		System.out.println("connect to API");
//	}
	@BeforeTest
	public void createUser()
	{
		System.out.println(" user is created ");
	}
	@BeforeClass
	public void openBrowser()
	{
		System.out.println("open browser");
	}
	@BeforeMethod
	public void loginApp()
	{
		System.out.println("login to app");
	}
	@Test
	public void searchTest()
	{
		System.out.println("search test");
	}
	@Test
	public void cartTest()
	{
		System.out.println("cart Test");
	}
	@Test
	public void paymentTest()
	{
		System.out.println("paymentTest");
	}
	@AfterMethod
	public void logoutApp()
	{
		System.out.println("logged out of app");
	}
	@AfterClass
	public void closeBrowser()
	{
		System.out.println("close browser");
	}
	@AfterTest
	public void deleteUser()
	{
		System.out.println("user Deleted");
	}
	@AfterSuite
	public void disconnectDB()
	{
		System.out.println("DB disconnected");
	}
//	
	
}
