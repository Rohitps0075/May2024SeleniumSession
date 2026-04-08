package Practice;

public class TestNG_Concept {

	/*
	 * testng is a unit testing framework
	 *
	 * we know with the help of selenium we can automate the application but we can't validate the expected results.
	 * 
	 * testNG  helps in doing the validations with the help of asserts and also provides the diffent annotations
	 * 
	 * the combination of both selenium and test ng will form ui automation framwork.
	 * 
	 *testng set up
	 *
	 *first we need to add the testng dependendeny in the pom.xml file
	 *in dependency there is tag <scope>test</scope>--means the scope of test ng will be only for src/test/java
	 * we need the global scope of testng so remove the tag from the dependency.
	 *
	 *
	 *
	 *after that we need to add the plugin-->window-->softwar-->provide the url
	 * 
	 * annotations
	 * @BeforeSuite
	 * @BeforeTest
	 * @BeforeClass
	 * @BeforeMethod
	 * @Test
	 * @AfterMethod
	 * @AfterClass
	 * @AfterTest
	 * @AfterSuite
	 * 
	 * all methods will execute only once expecte the @BeforeMethod and @AfterMethod
	 * 
	 * BeforeMethod will execute before executing each and every test method
	 * AfterMethod will execute after executing each and every test method.
	 * 
	 * @Test method execution order will be alphabetical order
	 * 
	 * if we want to change the order of exxecution them we can use priority or dependsonmethods
	 * 
	 * @Test(priority=1) or (dependsOnMethods="mehtod name")
	 * 
	 * priority will take the int value max value--- Integer.MAX_VALUE,
	 * min value---Integer.MIN_VALUE,
	 *  we can giev-ve prioroit also
	 *  
	 *  if we have 6 methods and for 3 we hav priority and for 3 we dont have priority 
	 *  
	 *  invocationCount=10--> to run same method multiple times
	 *  
	 *  expectedExceptions= NoSuchElementException.class
	 */

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
