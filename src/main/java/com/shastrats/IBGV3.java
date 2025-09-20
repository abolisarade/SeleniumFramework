package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IBGV3 {
	
	
	@Test
	public void D() {
		
		IBGV1.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement invalidmsg=IBGV1.driver.findElement(By.id("InvalidMessageLabel"));
		Boolean msg=invalidmsg.isDisplayed();
		Assert.assertEquals(msg, true);
		
		
	}

	
	
	
	
}
