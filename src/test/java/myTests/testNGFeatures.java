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

public class testNGFeatures {
/*
 * TestNG is a unit testing framework which is free and open source.
 * 
 * so selenium will only help me to automate but it will not help me to do validations where the testNG help me to do the validations with the help of asserts
 * and also provides the diffrenet annotations like before_suite, before_test, before_class, before_method, test, after_suite, after_test, after_class, after_method
 *
 * the use of both selenium and testNG will give you the complete ui automation.
 * 
 * 
 * in eclipse we need to add the testNG plugin but in intelise it will be present by default
 * 
 * to use testNG features like class annotation intefaces we need to add the dependency in the POM.xml,
 * <scope>test</scope>---> testNG features scope will be only for src/test/java, so remove this from the dependency so the scope will be in entire project
 * we can use it in src/main/java also.
 * 
 * and also we need to add the testng plugin which will help to run the testNG class.
 * 
 * src/test/java---is to write the main test cases with asserts and validation
 * src/main/java---is for to maintain util.
 * 
 */
	/*
	 * let's see the testNG features.
	 * 
	 */
	
	@BeforeSuite
	public void connecttoDB()
	{
		System.out.println("connect to DB");
	}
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
	
	
	/*
	 * the order of execution will be
	 * 
	 * before suite
	 * before test
	 * before class
	 * 
	 * before method-----> before method will execute before executing each and every test method
	 * test			-----> here we have not provided any priority so the test will run in alphabetical order.
	 * after method -----> after method will execute after each and every test method
	 * 
	 * before method
	 * test
	 * after method
	 * 
	 * before method
	 * test
	 * after method
	 * 
	 * after class
	 * after test
	 * after suite
	 */
	
	
//	connect to DB
//	 user is created 
//	open browser
//	
//	login to app
//	cart Test
//	logged out of app
//	
//	login to app
//	paymentTest
//	logged out of app
//	
//	login to app
//	search test
//	logged out of app
//	
//	close browser
//	user Deleted
//	DB disconnected
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
