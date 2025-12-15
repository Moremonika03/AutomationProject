package com.seleniumScript;


import java.net.http.WebSocket;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class Waits_demo {
	WebDriver driver;
	@BeforeMethod
	void setUp()
	{
		driver= new ChromeDriver();
		driver.get("https://demo.automationtesting.in/DynamicData.html");
	}
	@Test
        void testWaits() 
        {
        	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        	driver.findElement(By.xpath("//button[@class='btn btn-default'"));
          String text= driver.findElement(By.id("loading")).getText();
        	System.out.println(text);
        }
}
