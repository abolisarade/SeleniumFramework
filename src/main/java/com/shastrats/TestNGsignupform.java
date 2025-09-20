package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGsignupform {
	
	
	ChromeDriver driver=new ChromeDriver();
	
	
	@BeforeTest
	public void AWebpage() {
		 driver.get("https://automationexercise.com/login");
		 driver.manage().window().maximize();
	}
   
	@Test
	public void Bsignupform() {
		
		WebElement name=driver.findElement(By.name("name"));
		name.sendKeys("Ganpati");
		WebElement email=driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]"));
		email.sendKeys("moraya12@gmail.com");
		WebElement signupbutton=driver.findElement(By.xpath("//button[@data-qa=\"signup-button\"]"));
		signupbutton.click();
		
	}
	
	
	@Test
	public void Cloginform() {
		
		WebElement signuplogin=driver.findElement(By.xpath("//a[@href=\"/login\"]"));
		signuplogin.click();
		WebElement emailadd=driver.findElement(By.xpath("//input[@data-qa=\"login-email\"]"));
		emailadd.sendKeys("moraya12@gmail.com");
		WebElement password=driver.findElement(By.xpath("//input[@data-qa=\"login-password\"]"));
		password.sendKeys("Morya");
		WebElement loginbutton=driver.findElement(By.xpath("//button[@data-qa=\"login-button\"]"));
		loginbutton.click();
		
	
	}
	
	@Test
	public void Dclose() {
		
		driver.quit();
	}
	
	
	
}
