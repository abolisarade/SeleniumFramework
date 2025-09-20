package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class SeleniumtotesNG1 {
	
	static ChromeDriver driver=new ChromeDriver();
	
	@BeforeSuite
	public void AURL() {
		
		driver.get("https://www.saucedemo.com/");
		
		
	}
	
	@BeforeClass
	public void Bwindowmaximize() {
		
		driver.manage().window().maximize();
		
	}

	
	@Test(description="HomePage")
	public void Chomeoage() {
		
		WebElement titleofpage=driver.findElement(By.xpath("//div[@class=\"login_logo\"]"));
		Boolean nameofpage=titleofpage.isDisplayed();
		Assert.assertEquals(nameofpage, true);
		
	}

	
}
