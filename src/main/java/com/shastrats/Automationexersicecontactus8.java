package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.shastrats.AutomationExerciseHome1;

public class Automationexersicecontactus8 {
	
	@Test
	public void J() {
		
		WebElement contact=AutomationExerciseHome1.driver.findElement(By.xpath("//a[@href=\"/contact_us\"]"));
		contact.click();
		WebElement namee=AutomationExerciseHome1.driver.findElement(By.name("name"));
		namee.sendKeys("Ganpati");
		WebElement email=AutomationExerciseHome1.driver.findElement(By.name("email"));
		email.sendKeys("ganaptimahadevmorya@gmail.com");
		WebElement subject=AutomationExerciseHome1.driver.findElement(By.name("subject"));
		subject.sendKeys("Welcome Gaurai");
		WebElement msg=AutomationExerciseHome1.driver.findElement(By.id("message"));
	    msg.sendKeys("We are ready to welcome you");
	   WebElement fileupload=AutomationExerciseHome1.driver.findElement(By.name("upload_file"));
	   fileupload.sendKeys("C:\\Users\\kk\\OneDrive\\Pictures");
	   WebElement submit=AutomationExerciseHome1.driver.findElement(By.name("submit"));
	   submit.click();
	   AutomationExerciseHome1.driver.switchTo().alert().accept();
	}
	

}
