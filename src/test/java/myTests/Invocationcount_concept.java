package myTests;

import org.testng.annotations.Test;

public class Invocationcount_concept {
	
	
	@Test(invocationCount=2)
	public void search()
	{
		System.out.println("search page");
	}
	
	@Test(invocationCount=2, priority=2)
	public void cart()
	{
		System.out.println("cart page");
	}
	
	
	/*
	 * invocation if we want to execute same method multiple time then we can use invocation count
	 * invocation count will take int value 
	 * 
	 * i can use invocation count and priority together.
	 * 
	 */
	
	
	
	
	
	
	

}
