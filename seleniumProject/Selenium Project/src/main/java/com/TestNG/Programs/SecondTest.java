package com.TestNG.Programs;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SecondTest {
	ChromeDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	@AfterMethod
	void teardown()
	{
		driver.quit();
	}
	@Test()
	void testforgotpasswordLink() {
		WebElement ele = driver.findElement(By.name("username"));
		boolean isdisplay =ele.isDisplayed();	
		Assert.assertEquals(isdisplay, isdisplay);
	}
	@Test
	void loginpageWithValidData() 
	{
		driver.findElement(By.name("username")).sendKeys("Student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		driver.findElement(By.name("submit")).click();
		
		String actualResult =driver.getCurrentUrl();
		String expectedResult ="https://practicetestautomation.com/practice-test-login/";
		
		Assert.assertEquals(actualResult,expectedResult);
		
	}
	@Test
	void loginpageWithValidData1() {
		driver.findElement(By.name("username")).sendKeys("123@com.gmail");
		driver.findElement(By.name("password")).sendKeys("@@1334bac");
		driver.findElement(By.name("submit")).click();
		
		WebElement ele =driver.findElement(By.xpath("//*@id='error']"));
		String actualaText =ele. getText();
		String expectedText="Please enter valid credential";
		Assert.assertEquals(actualaText , expectedText  );
		
	}	
	@Test
	void loginpagePaswordLength() {
		String passLength="Password123";
		driver.findElement(By.name("username")).sendKeys("123@com.gmail");
		
		if(passLength.length()>=8);
		{
			driver.findElement(By.name("password")).sendKeys(passLength);
			
		} 
	
				
		{
			System.out.println("Password length should be minimum 8 character !!!");
				
			}
		driver.findElement(By.id("Submit")).click();
		
		WebElement ele =driver.findElement(By.className("//*[@id='error']"));
		String actualaText =ele.getText();
		String expectedText ="please enter valid credential";
		Assert.assertEquals(actualaText,expectedText );
		
	}
}
	