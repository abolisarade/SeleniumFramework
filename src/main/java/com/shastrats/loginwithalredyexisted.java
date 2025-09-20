package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginwithalredyexisted {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://automationexercise.com/");
		WebElement singuploginbutton=driver.findElement(By.xpath("//a[contains(text(),\" Signup / Login\")]"));
	    singuploginbutton.click();
	    WebElement Newsignup=driver.findElement(By.xpath("//h2[contains(text(),\"New User Signup!\")]"));
        System.out.println(Newsignup.isDisplayed());
        WebElement name=driver.findElement(By.xpath("//input[@data-qa=\"signup-name\"]"));
	    name.click();
	    name.sendKeys("Nikhil Sarade");
	    WebElement email=driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]"));
	    email.click();
	    email.sendKeys("nikhilsarade123456@gmail.com");
	    WebElement signup=driver.findElement(By.xpath("//button[contains(text(),\"Signup\")]"));
	    signup.click();
	    WebElement alredyexistmessage=driver.findElement(By.xpath("//p[contains(text(),\"Email Address already exist!\")]"));
	    System.out.println(alredyexistmessage.isDisplayed());
	    //driver.close();

	    
	     
	     
	}

}
