package myTests;

import org.testng.annotations.Test;

public class ExpectedExceptionConcept_2 {

	@Test(expectedExceptions=ArithmeticException.class)
	public void div() {
		int a = 9;
		int b = 0;
		int c = 9 / 0;

		System.out.println(c);

	}

	@Test
	public void sum() {
		int d = 2;
		int e = 3;
		int f = e + d;
		System.out.println(f);
	}

	/*
	 * here div method may through the exception so we are using expectedEception,
	 * this will not handle the execption insted this will skip the exception and
	 * make the test case pass
	 * 
	 * 
	 * 
	 */

}
