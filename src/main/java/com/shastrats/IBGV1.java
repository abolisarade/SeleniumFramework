package com.shastrats;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class IBGV1 {
	
	
	static ChromeDriver driver =new ChromeDriver();
	
	
	
	@BeforeSuite
	public void A() {
		
		driver.get("https://ibgvusverification.neeyamo.com/Login.aspx");
		
	}
	
	
	@Test
	public void B() {
		
		
		driver.manage().window().maximize();
		
		
		
	}
	
	
	
	//Attribute
	//gruops={})
	
	
	
	

}
