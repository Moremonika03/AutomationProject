package com.seleniumScript;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FindElements_Demo {
	WebDriver driver;
	@BeforeMethod
	void setUp() 
	{
		driver= new ChromeDriver();		
		driver.get("https://demo.automationtesting.in/Register.html");
	}
	@Test
	void testDropDown() {
		 driver.findElement(By.id("checkbox1"));
	     driver.findElement(By.id("checkbox2"));
	     driver.findElement(By.id("checkbox3"));
		List<WebElement> checkBoxes= driver.findElements(By.xpath("//input[@type='checkbox']"));
	     for (WebElement webElement : checkBoxes )
	     {
	 
	    	 webElement.click();
	     }
		
		 driver.findElement(By.id("msdd")).click();	 
		List<WebElement> languages =driver.findElements(By.id("//a[@class='ui-corner-all']"));
		for(WebElement  webElement:languages)
		{
			String text=webElement.getText();
			if(text.equals("Japanese")|| text.equals("Korean"));
			
		}
	    
		} 
}
	
	

	
	

