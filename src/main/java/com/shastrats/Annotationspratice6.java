package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotationspratice6 {
	
	ChromeDriver driver=new ChromeDriver();
	
	
	@BeforeSuite
	public void A() {
		
		driver.get("https://ibgvinternational.neeyamo.com/");
		
		
	}
	
	@BeforeClass
	public void B() {
		
		driver.manage().window().maximize();
		
		
	}
	
	@BeforeMethod
	public void C() {
		
		WebElement pagetitle=driver.findElement(By.xpath("//h3[contains(text(),\"Login to Neeyamo Portal\")]"));
		Boolean visible=pagetitle.isDisplayed();
		Assert.assertEquals(visible, true);
		

	}
	
	@Test
	public void D() {
		
		WebElement username=driver.findElement(By.id("LoginNameText"));
		username.sendKeys("PR107280");
		WebElement loginbutton=driver.findElement(By.id("LoginButton"));
		loginbutton.click();
	}

	@AfterMethod
	public void E() {
		
		WebElement invalidmsg=driver.findElement(By.id("InvalidMessageLabel"));
		invalidmsg.isDisplayed();
		System.out.println(invalidmsg.getText());
	}
	
	@AfterSuite
	public void F() {
		
		driver.quit();
		
		
	}
	
}
