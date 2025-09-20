package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationsTestNG {
	
	ChromeDriver driver=new ChromeDriver();
	
	@BeforeSuite
	public void launch() {
		
		driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
		
	}
	
	@BeforeTest
   public void A(){
		
		driver.manage().window().maximize();
		
	}
	
	
	@Test
	public void B() {
		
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
	public void C() {
		
		WebElement Navigate=driver.findElement(By.id("navigateHome"));
		Navigate.click();
	}
	
	@AfterTest
	public void D() {
		  
	  driver.navigate().back();
	}
	
	@AfterSuite
	public void E() {
		
		driver.quit();
		
	}
	
	}
	
	
	
	
	
	
	


