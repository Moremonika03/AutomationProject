package com.seleniumScript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.reporters.jq.Main;

public class Navigate_Demo {
	@Test
	void testNavigate() throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
		 driver.navigate().to("https://javabykiran.in/other/CC/register");
		 driver.findElement(By.linkText("Login")).click();
		 Navigation nvn =driver.navigate();
		 Thread.sleep(3000);
		 nvn.back();
		 
		 Thread.sleep(3000);
		 nvn.refresh();
		 
		 }
}
