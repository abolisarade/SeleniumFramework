package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.UltimateQA1;

public class UltimateQA5 {
	
	@Test
	public void Gelement5() {
		
		WebElement nextsprint=UltimateQA1.driver.findElement(By.xpath("//a[@href=\"https://ultimateqa.com/sample-application-lifecycle-sprint-3/\"]"));
		nextsprint.click();
		
        
		
		
	}
	@Test
	public void H() {
		
		WebElement gender=UltimateQA1.driver.findElement(By.name("gender"));
		gender.click();
		WebElement name=UltimateQA1.driver.findElement(By.name("firstname"));
        name.sendKeys("Aboli");
        WebElement lname=UltimateQA1.driver.findElement(By.name("lastname"));
        lname.sendKeys("sarade");
        WebElement Submitbutton=UltimateQA1.driver.findElement(By.xpath("//input[@type=\"submit\"]"));
        Submitbutton.click();
		
	}


}
