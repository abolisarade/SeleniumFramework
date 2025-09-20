package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.AutomationExerciseHome1;

public class Automationexersiceyoutube7 {
	
	
	@Test
	public void I() {
		
		WebElement video=AutomationExerciseHome1.driver.findElement(By.xpath("//a[@href=\"https://www.youtube.com/c/AutomationExercise\"]"));
		video.click();
		AutomationExerciseHome1.driver.navigate().back();
	}
}
