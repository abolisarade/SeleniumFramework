package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.SeleniumtotesNG1;

public class SeleniumtotesNG3 {
	
	
	@Test
	public void Epage() {
		
		SeleniumtotesNG1.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement iteambutton=SeleniumtotesNG1.driver.findElement(By.xpath("//button[@id=\"react-burger-menu-btn\"]"));
		iteambutton.click();
		WebElement about=SeleniumtotesNG1.driver.findElement(By.xpath("//a[@id=\"about_sidebar_link\"]"));
		about.click();		
		
	}

	@Test(dependsOnMethods={"Epage"})
	public void Fnevaigate() {
		
		SeleniumtotesNG1.driver.navigate().back();
	}
}
