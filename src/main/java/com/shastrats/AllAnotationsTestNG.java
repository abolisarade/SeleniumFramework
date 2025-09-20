package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AllAnotationsTestNG {
	
	ChromeDriver driver=new ChromeDriver();
	
	@BeforeSuite
	public void A() {
		
		driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
		
	}
	
	@BeforeClass
	public void B() {
		
		driver.manage().window().maximize();
		
	}
	
	@BeforeMethod
	public void C() {
		
		System.out.println(driver.getTitle());
		
	}
	
	@Test
	public void D() {
		
		WebElement Firstname=driver.findElement(By.id("firstName"));
		Firstname.sendKeys("Abu");
		WebElement Lastname=driver.findElement(By.id("lastName"));
		Lastname.sendKeys("Sarade");
		WebElement Genderbutton=driver.findElement(By.id("femalerb"));
		Genderbutton.click();
		WebElement languagebutton=driver.findElement(By.id("hindichbx"));
		languagebutton.click();
		WebElement email=driver.findElement(By.name("email"));
		email.sendKeys("abc@gmail.com");
		WebElement password=driver.findElement(By.id("password"));
		password.sendKeys("Abuu");
		WebElement clearbutton=driver.findElement(By.id("clearbtn"));
		clearbutton.click();
		
	}
	
	@Test
	public void E() {
		
		WebElement Navigate=driver.findElement(By.id("navigateHome"));
		Navigate.click();
	}
	
	@AfterClass
	public void F() {
		  
	  driver.navigate().back();
	}
	
	@AfterSuite
	public void G() {
		
		driver.quit();
	}
	
	
	
	
	


}
	
	
	




