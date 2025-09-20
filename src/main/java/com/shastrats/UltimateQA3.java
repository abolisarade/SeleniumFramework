package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.UltimateQA1;

public class UltimateQA3 {
	
	
	@Test
	public void Eelement3() {
		
		
		WebElement element3=UltimateQA1.driver.findElement(By.xpath("//a[@href=\"https://ultimateqa.com/filling-out-forms/\"]"));
		element3.click();
		WebElement name1=UltimateQA1.driver.findElement(By.id("et_pb_contact_name_0"));
		name1.sendKeys("Aboli Sarade");
		WebElement  message1=UltimateQA1.driver.findElement(By.id("et_pb_contact_message_0"));
		message1.sendKeys("Hi");
		WebElement submit=UltimateQA1.driver.findElement(By.xpath("//button[@name=\"et_builder_submit_button\"][1]"));
		submit.click();
		UltimateQA1.driver.navigate().back();
	}

}
