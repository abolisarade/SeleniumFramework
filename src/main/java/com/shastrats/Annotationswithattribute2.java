package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.Annotationswithattribute1;

public class Annotationswithattribute2 {
	
	
	@Test(description="I am alert box",enabled=true)
	public void D() {
		
		
		WebElement alertbox=Annotationswithattribute1.driver.findElement(By.id("alertBox"));
		alertbox.click();
		Annotationswithattribute1.driver.switchTo().alert().accept();
		
		
		
	}
	
	@Test(enabled=false)
	public void E() {
		
		WebElement confirmbox=Annotationswithattribute1.driver.findElement(By.id("confirmBox"));
	    confirmbox.click();
	    Annotationswithattribute1.driver.switchTo().alert().dismiss();
	
	}
	

}
