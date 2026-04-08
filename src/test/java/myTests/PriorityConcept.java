package myTests;

import org.testng.annotations.Test;

public class PriorityConcept {

	
	@Test(priority=1)
	public void searchPage()
	{
		System.out.println("I am search page");
	}
	
	@Test(priority=1)
	public void cartPage()
	{
		System.out.println(" I am cart page");
	}
	
	@Test(priority=2)
	public void paymentPage()
	{
		System.out.println("I am payment page");
	}
	
	@Test
	public void b()
	{
		System.out.println("b");
	}
	@Test
	public void a()
	{
		System.out.println("a");
	}
	@Test
	public void c()
	{
		System.out.println("c");
	}
	
	// by default the @test methods will run execute in alphabetical order
	// now i have specified some methods with priority and some without priority 
	// in this case first alphabetical order then the priority order.
	
	// there is no rule we have to numbers in sequencle order like 1 2 3  we can use 2 7 8 12 etc --here also priority wise the execution will happen.
	
	// we can have duplicate priority in this case execution will happen in alphabetical order.
	
	// we can give priority = zero and also -ve integer
	
	// priority will take integer value so max we can give Integer.Max_Value
	// min we can give Integer.Min_Value.
	
	// decimal priority is not allowed because priority will take only integer value
	
	
	// is this a good practice of give priority?
	//Ans: no this is not a good practice, there a rule called "AAA" pattern in unit testing 
	//A--Arrange
	//A--Act
	//A--Assert
	
	// the first A arrange means there should be a dependency between the test cases , each and every cases should be independent.
	
	// how to prove this?
	
	// in test method 1 i filled the register form and user is created for this i have give priority as 1
	// in test methods 2 i am using the user we created in method 1 to login the application so i have give priority for this method as 2
	// the problem here is if method 1 fails due some application crash or some other reason, my test method 2 also fails because there is dependencey between the methods
	// so instend of this approach, go with below 
	// in method one user created
	// in method 2 again crate the user and login to app
	// in method 3 again create the user and login to app and navigate to search page
	// and so on ... so there is no dependency between the methods each and every methods are independent 
	
	
	
	

}
