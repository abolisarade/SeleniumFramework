package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.AutomationExerciseHome1;

public class AutomationexersiceApitesting6 {
	
@Test
public void H() {
	
	WebElement Apitesting=AutomationExerciseHome1.driver.findElement(By.xpath("//a[@href=\"/api_list\"]"));
	Apitesting.click();
	
}

}
