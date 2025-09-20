package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import com.shastrats.UltimateQA1;

public class UltimateQA4 {
	
	@Test
	public void Felement4() {
		
		
		WebElement element4=UltimateQA1.driver.findElement(By.xpath("//a[@href=\"https://ultimateqa.com/sample-application-lifecycle-sprint-1/\"]"));
		element4.click();
		WebElement name=UltimateQA1.driver.findElement(By.xpath("//input[@name=\"firstname\"]"));
		name.sendKeys("Aboli");
		WebDriverWait wait=new WebDriverWait(UltimateQA1.driver,Duration.ofSeconds(10));
		WebElement button=wait.until(ExpectedConditions.elementToBeClickable(By.id("submitForm")));
		button.click();
		WebElement nextsprint=UltimateQA1.driver.findElement(By.xpath("//a[@href=\"https://ultimateqa.com/sample-application-lifecycle-sprint-2/\"]"));
		nextsprint.click();
		WebElement firstname=UltimateQA1.driver.findElement(By.name("firstname"));
		firstname.sendKeys("Aboli");
		WebElement lastname=UltimateQA1.driver.findElement(By.name("lastname"));
		lastname.sendKeys("sarade");
		WebElement submit=UltimateQA1.driver.findElement(By.xpath("//input[@type=\"submit\"]"));
		submit.click();
	}

}
