package myTests;

import org.testng.annotations.Test;

public class dependsOnMethod {

	
	@Test
	public void search()
	{
		System.out.println("search");
	}
	
	@Test(dependsOnMethods = "search")
	public void cart()
	{
		System.out.println("cart");
	}
	
	@Test(dependsOnMethods="cart")
	public void payment()
	{
		System.out.println("payment");
	}
	
	
	
	
	/*
	 * but this also not a good practice methods should be independent.
	 * 
	 */
	
	
	
	
}
