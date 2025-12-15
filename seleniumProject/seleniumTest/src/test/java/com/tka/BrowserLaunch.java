package com.tka;


	public class BrowserLaunch {
	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();   // launch Chrome
	        driver.get("https://www.google.com");    // open URL
	        driver.manage().window().maximize();     // maximize browser
	    }
	}


