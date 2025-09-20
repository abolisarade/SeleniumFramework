package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loginwithinvaliduser{
	
	public static void main(String[] args) {
		
		
		 ChromeDriver driver=new ChromeDriver();
		 driver.get("https://automationexercise.com/");
	     WebElement singuploginbutton=driver.findElement(By.xpath("//a[contains(text(),\" Signup / Login\")]"));
	     singuploginbutton.click();
	     WebElement loginpage=driver.findElement(By.xpath("//parent::div//h2"));
	     System.out.println(loginpage.isDisplayed());
	     WebElement emailadd=driver.findElement(By.xpath("//input[@data-qa=\"login-email\"]"));
	     emailadd.click();
	     emailadd.sendKeys("shivmaha123@gmail.com");
	     WebElement password=driver.findElement(By.xpath("//input[@data-qa=\"login-password\"]"));
	     password.click();
	     password.sendKeys("Aboli");
	     WebElement loginbutton=driver.findElement(By.xpath("//button[@data-qa=\"login-button\"]"));
	     loginbutton.click();
	     WebElement invaliderror=driver.findElement(By.xpath("//p[contains(text(),\"Your email or password is incorrect!\")]"));
	     System.out.println(invaliderror.isDisplayed());

	   

	}
	

}
