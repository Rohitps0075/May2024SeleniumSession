package myTests;

import org.testng.annotations.Test;

public class invocationCountConcept {
	
	
	@Test(invocationCount=10)
	public void paymentTest()
	{
		System.out.println(" Payment Test ");
	}

	
	/*
	 * whenever we want to run the same test for multiple times we need to use invocationCount feature.
	 * 
	 */
}
