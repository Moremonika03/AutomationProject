package com.seleniumScript;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Test
public class Select_Demo {
	WebDriver driver;
	@BeforeMethod
	void setUp() {
	driver	= new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Register.html");
		
	}
	void testDropDown() {
		WebElement ele = driver.findElement(By.id("Skill"));
		Select sc =new Select(ele);
		//sc.selectByIndex(4);
		//sc.selectByVisibleText("C++");
		//sc.selectByValue("Client Support");
		
	//	List <WebElement> allvalues= sc.getOptions()	;
		
	//  for (WebElement value : allvalues) {
		
		
	//	System.out.println(value .getText() );
			
		
		}
	}
	
	


