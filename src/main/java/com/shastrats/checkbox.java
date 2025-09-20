package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkbox {
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://ultimateqa.com/simple-html-elements-for-automation/");
		WebElement s=driver.findElement(By.xpath("//input[@value=\"Car\"]"));
		s.click();
		System.out.println(s.isDisplayed());
		System.out.println(s.isSelected());
		System.out.println(s.isEnabled());
	}

}
