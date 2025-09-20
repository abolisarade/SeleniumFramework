package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGcreateaccount {
	
	ChromeDriver driver=new ChromeDriver();
	
	@BeforeTest
	public void Ahome() {
		
		driver.get("https://candymapper.com/m/create-account");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void Bcreateaccount() {
		
		WebElement firstname=driver.findElement(By.name("nameFirst"));
		firstname.sendKeys("Aboli");
		WebElement lastname=driver.findElement(By.name("nameLast"));
		lastname.sendKeys("Sarade");
		WebElement email=driver.findElement(By.name("email"));
		email.sendKeys("Abolisarade@gmail.com");
		WebElement phone=driver.findElement(By.name("phone"));
		phone.sendKeys("2233445566");
		WebElement button=driver.findElement(By.xpath("//button[@data-ux-btn=\"primary\"]"));
		button.click();
		
		
		
	}
	
	@Test
	public void cClose() {
		
		driver.quit();
		
	}
	

}
