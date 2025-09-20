package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNgHYRPractise {
	
	
  ChromeDriver driver=new  ChromeDriver();
  
  @BeforeTest
  public void Ahome() {
	  
	  driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
	  driver.manage().window().maximize();
	  
	  }
  
  @Test
  public void Bform() {
	  
	  WebElement Firstname=driver.findElement(By.id("firstName"));
	  Firstname.sendKeys("Ganpati");
	  WebElement Lastname=driver.findElement(By.id("lastName"));
	  Lastname.sendKeys("Morya");
	  WebElement genderbutton=driver.findElement(By.id("femalerb"));
	  genderbutton.click();
	  WebElement Languagecheckbox=driver.findElement(By.id("englishchbx"));
	  Languagecheckbox.click();
	  WebElement email=driver.findElement(By.name("email"));
	  email.sendKeys("abolisarade123@gmail.com");
	  WebElement password=driver.findElement(By.id("password"));
	  password.sendKeys("Parvati");
	  WebElement registerbutton=driver.findElement(By.id("registerbtn"));
	  registerbutton.click();
	    
	  
  }
  
  @AfterTest
  public void Cclose() {
	  
	  driver.close();
	  
	  
  }
  	
	

}
