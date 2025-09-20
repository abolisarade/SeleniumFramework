package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import com.shastrats.SeleniumtotesNG1;

public class SeleniumtotesNG2 {
	
	
	@Test(enabled=true)
	public void Dlogin() {
		
		WebElement username=SeleniumtotesNG1.driver.findElement(By.id("user-name"));
		username.sendKeys("standard_user");
		WebElement password=SeleniumtotesNG1.driver.findElement(By.id("password"));
		password.sendKeys("secret_sauce");
		WebDriverWait wait=new WebDriverWait(SeleniumtotesNG1.driver,Duration.ofSeconds(10));
		WebElement loginbutton=wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button")));
		loginbutton.click();
		
	}

}
