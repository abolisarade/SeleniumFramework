package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.UltimateQA1;

public class UltimateQA2 {
	
	@Test(enabled=true)
	public void Dpage() {
		
		WebElement element2=UltimateQA1.driver.findElement(By.xpath("//a[@href=\"../fake-landing-page\"]"));
		element2.click();
		UltimateQA1.driver.navigate().back();
		
		
		
	}

}
