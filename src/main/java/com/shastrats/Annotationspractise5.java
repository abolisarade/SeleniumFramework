package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Annotationspractise5 {
	
	ChromeDriver driver=new ChromeDriver();
	
	@BeforeSuite
	public void A() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		}
	
	@BeforeClass
	public void B() {
		
		driver.manage().window().maximize();
	}
	
	@Test
	public void C() {
		WebElement register=driver.findElement(By.xpath("//a[contains(text(),\"Register\")]"));
		register.click();
		WebElement Firstname=driver.findElement(By.id("customer.firstName"));
		Firstname.sendKeys("Aboli");
		WebElement Lastname=driver.findElement(By.id("customer.lastName"));
		Lastname.sendKeys("Sarade");
		WebElement address=driver.findElement(By.id("customer.address.street"));
		address.sendKeys("Navi Mumbai");
		WebElement City=driver.findElement(By.id("customer.address.city"));
		City.sendKeys("Mumbai");
		WebElement State=driver.findElement(By.id("customer.address.state"));
		State.sendKeys("Maharashtra");
		WebElement Zip=driver.findElement(By.id("customer.address.zipCode"));
		Zip.sendKeys("4000706");
		WebElement phone=driver.findElement(By.id("customer.phoneNumber"));
		phone.sendKeys("9933556677");
		WebElement SSN=driver.findElement(By.id("customer.ssn"));
		SSN.sendKeys("456");
		WebElement username=driver.findElement(By.id("customer.username"));
	    username.sendKeys("Abolis");
	    WebElement pas=driver.findElement(By.id("customer.password"));
	    pas.sendKeys("Aboli@000");
	    WebElement confirmpass=driver.findElement(By.id("repeatedPassword"));
	    confirmpass.sendKeys("Aboli@000");
	    WebElement regist=driver.findElement(By.xpath("//input[@value=\"Register\"]"));
	    regist.click();
	}
	
	@AfterClass
	public void D() {
		
		WebElement account=driver.findElement(By.xpath("//h2[contains(text(),\"Account Services\")]"));
		System.out.println(account.isDisplayed());
	
	
	}
	
	
	@AfterSuite
	public void E(){
		driver.quit();
		
	}
	
	

}
