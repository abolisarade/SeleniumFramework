package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.Annotationswithattribute1;

public class Annotationswithattribute3 {
	
	@Test(enabled=true)
	public void F() {
		
		
		WebElement confirmbox=Annotationswithattribute1.driver.findElement(By.id("confirmBox"));
	    confirmbox.click();
	    Annotationswithattribute1.driver.switchTo().alert().accept();
		
	}
	
	@Test
	public void G() {
		
		
		WebElement promptbox=Annotationswithattribute1.driver.findElement(By.id("promptBox"));
	    promptbox.click();
	    Annotationswithattribute1.driver.switchTo().alert().sendKeys("Aboli");
	    Annotationswithattribute1.driver.switchTo().alert().accept();
		
		
		
	}

}
