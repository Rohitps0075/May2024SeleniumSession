package myTests;

import org.testng.annotations.Test;

public class PriorityTest {

	
	@Test(priority=2)
	public void searchTest()
	{
		System.out.println("search test");
	}
	@Test(priority=14)
	public void cartTest()
	{
		System.out.println("cart Test");
	}
	@Test(priority=12)
	public void paymentTest()
	{
		System.out.println("paymentTest");
	}

	@Test(priority=Integer.MAX_VALUE)
	public void billingTest()
	{
		System.out.println("billing Test");
	}
	
	
	@Test
	public void aTest()
	{
		System.out.println("a Test");
	}
	
	@Test
	public void cTest()
	{
		System.out.println("c Test");
	}
	
	
	@Test
	public void bTest()
	{
		System.out.println("b Test");
	}
	
	/*
	 * as we know that the @test method will follow the alphabetical order of execution
	 *
	 * we can change the order of execution by using priority 
	 * 
	 * priority will take int value and the default priority is zero
	 * 
	 * there is no rule that i have to write priority in sequence like 1,2,3,4,5,6, etc
	 * we can also write like this 2,5,8,10,14 etc 
	 * here the excetion will be first 2 then 5 then 8 then 10 it does not matter it should be in sequence
	 * 
	 * 
	 * i have give priority for 3test methods and i will not give priority for other 3 methods
	 * here the oder of execution will be first alphabetical order then it will follow the priority becuse the default value of priority is zero.
	 *  
	 * one more case: if we have same priority for multiple methods then there aplabetical order will be executed.
	 * 
	 * we can have negative priority also while will execute first like -1 0 1 etc
	 * 
	 * Question what is the max and min priority value
	 * ans: the max value for integer and min value of interger becaus the priority will take integer
	 * 
	 * Integer.MAX_VALUE
	 * Integer.MIN_VALUE
	 * 
	 *question: is it a good practice to define the priority?
	 *Ans: no it's not a good practice
	 * there is rule AAA pattern in unit testing
	 * arrange act action
	 * 
	 * arrange means we should not create dependecey between the methods , each and every method should be independent 
	 * because we have 2 test cases and given priority 1 and 2
	 * due to some issues test case with priority 1 wil get failed so this failures will also afftect the test case with priority 2
	 * because 2 is dependent on 1 
	 */
	
}
