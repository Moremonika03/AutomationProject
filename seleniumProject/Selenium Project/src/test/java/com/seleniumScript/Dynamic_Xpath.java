package com.seleniumScript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Dynamic_Xpath {
	WebDriver driver;
	@BeforeMethod
	void setUp() 
	{
		driver =new ChromeDriver()	;
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

	}
	@Test

	void tesRediff()
	{
		driver.findElement(By.xpath("//input[@placeholder=\"Enter your full name\"]")).sendKeys("More");
		driver.findElement(By.xpath("//*[@placeholder=\"Enter Rediffmail ID\"]")).sendKeys("more@123");
	}
}
