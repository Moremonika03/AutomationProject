package com.seleniumScript;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.Test;

public class ReadConfig {
	private static final Properties pro = null;

	@Test
	void testLoginpage() throws IOException 
	{
		String path=System.getProperty("user.dir"+"\\src\\main\\resources\\configData.properties");
		FileInputStream file = new FileInputStream (path);
		
		Properties pr=new Properties();
		pro.load(file);
		
		String brName=pro.getProperty("browser");
		WebDriver driver;
		
		if(brName. equals("chrome")) 
		{
			 driver = new ChromeDriver();
		}else if(brName.equals("firefox"));
		
		{
		driver=new FirefoxDriver();
		}else if(brName.equals("firefox"));
		
		{
			driver=new InternetExplorerDriver()
		} 
		{
			System.out.println("please select valid browser!!!");
			
		}
			String URL=pro.getProperty("url");
			driver.get(URL);
			driver.findElement(By.linkText("Login")).click();
			
		 driver.findElement(By.id("login-username")).sendKeys(pro.getProperty("username"));
		 driver.findElement(By.id("login-password")).sendKeys(pro.getProperty("password"));;
		 driver.findElement(By.name("password")).click();
		 driver.findElement(By.name("submit")).click();
	}
	
	

}
