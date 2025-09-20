package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.shastrats.AEhome1;

public class AEcart3 {
	
	
	@Test
	public void E() {
		AEhome1.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement cart=AEhome1.driver.findElement(By.xpath("//a[@href=\"/view_cart\"]"));
		cart.click();
		WebElement clickhere=AEhome1.driver.findElement(By.xpath("//u[contains(text(),\"here\")]"));
	    Boolean visibe1=clickhere.isDisplayed();
	    Assert.assertTrue(true);
	    clickhere.click();
	}

}
