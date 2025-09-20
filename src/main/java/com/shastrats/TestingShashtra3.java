package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import com.shastrats.Testingsharsthra1;

public class TestingShashtra3 {
	
	
	@Test(dependsOnMethods="E")
	public void F() {
		
		
		WebElement scrol=Testingsharsthra1.driver.findElement(By.xpath("//h2[contains(text(),\"Enquire\")]"));
		Actions action=new Actions(Testingsharsthra1.driver);
		action.scrollToElement(scrol);
		}
	
	
	@Test
	public void G() {
		
		WebElement requstcall= Testingsharsthra1.driver.findElement(By.id("wpforms-submit-11307"));
		requstcall.click();
	}
	
			
			

}
