package com.shastrats;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.shastrats.SeleniumtotesNG1;

public class SeleniumtotesNG5 {
	
	@Test
	public void Iss() {
		
		SeleniumtotesNG1.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(05));
		WebElement cart=SeleniumtotesNG1.driver.findElement(By.xpath("//div[@id=\"shopping_cart_container\"]"));
		Boolean cartiteamvisible=cart.isDisplayed();
		Assert.assertEquals(true, cartiteamvisible);
		cart.click();
		WebElement continueshopping=SeleniumtotesNG1.driver.findElement(By.cssSelector("#continue-shopping"));
		continueshopping.click();
		
	}

}
