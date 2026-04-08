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

public class testNGFeatures_3 {

	/*
	 * testng is a unit testing frame work selenium is for automation and test ng is
	 * for validation perpose combination of these will be complete ui automation
	 * 
	 * in eclipse we need to add the testng dependecy but in intelije it will be
	 * presenet by default pom.xml we need to add the testng dependence in pom.xml
	 * file to run the test case we need to add testng plugin without this we can't
	 * run the test cases.
	 * 
	 * in the testng depencecy we will see <scope>test</scope> means the we can use
	 * the testng with in the src/test/java folder we can't use outside of this
	 * folder so we will remove this from the dependencey so that the scope of the
	 * testng will be both in src/test/java and also for src/main/java.
	 * 
	 * to download testng plugin-- go to help-install new software and enter the url
	 * of the plugin.
	 * 
	 * usually we will write testcase with assertation and validation sin the
	 * src/test/java folder src/main/java is for utils.
	 * 
	 */
	
	@BeforeSuite
	public void connectDB()
	{
		System.out.println("DB connected");
	}
	
	@BeforeTest
	public void createUser()
	{
		System.out.println("user created");
	}
	@BeforeClass
	public void openBrowser()
	{
		System.out.println("browser launched");
	}
	@BeforeMethod
	public void loginApp()
	{
		System.out.println("logged into the app");
	}
	@Test(priority=1)// this method will execute first
	public void search()
	{
		System.out.println("this is search method");
	}
	@Test(priority=3)// this method will execute third
	public void cart()
	{
		System.out.println("This is cart method");
	}
	@Test(priority=2)// this method will execute second
	public void payment()
	{
		System.out.println("This is payment method.");
	}
	@AfterMethod
	public void logoutApp()
	{
		System.out.println("logged out of the app");
	}
	@AfterClass
	public void closeBrowser()
	{
		System.out.println("close the browser");
	}
	@AfterTest
	public void deleteUser()
	{
		System.out.println("user deleted");
	}
	@AfterSuite
	public void disconectDB()
	{
		System.out.println("disconnect DB");
	}

	/* Before Suite,Test,Class,Method
	 * Test
	 * After Suite,Test,Clas,Method
	 * 
	 * before suite,test and class will execute only once before executing @test methods
	 * after suite,test and class will execute only once after executing the @test methods
	 * 
	 * before method--this method will execute before executing each and every @test method
	 * after method-- this method will execute after executing each and every @test method
	 * 
	 * @Test-- by default @test methods will execute in alphabetical order(to change order of execution we can use priority, will see later)
	 * 
	 * 
	 * 
	 * we can run only @test, it is not mandatory to use before and after methods(check by commenting the before and after methods)
	 * 
	 * we can run the without @test also like only before and after methods but we will get an error that no test found(check by commenting @test methods)
	 * 
	 * we can have multiple before and after methods but it will create a confusion that execution will happend in alphabetical order.
	 * 
	 * 
	 * execution order
	 * we know that @test will execute as per the alphabetical order , in order to change the order of execution we can use priority keyword
	 * in the above example we saw that first cart() executed the payment() then search()
	 * 
	 * now i will change the order of execution with help of priority (see above)
	 * 
	 * priority will take integer value
	 * 
	 * the default priority value is zero
	 * the highest value is Integer.Max_Value
	 * the lowest value is Integer.Min_Value
	 *  
	 * we can give -ve priority also (this will execute first) but this will not make sense. 
	 */
}
