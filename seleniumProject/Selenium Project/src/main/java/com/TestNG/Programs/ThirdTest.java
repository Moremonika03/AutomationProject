package com.TestNG.Programs;

import org.testng.annotations.Test;

public class ThirdTest {
	@Test(groups = "Smoke")
void testcase1() 
	{
	System.out.println("Smoke test cases");
}
	@Test(groups ="Sanity")

	void testcase2() 
		{
		System.out.println("Sanity test cases");
	}
	
	@Test (groups="Regressionas" )

	void testcase3() 
		{
		System.out.println("Regression test cases");
	}
		
	@Test (groups = "Smoke")

	void testcase4() 
		{
		System.out.println("Smoke test cases");
	}
		
	@Test(groups = "Sanity")

	void testcase5() 
		{
		System.out.println("Sanity test cases");
	}
	@Test(groups="Regressionas" )

	void testcase6() 
		{
		System.out.println("Regrassion test cases");
	}
		

		

		
	
	
	

}
