package com.shastrats;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class Fluentwait {
	
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		Wait fluent=new FluentWait(driver).pollingEvery(Duration.ofSeconds(5)).withTimeout(Duration.ofSeconds(30));
		WebElement textbox=driver.findElement(By.id("name"));
		
		
		
		
		
	}

}
