package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class textbox {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://ibgvinternational.neeyamo.com/");
		WebElement tb=driver.findElement(By.name("LoginNameText"));
		tb.click();
		tb.sendKeys("Good Evening");
		tb.clear();
		System.out.println(tb.isDisplayed());
		System.out.println(tb.isEnabled());
		System.out.println(tb.getTagName());

		
	}

}
