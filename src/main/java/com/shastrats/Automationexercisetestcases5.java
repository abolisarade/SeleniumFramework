package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.shastrats.AutomationExerciseHome1;

public class Automationexercisetestcases5 {
	
	
	@Test
	public void G() {
		
		WebElement Testcases=AutomationExerciseHome1.driver.findElement(By.xpath("//a[@href=\"/test_cases\"]"));
	    Testcases.click();
	    WebElement text=AutomationExerciseHome1.driver.findElement(By.xpath("//span[contains(text(),\"Below is the list of test Cases for you to practice the Automation. Click on the scenario for detailed Test Steps:\")]"));
	    System.out.println(text.getText());
	}
	
	
	

}
