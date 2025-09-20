package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcasepage {
	
	public static void main(String[] args) {
		
		 ChromeDriver driver= new ChromeDriver();
		 driver.get("https://automationexercise.com/");
		 WebElement testcasebutton=driver.findElement(By.xpath("//a[@href=\"/test_cases\"]"));
		 testcasebutton.click();
		 driver.navigate().refresh();
	}
	
	

	
	
	
}
