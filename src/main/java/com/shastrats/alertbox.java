package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertbox {
	
	public static void main(String[] args) {
		
		 ChromeDriver driver=new ChromeDriver();
		 driver.get("https://vinothqaacademy.com/alert-and-popup/");
		// WebElement button=driver.findElement(By.name("alertbox"));
		 //button.click();
		 //driver.switchTo().alert().accept();
		 //WebElement button1=driver.findElement(By.name("confirmalertbox"));
		 //button1.click();
		 //driver.switchTo().alert().dismiss();
		 WebElement button2=driver.findElement(By.name("promptalertbox1234"));
		 button2.click();
		 driver.switchTo().alert();
		 driver.switchTo().alert().sendKeys("Yes");
		 driver.switchTo().alert().accept();
		 
	}
	
	
	
	

	
	
}
