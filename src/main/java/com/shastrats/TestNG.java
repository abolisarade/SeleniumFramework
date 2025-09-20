package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNG {
	

	ChromeDriver driver=new ChromeDriver();
	
	@BeforeTest
	public void Abeforetest() {
		
		
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		
		}
	@Test
	public void BHome() {
		
		WebElement contactus= driver.findElement(By.xpath("//a[@href=\"/contact_us\"]"));
		contactus.click();
	}
	
	@Test
	public void Ccontactform() {
		
		WebElement name=driver.findElement(By.name("name"));
		name.sendKeys("Aboli");
		WebElement email=driver.findElement(By.name("email"));
		email.sendKeys("abolisarade1234@gmail.com");
		WebElement subject=driver.findElement(By.name("subject"));
		subject.sendKeys("TestNG trial ");
		WebElement Message=driver.findElement(By.id("message"));
		Message.sendKeys("Ganpati Bappa Morya");
		WebElement Choosefile=driver.findElement(By.name("upload_file"));
		Choosefile.sendKeys("C:\\Users\\kk\\OneDrive\\Pictures");
		WebElement submit=driver.findElement(By.name("submit"));
		submit.click();
		
		
	}
	
	@AfterTest
	
	public void DQuit() {
		
		
		driver.quit();
		
		
		
		
	}
	
	
	
	
	
	

}
