package com.TestNG.Programs;

import org.testng.annotations.Test;


public class FirstTest {
	
	@Test(priority=1)
	
	
	void login() {
	System.out.println("Login");
		
	}
	
	
	@Test (priority=2)
	void register() {
		System.out.println("Register");
	}
	
	@Test (priority=3)
	
	void home() {
		System.out.println("Home");
	}
	
	@Test (priority=5)
	void logout() {
		System.out.println("Logout");
		
	}
	@Test (priority=4, enabled=false)
	
	void a() {
		System.out.println("A");
		
	}
	
 
}
