package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.shastrats.AutomationExerciseHome1;

public class AutomationExersiceproducts2 {
	
	@Test
	public void D() {
		
		WebElement product=AutomationExerciseHome1.driver.findElement(By.xpath("//a[@href=\"/products\"]"));
		product.click();
		WebElement searchbar=AutomationExerciseHome1.driver.findElement(By.id("search_product"));
		searchbar.sendKeys("Tops");
		WebElement searchbutton=AutomationExerciseHome1.driver.findElement(By.id("submit_search"));
	    searchbutton.click();
	
	}
	
	
	
	
	
}
