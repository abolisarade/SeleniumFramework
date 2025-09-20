package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;
import com.shastrats.IBGV1;

public class IBGV4 {
	
	
	@Test
	public void E() {
		
		IBGV1.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebElement forget=IBGV1.driver.findElement(By.xpath("//a[@href=\"LoginForgotPassword.aspx\"]"));
		forget.click();
		
		
	}
	
	@Test(description="Forget password")
	public void F() {
		
		WebElement loginame=IBGV1.driver.findElement(By.id("LoginNameTextBox"));
		loginame.sendKeys("Aboli");
		WebElement button=IBGV1.driver.findElement(By.id("SubmitButton"));
	    button.click();
	
	}
	
	
	@AfterSuite
	public void G() {
		
		IBGV1.driver.close();
		
		
	}
	
	

}

//







