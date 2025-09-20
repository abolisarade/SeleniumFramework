package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import com.shastrats.Testingsharsthra1;

public class TestinhShashtra2 {
	
	
	@Test(priority=1)
	public void D() {
		
		WebElement list=Testingsharsthra1.driver.findElement(By.xpath("//li[@id=\"menu-item-23140\"]"));
		Actions action=new Actions(Testingsharsthra1.driver);
		action.moveToElement(list);
		
	}
	
	
	@Test
	public void E(){
		
		WebElement hire=Testingsharsthra1.driver.findElement(By.xpath("Testingsharsthra1.driver"));
		hire.clear();
		
	}

}
