package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotationpractise3 {
	
	ChromeDriver driver=new ChromeDriver();
	
	
	@BeforeSuite
	public void A() {
		
		driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
		driver.manage().window().maximize();
		
	}
	
	@BeforeClass
	public void B() {
	
		WebElement contact =driver.findElement(By.xpath("//a[@itemprop=\"url\"and contains(text(),\"Contact\")]"));
		contact.click();
		
	
		}
	
	@BeforeMethod
	public void C() {
		
		WebElement Image=driver.findElement(By.xpath("//img[@alt=\"contact-us-banner-right-960x250\"]"));
		Boolean visible=Image.isDisplayed();
		Assert.assertEquals(true, visible);
		System.out.println(Image.isDisplayed());
		
		
		
	}
	
	@Test
	public void D() {
		
		WebElement name=driver.findElement(By.name("name"));
		name.sendKeys("Ganpati");
		WebElement email=driver.findElement(By.name("email"));
		email.sendKeys("ganpatimahadevmorya@gmail.com");
		WebElement message=driver.findElement(By.id("ContactForm1_contact-form-email-message"));
	    message.sendKeys("Welcome Home Bappa");
	    WebElement submit=driver.findElement(By.id("ContactForm1_contact-form-submit"));
	    submit.click();
	}
	
	@AfterMethod
	public void E() {
		
		WebElement Sucessmessage=driver.findElement(By.id("ContactForm1_contact-form-success-message"));
		Boolean msg=Sucessmessage.isDisplayed();
		System.out.println(Sucessmessage.getText());
		Assert.assertTrue(true);
		
		
	}
	
	@AfterSuite
	public void F() {
		
		driver.quit();
		
		
	}
	
	
	
	

}
