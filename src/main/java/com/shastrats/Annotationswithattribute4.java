package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;
import com.shastrats.Annotationswithattribute1;

public class Annotationswithattribute4 {
	
	
	@Test(dependsOnMethods={"G"},description="Output")
	public void H() {
		
		
		WebElement outputmsg=Annotationswithattribute1.driver.findElement(By.id("output"));
	   System.out.println( outputmsg.getText());	
		
		
		
		
	}
	
	@AfterSuite
	public void I() {
		
		Annotationswithattribute1.driver.quit();
	}
	

}
