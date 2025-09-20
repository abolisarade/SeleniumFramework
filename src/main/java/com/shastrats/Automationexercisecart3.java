package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.AutomationExerciseHome1;

public class Automationexercisecart3 {
	
	@Test
	public void E() {
		
		WebElement cart=AutomationExerciseHome1.driver.findElement(By.xpath("//a[@href=\"/view_cart\"][1]"));
		cart.click();
		WebElement here=AutomationExerciseHome1.driver.findElement(By.xpath("//u[contains(text(),\"here\")]"));
		here.click();
	}

}
