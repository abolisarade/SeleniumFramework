package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.shastrats.IBGV1;

public class IBGV2 {
	
	@Test(description="login to IBGV")
	public void B() {
	    IBGV1.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement companyname=IBGV1.driver.findElement(By.xpath("Login to Neeyamo Portal"));
		Boolean display=companyname.isDisplayed();
		Assert.assertEquals(true, display);
		
    }
	
	
	@Test(dependsOnMethods="B")
	public void C() {
		
		WebElement username=IBGV1.driver.findElement(By.id("LoginNameText"));
		username.sendKeys("107315");
		WebElement password=IBGV1.driver.findElement(By.id("PasswordText"));
	    password.sendKeys("Aboli@123"); 
	    WebElement signbutton=IBGV1.driver.findElement(By.id("save"));
	    signbutton.click();
	}
	
	
	
	

}
