package myTests;

import org.testng.annotations.Test;

public class expectedExceptionConcept {

	
	
	@Test(expectedExceptions = ArithmeticException.class)
	public void paymentTest()
	{
		System.out.println("Payment Test");
		int i=9/0;// we know that this will arithamatic exception so we can use expected exception feature
	}
	// output will be pass
	// we can use this method for -ve scenarios 
	// like to check one element is not present with no such element present 
	
	
	
}
