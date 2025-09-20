package com.shastrats;

import java.net.http.WebSocket;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class loginwithuser {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		WebElement homepage=driver.findElement(By.xpath("//a[@href=\"/\"and@style=\"color: orange;\"]"));
		System.out.println(homepage.isDisplayed());
		WebElement login=driver.findElement(By.xpath("//a[contains(text(),\" Signup / Login\")]"));
	    login.click();
	    WebElement loginvisible=driver.findElement(By.className("login-form"));
	    System.out.println(loginvisible.isDisplayed());
	    WebElement email=driver.findElement(By.xpath("//input[@data-qa=\"login-email\"]"));
	    email.click();
	    email.sendKeys("ganeshpakhale505@gmail.com");
	    WebElement password=driver.findElement(By.name("password"));
	    password.click();
	    password.sendKeys("Dambo");
	   WebElement loginbutton=driver.findElement(By.xpath("//button[contains(text(),\"Login\")]"));
	    loginbutton.click();
	    WebElement loginas=driver.findElement(By.xpath("//a[contains(text(),\" Logged in as \")]"));
	    System.out.println(loginas.isDisplayed());
	    WebElement deletebutton=driver.findElement(By.xpath("//a[@href=\"/delete_account\"]"));
	    deletebutton.click();
	    WebElement deletsccount=driver.findElement(By.xpath("//parent::h2//b"));
	    System.out.println(loginas.isDisplayed());

	    
	    
	    
	    

	}

}
