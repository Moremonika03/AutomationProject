package com.seleniumScript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Alert_Demo {
	WebDriver driver;
	@BeforeMethod
	void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
	}
	
	@Test
	void testAlert() throws InterruptedException
	{
//		driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button")).click();
		
//		Thread.sleep(4000);
 //       driver.switchTo().alert().accept();	
		
		driver.findElement(By.linkText("Alert with OK & Cancel"));
		driver.findElement(By.xpath("//*[@id=\"CancelTab\"]/button"));
		Thread.sleep(4000);
		driver.switchTo().alert().dismiss();
	}

}
