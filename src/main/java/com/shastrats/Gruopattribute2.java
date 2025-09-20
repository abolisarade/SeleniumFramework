package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.Gruopattribute1;

public class Gruopattribute2 {
	
	
	@Test(groups= {"sanity"})
	public void E() {
		
		WebElement loginemail=Gruopattribute1.driver.findElement(By.xpath("//input[@data-qa=\"login-email\"]"));
		loginemail.sendKeys("ganpatimorya1@gmail.com");
		WebElement password=Gruopattribute1.driver.findElement(By.name("password"));
		password.sendKeys("ganu");
		
	}
	
	
	@Test(groups= {"sanity"})
	public void F() {
		
		WebElement button=Gruopattribute1.driver.findElement(By.xpath("//button[@data-qa=\"login-button\"]"));
		button.click();
	}
	
	
	
	
}
