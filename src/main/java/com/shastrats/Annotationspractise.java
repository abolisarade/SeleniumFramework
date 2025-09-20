package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotationspractise {
	
	ChromeDriver driver=new ChromeDriver();
	
 
@BeforeSuite
public void A() {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.browserstack.com/guide/testng-annotations-in-selenium");
	driver.manage().window().maximize();
	
	
}

@BeforeClass
public void B() {
	
WebElement Headline=driver.findElement(By.xpath("//p[contains(text(),\" 🎉 Introducing BrowserStack Website Scanner — a no-code tool to instantly scan, find, and fix critical website issues. \")]"));
System.out.println(Headline.getText());

}

@BeforeMethod
public void C() {
	

	WebElement Getstaredbutton=driver.findElement(By.xpath("//a[@title=\"Get Started free\"]"));
	Getstaredbutton.isDisplayed();
	Assert.assertTrue(true);
	Getstaredbutton.click();
	
}

@Test
public void D() {
	
	WebElement fullname=driver.findElement(By.id("user_full_name"));
	fullname.sendKeys("Aboli");
	WebElement email=driver.findElement(By.id("user_email_login"));
	email.sendKeys("Abolisarade1234@gmail.com");
	WebElement password=driver.findElement(By.id("user_password"));
	password.sendKeys("Pass@123");
	WebElement checkbox=driver.findElement(By.name("terms_and_conditions"));
	checkbox.click();
	WebElement button=driver.findElement(By.id("user_submit"));
	button.click();
}


@AfterMethod
public void E() {
	
	WebElement msg=driver.findElement(By.xpath("//div[@class=\"col-sm-12 col-xs-12 \"]"));
	System.out.println(msg.getText());
}

@AfterSuite
public void F() {
	
	
	driver.quit();
}









	
	
	
	
	
}
