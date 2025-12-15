package com.TestNG.Suite;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import java.sql.Driver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import com.read.Excel.ReadExcel;

public class TestData {
	WebDriver driver;
	private String actualErrorText;
	@BeforeMethod

	void setUp() 
	{
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	@Test(dataProvider ="LoginTestData")
	
	void testRegister(String title, String Fname, String LName, String email, 
	                  String phone, String mobile, String password, String cpassword)
	{
	    driver.findElement(By.id("title")).sendKeys(title);
	    driver.findElement(By.id("first_name")).sendKeys(Fname);
	    driver.findElement(By.id("last_name")).sendKeys(LName);
	    driver.findElement(By.id("email")).sendKeys(email);
	    driver.findElement(By.id("phone")).sendKeys(phone);
	    driver.findElement(By.id("mobile")).sendKeys(mobile);
	    driver.findElement(By.id("password")).sendKeys(password);
	    driver.findElement(By.id("passconf")).sendKeys(cpassword);
	    driver.findElement(By.id("terms")).sendKeys(cpassword);
	    driver.findElement(By.id("register_submit")).click();
	    
	    if ("1".equals(isvalid)) {
	
	Thread.sleep(4000);
	String actualURL=driver.getCurrentUrl();		
	
	Assert.assertEquals(actualURL,"https://javabykiran.in/other/CC/succesfull" );
	    }
	{ 
		 if(isvalid.equals("2"))
		
	
	{
		String actualconfirmErrorText =driver.findElement(By.id("email-error")).getText ();
		 Assert.assertEquals( "Please enter a valid email address.");
	}
	
		 else if(isvalid.equals("3"))  {
		String actualconfirmErrorTextString =driver.findElements("passconf-error").getText();
		Assert.assertEquals(actualconfirmErrorTextString,"Your password do not match") ;}
		}
	 
		 @Test
	@DataProvider(name="RegisterTestData")
	 String[][] testData() throws Exception;
	{
	    return ReadExcel.readExcelData();
	}
}
