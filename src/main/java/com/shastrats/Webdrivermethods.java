package com.shastrats;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webdrivermethods {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getPageSource());
		driver.findElement(By.xpath("//a[@href=\"/downloads\"]")).click();
		//List<WebElement> elements=driver.findElement(By.xpath("a"));
		System.out.println(driver.getWindowHandle());
		System.out.println(driver.getWindowHandles());
		driver.manage().window().maximize();//we can use manage with multiple methods
		driver.switchTo();//switch to() used for switching to alert
	    
		driver.navigate().refresh();//we can use navigate with multiple methods
		driver.close();
		driver.quit();
		
		
		
		
		
	}

}
