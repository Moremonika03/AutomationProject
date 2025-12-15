package com.seleniumScript;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Action_Demo {
	@Test
	void testAction()
	{
		WebDriver driver = new ChromeDriver();
	driver.get("https://www.google.com/");
	driver.findElement(By.id("APjFqb")).sendKeys("selenium", Keys.ENTER);
		
		Actions ac= new Actions(driver);
		driver.manage().window();
		ac.click(driver.findElement(By.xpath("//*[@id=\"gb\"]/div[2]/div[2]/div[2]/div[2]/span/div[1]/a"))).perform();
		
		WebDriver driver1=new ChromeDriver();	
	driver1.get("https://demo.automationtesting.in/Static.html");
	 WebElement source= driver.findElement(By.id("angular"));
	 WebElement target =driver.findElement(By.id("droparea"));
	 Actions ac1= new Actions(driver1);
	 ac.dragAndDrop(source, target).perform();
	 
	 ac.scrollToElement( driver.findElement(By.xpath("//*[@id=footer\"]/div/div/div[2]/a[1]")));
	}
}
