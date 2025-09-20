package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;
import com.shastrats.AEhome1;

public class AELogout5 {
	
	@Test
	public void G() {
		
		WebElement logout=AEhome1.driver.findElement(By.xpath("//a[@href=\"/logout\"]"));
		logout.click();
		}
	
	@AfterSuite
	public void H() {
		AEhome1.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		AEhome1.driver.quit();
	}

}
