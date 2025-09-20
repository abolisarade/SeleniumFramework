package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Loginwithcorrectuser {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://automationexercise.com/");
		WebElement Homepage=driver.findElement(By.xpath("//a[@href=\"/\"and@style=\"color: orange;\"]\r\n"
				+ ""));
		Boolean b=Homepage.isDisplayed();
		Assert.assertEquals(b, true);
		WebElement singuploginbutton=driver.findElement(By.xpath("//a[contains(text(),\" Signup / Login\")]"));
	    singuploginbutton.click();
	    WebElement logintoyouraccount=driver.findElement(By.xpath("//parent::div//h2"));
	    Boolean b1=logintoyouraccount.isDisplayed();
	    Assert.assertEquals(b1, true);
	    WebElement emailadd=driver.findElement(By.xpath("//input[@data-qa=\"login-email\"]"));
	     emailadd.click();
	     emailadd.sendKeys("nikhilsarade123456@gmail.com");
	     WebElement password=driver.findElement(By.xpath("//input[@data-qa=\"login-password\"]"));
	     password.click();
	     password.sendKeys("Punam");
	     WebElement loginbutton=driver.findElement(By.xpath("//button[@data-qa=\"login-button\"]"));
	     loginbutton.click();
	     WebElement loggedinas=driver.findElement(By.xpath("//a[contains(text(),\" Logged in as \")]"));
	     System.out.println(loggedinas.isDisplayed());
	     WebElement logout=driver.findElement(By.xpath("//a[@href=\"/logout\"and@style=\"color:brown;\"]"));
	     logout.click();
	     driver.navigate().refresh();

	  

		
	}

}
