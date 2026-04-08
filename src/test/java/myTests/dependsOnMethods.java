package myTests;

import org.testng.annotations.Test;

public class dependsOnMethods {

	
	@Test(dependsOnMethods = "searchTest")
	public void paymentTest()
	{
		System.out.println("Payement Test");
	}
	
	@Test(dependsOnMethods="cartTest")
	public void searchTest()
	{
		System.out.println("Search Test");
	}
	
	@Test
	public void cartTest()
	{
		System.out.println("Cart Test");
	}
	
	// this is not a good practice because if one test case fails all the other 2 will be skiped so we should not create the dependency.
	
	
	
}
