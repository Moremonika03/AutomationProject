package com.TestNG.Programs;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FourthTest {
	@Test
	void testLogin1() {
		System.out.println("Login Test Case");
		Assert.assertTrue(false);
	}
	
	@Test(dependsOnMethods = "testLogin",alwaysRun =true)
	void testRegister() {
		System.out.println("Register Test Case");
		Assert.assertTrue(true);
	}
	
	@Test(dependsOnMethods = "testRegister")
	void testHome() {
		System.out.println("Home Test Case");
		Assert.assertTrue(true);
	}


}
