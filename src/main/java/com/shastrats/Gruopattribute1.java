package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Gruopattribute1 {
	
	
	static ChromeDriver driver=new ChromeDriver();
	
	
	@BeforeSuite
	public void A() {
		
		driver.get("https://automationexercise.com/login");
		
		
	}
	
	@BeforeClass
	public void B() {
		
		driver.manage().window().maximize();
		
	}

	@Test(groups= {"smoke"})
	public void C() {
		
		WebElement sign=driver.findElement(By.name("name"));
		sign.sendKeys("Ganapati");
		WebElement emailadd=driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]"));
		emailadd.sendKeys("ganpatimorya1@gmail.com");
	}
	
	@Test(groups= {"smoke"})
	public void D() {
		
		WebElement signupbutton=Gruopattribute1.driver.findElement(By.xpath("//button[@data-qa=\"signup-button\"]"));
		signupbutton.click();
	}

	
	
}
