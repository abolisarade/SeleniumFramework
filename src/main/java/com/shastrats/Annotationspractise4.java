package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotationspractise4 {
	
	ChromeDriver driver=new ChromeDriver();
	
	@BeforeSuite
	public void A() {
		
		driver.get("https://www.demoblaze.com/index.html");
		
	}
	
	@BeforeClass
	public void B() {
		
	 driver.manage().window().maximize();
		
		
     }
	
	@BeforeMethod
	public void C() {
		
		WebElement visible=driver.findElement(By.id("signin2"));
		System.out.println(visible.isDisplayed());
		
		
		
	}
	
	@Test
	public void D() {
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement signup=driver.findElement(By.id("signin2"));
		signup.click();
		WebElement Username=driver.findElement(By.id("sign-username"));
		Username.sendKeys("Nikhil Sarade");
		WebElement Password=driver.findElement(By.id("sign-password"));
		Password.sendKeys("Nikhil@1234");
		WebElement Singupbutton=driver.findElement(By.xpath("//button[contains(text(),\"Sign up\")]"));
	    Singupbutton.click();
	    driver.switchTo().alert().accept();
	    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	    WebElement login=wait.until(ExpectedConditions.elementToBeClickable(By.id("login2")));
	     //WebElement login=driver.findElement(By.id("login2"));
	    login.click();
	    WebElement name=driver.findElement(By.id("loginusername"));
	    name.sendKeys("Nikhil Sarade");
	    WebElement pass=driver.findElement(By.id("loginpassword"));
	    pass.sendKeys("Nikhil@1234");
	    WebElement loginbutton=driver.findElement(By.xpath("//button[contains(text(),\"Log in\")]"));
	    loginbutton.click();

	
	}
	
	@AfterClass
	public void E()
	{
		WebElement Wname=driver.findElement(By.id("nameofuser"));
		System.out.println(Wname.getText());
	}
	
	
	@AfterSuite
	public void F() {
		
		driver.quit();
		
	}
	
	

}
