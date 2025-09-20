package com.shastrats;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class keyboardevent {
	
 public static void main(String[] args) {
	 
	 ChromeDriver driver=new ChromeDriver();
	 driver.get("https://vinothqaacademy.com/demo-site/");
	 WebElement r=driver.findElement(By.id("vfb-5"));
	 r.sendKeys("Aboli"); 
	 
	
}
}
