package com.shastrats;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;
import com.shastrats.SeleniumtotesNG1;

public class SeleniumtotesNG6 {
	
	
	@Test
	public void J() {
		
		WebElement dropdown=SeleniumtotesNG1.driver.findElement(By.xpath("//select[@class=\"product_sort_container\"]"));
		dropdown.click();
		Select select=new Select(dropdown);
		select.selectByIndex(2);
		
		
	}
	
	@AfterClass
	public void K() {
		
		WebElement iteambutton1=SeleniumtotesNG1.driver.findElement(By.xpath("//button[@id=\"react-burger-menu-btn\"]"));
		iteambutton1.click();
		WebElement logout=SeleniumtotesNG1.driver.findElement(By.xpath("//a[@id=\"logout_sidebar_link\"]"));
		logout.click();
		
		
	}
	
	@AfterSuite
	public void L() {
		
		
		SeleniumtotesNG1.driver.quit();
	}

}



