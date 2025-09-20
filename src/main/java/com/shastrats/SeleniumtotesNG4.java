package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.shastrats.SeleniumtotesNG1;

public class SeleniumtotesNG4 {
	
	
	@Test(description="Now you have to add iteam")
	public void Gallproudct() {
		
    
	WebElement Firstiteam=SeleniumtotesNG1.driver.findElement(By.xpath("//div[contains(text(),\"Sauce Labs Backpack\")]"));	  
     Firstiteam.click();
     WebElement photo=SeleniumtotesNG1.driver.findElement(By.xpath("//img[@alt=\"Sauce Labs Backpack\"]"));
	 Boolean visible=photo.isDisplayed();
	 Assert.assertEquals(true, visible);
	
	}

	@Test(dependsOnMethods= {"Gallproudct"})
	public void Hcart() {
		
		WebElement addtocart=SeleniumtotesNG1.driver.findElement(By.xpath("//button[@id=\"add-to-cart\"]"));
		addtocart.click();
		
		
	}
	
	
}
